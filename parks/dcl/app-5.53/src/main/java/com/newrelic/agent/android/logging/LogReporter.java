package com.newrelic.agent.android.logging;

import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.ApplicationFramework;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.HarvestLifecycleAware;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.PayloadReporter;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.GsonBuilder;
import com.newrelic.com.google.gson.JsonArray;
import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonObject;
import com.newrelic.com.google.gson.JsonSyntaxException;
import com.newrelic.com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class LogReporter extends PayloadReporter {
    static final long LOG_ENDPOINT_TIMEOUT = 10;
    static final String LOG_FILE_MASK = "logdata%s.%s";
    protected int payloadBudget;
    protected long reportTTL;
    protected File workingLogfile;
    protected AtomicReference<BufferedWriter> workingLogfileWriter;
    private static final ExecutorService cleanupExecutor = Executors.newSingleThreadExecutor();
    protected static final Type gtype = new TypeToken<Map<String, Object>>() { // from class: com.newrelic.agent.android.logging.LogReporter.1
    }.getType();
    protected static final Gson gson = new GsonBuilder().enableComplexMapKeySerialization().create();
    static int VORTEX_PAYLOAD_LIMIT = 1024000;
    static int MIN_PAYLOAD_THRESHOLD = -1;
    static final Pattern LOG_FILE_REGEX = Pattern.compile("^(.*/newrelic/logReporting)/(logdata.*)\\.(.*)$");
    static final AtomicReference<LogReporter> instance = new AtomicReference<>(null);
    static final String LOG_REPORTS_DIR = "newrelic/logReporting";
    static File logDataStore = new File(System.getProperty("java.io.tmpdir", "/tmp"), LOG_REPORTS_DIR).getAbsoluteFile();

    enum LogReportState {
        WORKING("tmp"),
        CLOSED("dat"),
        ROLLUP("rollup"),
        EXPIRED("bak"),
        ALL(".*");

        final String extension;

        LogReportState(String str) {
            this.extension = str;
        }

        public String asExtension() {
            return String.format(Locale.getDefault(), ".%s", this.extension);
        }
    }

    public static LogReporter initialize(File file, AgentConfiguration agentConfiguration) throws IOException {
        if (!file.isDirectory() || !file.exists() || !file.canWrite()) {
            throw new IOException("Reports directory [" + file.getAbsolutePath() + "] must exist and be writable!");
        }
        File file2 = new File(file, LOG_REPORTS_DIR);
        logDataStore = file2;
        file2.mkdirs();
        if (!logDataStore.exists() || !logDataStore.canWrite()) {
            throw new IOException("LogReporter: Reports directory [" + file.getAbsolutePath() + "] must exist and be writable!");
        }
        AgentLog agentLog = PayloadReporter.log;
        agentLog.debug("LogReporting: saving log reports to " + logDataStore.getAbsolutePath());
        AtomicReference<LogReporter> atomicReference = instance;
        atomicReference.set(new LogReporter(agentConfiguration));
        agentLog.debug("LogReporting: reporter instance initialized");
        LogReporting.setLogger(new RemoteLogger());
        agentLog.debug("LogReporting: logger has been set to " + LogReporting.getLogger().getClass().getSimpleName());
        StatsEngine statsEngine = StatsEngine.SUPPORTABILITY;
        statsEngine.inc(MetricNames.SUPPORTABILITY_LOG_REPORTING_INIT);
        statsEngine.inc(MetricNames.SUPPORTABILITY_LOG_SAMPLED + (agentConfiguration.getLogReportingConfiguration().isSampled() ? "true" : "false"));
        return atomicReference.get();
    }

    public static LogReporter getInstance() {
        return instance.get();
    }

    public LogReporter(AgentConfiguration agentConfiguration) {
        super(agentConfiguration);
        this.payloadBudget = VORTEX_PAYLOAD_LIMIT;
        this.reportTTL = LogReportingConfiguration.DEFAULT_EXPIRATION_PERIOD;
        this.workingLogfileWriter = new AtomicReference<>(null);
        setEnabled(agentConfiguration.getLogReportingConfiguration().getLoggingEnabled());
        try {
            resetWorkingLogfile();
        } catch (IOException e) {
            PayloadReporter.log.error("LogReporter error: " + String.valueOf(e));
            setEnabled(false);
        }
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    protected void start() {
        if (isEnabled()) {
            Harvest.addHarvestListener(instance.get());
            this.isStarted.set(true);
        } else {
            PayloadReporter.log.error("Attempted to start the log reported when disabled.");
        }
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    protected void stop() {
        Harvest.removeHarvestListener(instance.get());
        this.isStarted.set(false);
        if (isEnabled()) {
            onHarvestStop();
        }
        this.workingLogfileWriter.set(null);
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestStart() {
        Logger logger = LogReporting.getLogger();
        if (logger instanceof HarvestLifecycleAware) {
            ((HarvestLifecycleAware) logger).onHarvestStart();
        }
        expire(Math.toIntExact(this.reportTTL));
        cleanup();
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestStop() {
        try {
            Logger logger = LogReporting.getLogger();
            if (logger instanceof HarvestLifecycleAware) {
                ((HarvestLifecycleAware) logger).onHarvestStop();
            }
        } catch (Exception e) {
            PayloadReporter.log.error(e.toString());
        }
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestConnected() {
        processLogs();
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
        processLogs();
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestComplete() {
        Logger logger = LogReporting.getLogger();
        if (logger instanceof HarvestLifecycleAware) {
            ((HarvestLifecycleAware) logger).onHarvestComplete();
        }
        getCachedLogReports(LogReportState.ROLLUP).forEach(new Consumer() { // from class: com.newrelic.agent.android.logging.LogReporter$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                LogReporter.m1049$r8$lambda$rGPwdvUgp_Z5TmbbrBa10x7ubw(this.f$0, (File) obj);
            }
        });
        cleanup();
    }

    /* JADX INFO: renamed from: $r8$lambda$rGPwdvUgp_Z5TmbbrBa10x7ub-w, reason: not valid java name */
    public static /* synthetic */ void m1049$r8$lambda$rGPwdvUgp_Z5TmbbrBa10x7ubw(LogReporter logReporter, File file) {
        if (logReporter.postLogReport(file)) {
            PayloadReporter.log.info("LogReporter: Uploaded remote log data [" + file.getAbsolutePath() + "]");
            logReporter.safeDelete(file);
            return;
        }
        PayloadReporter.log.error("LogReporter: Upload failed for remote log data [" + file.getAbsolutePath() + "]");
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter, com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestConfigurationChanged() {
        setEnabled(this.agentConfiguration.getLogReportingConfiguration().getLoggingEnabled());
        if (this.agentConfiguration.getLogReportingConfiguration().getExpirationPeriod() != this.reportTTL) {
            this.reportTTL = Math.max(this.agentConfiguration.getLogReportingConfiguration().getExpirationPeriod(), TimeUnit.MILLISECONDS.convert(30L, TimeUnit.SECONDS));
            PayloadReporter.log.debug("LogReporter: logging configuration changed [" + this.agentConfiguration.getLogReportingConfiguration().toString() + "]");
        }
    }

    protected Set<File> getCachedLogReports(LogReportState logReportState) {
        return getCachedLogReports(logReportState.extension);
    }

    protected Set<File> getCachedLogReports(String str) {
        HashSet hashSet = new HashSet();
        try {
            final String str2 = String.format(Locale.getDefault(), LOG_FILE_MASK, ".*", str);
            return (Set) Streams.list(logDataStore).filter(new Predicate() { // from class: com.newrelic.agent.android.logging.LogReporter$$ExternalSyntheticLambda4
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return LogReporter.m1050$r8$lambda$sBhOJmFr5dJepIGTuFPOFaQXf4(str2, (File) obj);
                }
            }).collect(Collectors.toSet());
        } catch (Exception e) {
            PayloadReporter.log.error("LogReporter: Can't query cached log reports: " + String.valueOf(e));
            return hashSet;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$sBhOJmFr5-dJepIGTuFPOFaQXf4, reason: not valid java name */
    public static /* synthetic */ boolean m1050$r8$lambda$sBhOJmFr5dJepIGTuFPOFaQXf4(String str, File file) {
        return file.isFile() && file.getName().matches(str);
    }

    protected File rollupLogDataFiles() {
        Set<File> cachedLogReports = getCachedLogReports(LogReportState.CLOSED);
        int iSum = cachedLogReports.stream().mapToInt(new ToIntFunction() { // from class: com.newrelic.agent.android.logging.LogReporter$$ExternalSyntheticLambda5
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return Math.toIntExact(((File) obj).length());
            }
        }).sum();
        if (MIN_PAYLOAD_THRESHOLD > iSum) {
            if (!cachedLogReports.isEmpty()) {
                PayloadReporter.log.debug("LogReporter: buffering log data until the minimum threshold: " + iSum + "/" + MIN_PAYLOAD_THRESHOLD + " bytes");
            }
            return null;
        }
        HashSet hashSet = new HashSet();
        int length = VORTEX_PAYLOAD_LIMIT;
        try {
            JsonArray jsonArray = new JsonArray();
            for (File file : cachedLogReports) {
                if (file != null && file.exists() && file.length() > 0) {
                    try {
                        length = (int) (((long) length) - file.length());
                        if (length < 0) {
                            break;
                        }
                        logfileToJsonArray(file, jsonArray);
                        hashSet.add(file);
                    } catch (Exception e) {
                        PayloadReporter.log.error("LogReporter: " + e.toString());
                    }
                }
            }
            if (jsonArray.size() > 0) {
                File fileGenerateUniqueLogfile = generateUniqueLogfile(LogReportState.ROLLUP);
                fileGenerateUniqueLogfile.mkdirs();
                fileGenerateUniqueLogfile.delete();
                fileGenerateUniqueLogfile.createNewFile();
                try {
                    jsonArrayToLogfile(jsonArray, fileGenerateUniqueLogfile);
                } catch (Exception e2) {
                    PayloadReporter.log.error("Log file rollup failed: " + String.valueOf(e2));
                }
                hashSet.forEach(new Consumer() { // from class: com.newrelic.agent.android.logging.LogReporter$$ExternalSyntheticLambda6
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.f$0.safeDelete((File) obj);
                    }
                });
                return fileGenerateUniqueLogfile;
            }
        } catch (IOException e3) {
            PayloadReporter.log.error(e3.toString());
        }
        return null;
    }

    void processLogs() {
        File fileRollupLogDataFiles;
        try {
            Logger logger = LogReporting.getLogger();
            if (logger instanceof HarvestLifecycleAware) {
                ((HarvestLifecycleAware) logger).onHarvest();
            }
            this.workingLogfileWriter.get().flush();
            if (this.workingLogfile.length() > MIN_PAYLOAD_THRESHOLD) {
                finalizeWorkingLogfile();
                rollWorkingLogfile();
            }
        } catch (IOException e) {
            PayloadReporter.log.error("LogReporter: " + String.valueOf(e));
        }
        if (isEnabled() && (fileRollupLogDataFiles = rollupLogDataFiles()) != null && fileRollupLogDataFiles.isFile()) {
            if (postLogReport(fileRollupLogDataFiles)) {
                PayloadReporter.log.info("LogReporter: Uploaded remote log data [" + fileRollupLogDataFiles.getName() + "]");
                safeDelete(fileRollupLogDataFiles);
                return;
            }
            PayloadReporter.log.error("LogReporter: Upload failed for remote log data [" + String.valueOf(fileRollupLogDataFiles.getAbsoluteFile()) + "]");
        }
    }

    boolean postLogReport(File file) {
        try {
            if (file.exists()) {
                LogReportState logReportState = LogReportState.ROLLUP;
                if (!isLogfileTypeOf(file, logReportState)) {
                    file = rollupLogDataFiles();
                }
                if (!file.exists() || !isLogfileTypeOf(file, logReportState)) {
                    return false;
                }
                LogForwarder logForwarder = new LogForwarder(file, this.agentConfiguration);
                logForwarder.call().getResponseCode();
                return logForwarder.isSuccessfulResponse();
            }
            PayloadReporter.log.warn("LogReporter: Logfile [" + file.getName() + "] vanished before it could be uploaded.");
            return false;
        } catch (Exception e) {
            AgentLogManager.getAgentLog().error("LogReporter: Log upload failed: " + String.valueOf(e));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean safeDelete(File file) {
        LogReportState logReportState = LogReportState.EXPIRED;
        if (!isLogfileTypeOf(file, logReportState)) {
            file.setReadOnly();
            file.renameTo(new File(file.getAbsolutePath() + logReportState.asExtension()));
        }
        return !file.exists();
    }

    File getWorkingLogfile() throws IOException {
        File file = new File(logDataStore, String.format(Locale.getDefault(), LOG_FILE_MASK, "", LogReportState.WORKING.extension));
        file.getParentFile().mkdirs();
        if (!file.exists()) {
            file.createNewFile();
        }
        file.setLastModified(System.currentTimeMillis());
        return file;
    }

    static File generateUniqueLogfile(LogReportState logReportState) {
        File file;
        int i = 5;
        while (true) {
            file = new File(logDataStore, String.format(Locale.getDefault(), LOG_FILE_MASK, UUID.randomUUID(), logReportState.extension));
            if (!file.exists() || 0 >= file.length()) {
                break;
            }
            int i2 = i - 1;
            if (i <= 0) {
                break;
            }
            i = i2;
        }
        return file;
    }

    File rollLogfile(File file) {
        File fileGenerateUniqueLogfile = generateUniqueLogfile(LogReportState.CLOSED);
        file.renameTo(fileGenerateUniqueLogfile);
        fileGenerateUniqueLogfile.setLastModified(System.currentTimeMillis());
        return fileGenerateUniqueLogfile;
    }

    Set<File> expire(final long j) {
        HashSet hashSet = new HashSet();
        cleanupExecutor.submit(new Runnable() { // from class: com.newrelic.agent.android.logging.LogReporter$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                LogReporter.$r8$lambda$N6cfmmVEBolV8u1Zxt56xm4DNUs(this.f$0, j);
            }
        });
        return hashSet;
    }

    public static /* synthetic */ void $r8$lambda$N6cfmmVEBolV8u1Zxt56xm4DNUs(final LogReporter logReporter, final long j) {
        logReporter.getClass();
        try {
            Set set = (Set) Streams.list(logDataStore, new FileFilter() { // from class: com.newrelic.agent.android.logging.LogReporter$$ExternalSyntheticLambda7
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return LogReporter.$r8$lambda$v9mL94CzACAyvgA3WfzlcPc5gZ8(this.f$0, j, file);
                }
            }).collect(Collectors.toSet());
            set.forEach(new Consumer() { // from class: com.newrelic.agent.android.logging.LogReporter$$ExternalSyntheticLambda8
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    LogReporter.$r8$lambda$G0MzrGxs4COx6jeTK0qeAaFdxN4(this.f$0, (File) obj);
                }
            });
            PayloadReporter.log.debug("LogReporter: Expired " + set.size() + " log files");
        } catch (Exception e) {
            PayloadReporter.log.error("LogReporter: Error during file expiration: " + e.getMessage());
        }
    }

    public static /* synthetic */ boolean $r8$lambda$v9mL94CzACAyvgA3WfzlcPc5gZ8(LogReporter logReporter, long j, File file) {
        logReporter.getClass();
        return file.exists() && logReporter.isLogfileTypeOf(file, LogReportState.WORKING) && file.lastModified() + j < System.currentTimeMillis();
    }

    public static /* synthetic */ void $r8$lambda$G0MzrGxs4COx6jeTK0qeAaFdxN4(LogReporter logReporter, File file) {
        logReporter.getClass();
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_LOG_EXPIRED);
        PayloadReporter.log.debug("LogReporter: Remote log data [" + file.getName() + "] has expired and will be removed.");
        logReporter.safeDelete(file);
    }

    Set<File> decompose(File file) throws IOException {
        if (file.length() > VORTEX_PAYLOAD_LIMIT) {
            HashSet hashSet = new HashSet();
            JsonArray jsonArray = new JsonArray();
            int i = AnonymousClass2.$SwitchMap$com$newrelic$agent$android$logging$LogReporter$LogReportState[typeOfLogfile(file).ordinal()];
            if (i == 1) {
                jsonArray = logfileToJsonArray(file).get(0).getAsJsonObject().get("logs").getAsJsonArray();
            } else if (i == 2) {
                jsonArray = ((JsonArray) gson.fromJson(Streams.slurpString(file, (String) null), JsonArray.class)).get(0).getAsJsonObject().get("logs").getAsJsonArray();
            }
            if (!jsonArray.isEmpty()) {
                int size = jsonArray.size() / 2;
                int size2 = jsonArray.size();
                JsonArray jsonArray2 = new JsonArray();
                Iterator<JsonElement> it = jsonArray.iterator();
                while (it.hasNext()) {
                    jsonArray2.add(it.next());
                    if (jsonArray2.size() > size) {
                        hashSet.add(jsonArrayToLogfile(jsonArray2, generateUniqueLogfile(LogReportState.ROLLUP)));
                        size2 -= jsonArray2.size();
                        jsonArray2 = new JsonArray();
                    }
                }
                if (!jsonArray2.isEmpty()) {
                    hashSet.add(jsonArrayToLogfile(jsonArray2, generateUniqueLogfile(LogReportState.ROLLUP)));
                    size2 -= jsonArray2.size();
                }
                if (size2 == 0) {
                    file.delete();
                }
            }
            return hashSet;
        }
        return Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: com.newrelic.agent.android.logging.LogReporter$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$newrelic$agent$android$logging$LogReporter$LogReportState;

        static {
            int[] iArr = new int[LogReportState.values().length];
            $SwitchMap$com$newrelic$agent$android$logging$LogReporter$LogReportState = iArr;
            try {
                iArr[LogReportState.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$newrelic$agent$android$logging$LogReporter$LogReportState[LogReportState.ROLLUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    File compress(File file, boolean z) throws IOException {
        File file2 = new File(file.getAbsolutePath() + ".gz");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(fileOutputStream, 65536, true);
                try {
                    Streams.copy(fileInputStream, gZIPOutputStream);
                    gZIPOutputStream.flush();
                    if (z) {
                        file.delete();
                    }
                    gZIPOutputStream.close();
                    fileOutputStream.close();
                    fileInputStream.close();
                    return file2;
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            try {
                fileInputStream.close();
            } catch (Throwable th6) {
                th5.addSuppressed(th6);
            }
            throw th5;
        }
    }

    Set<File> cleanup() {
        final Set<File> cachedLogReports = getCachedLogReports(LogReportState.EXPIRED);
        cachedLogReports.addAll(getCachedLogReports(LogReportState.CLOSED));
        if (!cachedLogReports.isEmpty()) {
            cleanupExecutor.submit(new Runnable() { // from class: com.newrelic.agent.android.logging.LogReporter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    cachedLogReports.forEach(new Consumer() { // from class: com.newrelic.agent.android.logging.LogReporter$$ExternalSyntheticLambda3
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            LogReporter.$r8$lambda$KNEBJ8w5OhPCtrQjEjdz5s091oc((File) obj);
                        }
                    });
                }
            });
        }
        return cachedLogReports;
    }

    public static /* synthetic */ void $r8$lambda$KNEBJ8w5OhPCtrQjEjdz5s091oc(File file) {
        if (file.delete()) {
            PayloadReporter.log.debug("LogReporter: Log data [" + file.getName() + "] removed.");
            return;
        }
        PayloadReporter.log.warn("LogReporter: Log data [" + file.getName() + "] not removed!");
    }

    Set<File> recover() {
        Set<File> cachedLogReports = getCachedLogReports(LogReportState.EXPIRED);
        cachedLogReports.forEach(new Consumer() { // from class: com.newrelic.agent.android.logging.LogReporter$$ExternalSyntheticLambda9
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                LogReporter.$r8$lambda$rOnOALoEiFNP3vF80JiV70KF21U((File) obj);
            }
        });
        return cachedLogReports;
    }

    public static /* synthetic */ void $r8$lambda$rOnOALoEiFNP3vF80JiV70KF21U(File file) {
        file.setWritable(true);
        file.renameTo(new File(file.getAbsolutePath().replace(LogReportState.EXPIRED.asExtension(), "")));
    }

    void finalizeWorkingLogfile() {
        try {
            this.workingLogfileWriter.get().flush();
            this.workingLogfileWriter.get().close();
            this.workingLogfileWriter.set(null);
        } catch (Exception e) {
            PayloadReporter.log.error(e.toString());
        }
    }

    File rollWorkingLogfile() throws IOException {
        try {
            File fileRollLogfile = rollLogfile(this.workingLogfile);
            this.workingLogfile = getWorkingLogfile();
            resetWorkingLogfile();
            if (AgentConfiguration.getInstance().getLogReportingConfiguration().isSampled()) {
                fileRollLogfile.setReadOnly();
            } else {
                fileRollLogfile.delete();
            }
            PayloadReporter.log.debug("LogReporter: Finalized log data to [" + fileRollLogfile.getAbsolutePath() + "]");
            return fileRollLogfile;
        } catch (IOException e) {
            PayloadReporter.log.error("LogReporter: Could not finalize working log file: " + String.valueOf(e));
            throw e;
        }
    }

    BufferedWriter resetWorkingLogfile() throws IOException {
        this.workingLogfile = getWorkingLogfile();
        this.workingLogfileWriter.set(new BufferedWriter(new FileWriter(this.workingLogfile, true)));
        this.payloadBudget = VORTEX_PAYLOAD_LIMIT;
        return this.workingLogfileWriter.get();
    }

    static Map<String, Object> getCommonBlockAttributes() {
        HashMap map = new HashMap();
        map.put("entity.guid", AgentConfiguration.getInstance().getEntityGuid());
        map.put("sessionId", AgentConfiguration.getInstance().getSessionID());
        map.put(Constants.INSTRUMENTATION_PROVIDER, Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE);
        map.put(Constants.INSTRUMENTATION_NAME, AgentConfiguration.getInstance().getApplicationFramework().equals(ApplicationFramework.Native) ? Constants.INSTRUMENTATION_ANDROID_NAME : AgentConfiguration.getInstance().getApplicationFramework().name());
        map.put(Constants.INSTRUMENTATION_VERSION, AgentConfiguration.getInstance().getApplicationFrameworkVersion());
        map.put(Constants.INSTRUMENTATION_COLLECTOR_NAME, Constants.INSTRUMENTATION_ANDROID_NAME);
        AnalyticsControllerImpl analyticsControllerImpl = AnalyticsControllerImpl.getInstance();
        HashMap map2 = new HashMap();
        for (AnalyticsAttribute analyticsAttribute : analyticsControllerImpl.getSessionAttributes()) {
            map2.put(analyticsAttribute.getName(), analyticsAttribute.asJsonElement());
        }
        map.putAll(map2);
        return map;
    }

    public void appendToWorkingLogfile(Map<String, Object> map) throws IOException {
        try {
            String json = gson.toJson(map, gtype);
            if (this.workingLogfileWriter.get() != null) {
                int length = this.payloadBudget - (json.length() + System.lineSeparator().length());
                this.payloadBudget = length;
                if (length < 0) {
                    finalizeWorkingLogfile();
                    rollWorkingLogfile();
                }
                this.workingLogfileWriter.get().append((CharSequence) json);
                this.workingLogfileWriter.get().newLine();
            }
        } catch (IOException e) {
            PayloadReporter.log.error("LogReporter: Could not write to working log file: " + String.valueOf(e));
            throw e;
        }
    }

    void shutdown() {
        if (this.isStarted.get()) {
            stop();
        }
        PayloadReporter.log.info("LogReporting: reporter instance has been shutdown");
    }

    Map<String, String> logFileNameAsParts(File file) {
        HashMap map = new HashMap();
        Matcher matcher = LOG_FILE_REGEX.matcher(file.getAbsolutePath());
        if (matcher.matches()) {
            if (3 > matcher.groupCount()) {
                PayloadReporter.log.error("LogReporter: Couldn't determine log filename components. " + file.getAbsolutePath());
                return map;
            }
            map.put("path", matcher.group(1));
            map.put("file", matcher.group(2));
            map.put("extension", matcher.group(3));
        }
        return map;
    }

    boolean isLogfileTypeOf(File file, LogReportState logReportState) {
        return logFileNameAsParts(file).getOrDefault("extension", "").equals(logReportState.extension);
    }

    LogReportState typeOfLogfile(File file) throws IOException {
        final String orDefault = logFileNameAsParts(file).getOrDefault("extension", "");
        if (orDefault == null || orDefault.isEmpty()) {
            throw new IOException("LogReporter:  Could not parse the log file name. " + file.getAbsolutePath());
        }
        return (LogReportState) Arrays.stream(LogReportState.values()).filter(new Predicate() { // from class: com.newrelic.agent.android.logging.LogReporter$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((LogReporter.LogReportState) obj).extension.equals(orDefault);
            }
        }).findFirst().get();
    }

    static JsonArray logfileToJsonArray(File file) throws IOException {
        return logfileToJsonArray(file, new JsonArray());
    }

    static JsonArray logfileToJsonArray(File file, JsonArray jsonArray) throws IOException {
        final JsonArray jsonArray2 = new JsonArray();
        JsonObject jsonObject = new JsonObject();
        JsonObject asJsonObject = gson.toJsonTree(getCommonBlockAttributes()).getAsJsonObject();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("attributes", asJsonObject);
        jsonObject.add("common", jsonObject2);
        BufferedReader bufferedReaderNewBufferedFileReader = Streams.newBufferedFileReader(file);
        try {
            bufferedReaderNewBufferedFileReader.lines().forEach(new Consumer() { // from class: com.newrelic.agent.android.logging.LogReporter$$ExternalSyntheticLambda11
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    LogReporter.m1048$r8$lambda$XOlsOEIwT6qUUcrGHvDhVz7rLc(jsonArray2, (String) obj);
                }
            });
            bufferedReaderNewBufferedFileReader.close();
            jsonObject.add("logs", jsonArray2);
            jsonArray.add(jsonObject);
            return jsonArray;
        } catch (Throwable th) {
            if (bufferedReaderNewBufferedFileReader != null) {
                try {
                    bufferedReaderNewBufferedFileReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$XOlsOEIwT6qU-UcrGHvDhVz7rLc, reason: not valid java name */
    public static /* synthetic */ void m1048$r8$lambda$XOlsOEIwT6qUUcrGHvDhVz7rLc(JsonArray jsonArray, String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            jsonArray.add((JsonObject) gson.fromJson(str, JsonObject.class));
        } catch (JsonSyntaxException unused) {
            PayloadReporter.log.error("Invalid Json entry skipped [" + str + "]");
        }
    }

    static File jsonArrayToLogfile(JsonArray jsonArray, File file) throws IOException {
        if (file == null) {
            file = generateUniqueLogfile(LogReportState.CLOSED);
        }
        BufferedWriter bufferedWriterNewBufferedFileWriter = Streams.newBufferedFileWriter(file);
        try {
            bufferedWriterNewBufferedFileWriter.write(jsonArray.toString());
            bufferedWriterNewBufferedFileWriter.flush();
            bufferedWriterNewBufferedFileWriter.close();
            file.setReadOnly();
            bufferedWriterNewBufferedFileWriter.close();
            return file;
        } catch (Throwable th) {
            if (bufferedWriterNewBufferedFileWriter != null) {
                try {
                    bufferedWriterNewBufferedFileWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
