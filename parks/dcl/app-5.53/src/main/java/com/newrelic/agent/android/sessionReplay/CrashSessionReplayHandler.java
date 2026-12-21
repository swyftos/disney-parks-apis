package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.crash.Crash;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.JsonArray;
import com.newrelic.com.google.gson.JsonObject;
import com.newrelic.com.google.gson.JsonSyntaxException;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class CrashSessionReplayHandler {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private final AgentConfiguration agentConfiguration;

    public CrashSessionReplayHandler(AgentConfiguration agentConfiguration) {
        this.agentConfiguration = agentConfiguration;
    }

    public void handleCrashSessionReplay(Crash crash) {
        if (!this.agentConfiguration.getSessionReplayConfiguration().isEnabled()) {
            log.debug("Session replay is disabled, skipping crash session replay handling");
            return;
        }
        if (crash == null) {
            log.warn("Cannot handle session replay for null crash");
            return;
        }
        String strExtractSessionId = extractSessionId(crash);
        if (strExtractSessionId == null || strExtractSessionId.isEmpty()) {
            log.debug("No session ID found in crash, skipping session replay handling");
        } else {
            processSessionReplayFiles(strExtractSessionId, buildSessionAttributes(crash), crash);
            cleanupOldSessionReplayFiles();
        }
    }

    private String extractSessionId(Crash crash) {
        Set<AnalyticsAttribute> sessionAttributes = crash.getSessionAttributes();
        if (sessionAttributes == null) {
            return null;
        }
        for (AnalyticsAttribute analyticsAttribute : sessionAttributes) {
            if ("sessionId".equals(analyticsAttribute.getName())) {
                return analyticsAttribute.getStringValue();
            }
        }
        return null;
    }

    private Map<String, Object> buildSessionAttributes(Crash crash) {
        HashMap map = new HashMap();
        Set<AnalyticsAttribute> sessionAttributes = crash.getSessionAttributes();
        if (sessionAttributes != null) {
            for (AnalyticsAttribute analyticsAttribute : sessionAttributes) {
                if ("sessionId".equals(analyticsAttribute.getName())) {
                    map.put(analyticsAttribute.getName(), analyticsAttribute.getStringValue());
                }
            }
        }
        return map;
    }

    private void processSessionReplayFiles(String str, Map<String, Object> map, Crash crash) {
        File sessionReplayDataStore = getSessionReplayDataStore();
        final String str2 = String.format(Locale.getDefault(), Constants.SessionReplay.SESSION_REPLAY_FILE_MASK, str, "tmp");
        for (File file : (Set) Streams.list(sessionReplayDataStore).filter(new Predicate() { // from class: com.newrelic.agent.android.sessionReplay.CrashSessionReplayHandler$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return CrashSessionReplayHandler.$r8$lambda$rNGOy8dojSH01T5LucUnDXGwYgI(str2, (File) obj);
            }
        }).collect(Collectors.toSet())) {
            log.info("CrashSessionReplayHandler: Found Session Replay Data for Crash [" + crash.getUuid().toString() + "]");
            processSessionReplayFile(file, map);
        }
    }

    public static /* synthetic */ boolean $r8$lambda$rNGOy8dojSH01T5LucUnDXGwYgI(String str, File file) {
        return file.isFile() && file.getName().matches(str);
    }

    private void processSessionReplayFile(File file, Map<String, Object> map) {
        final JsonArray jsonArray = new JsonArray();
        final AtomicReference atomicReference = new AtomicReference(0L);
        final AtomicReference atomicReference2 = new AtomicReference(0L);
        try {
            BufferedReader bufferedReaderNewBufferedFileReader = Streams.newBufferedFileReader(file);
            try {
                bufferedReaderNewBufferedFileReader.lines().forEach(new Consumer() { // from class: com.newrelic.agent.android.sessionReplay.CrashSessionReplayHandler$$ExternalSyntheticLambda0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        CrashSessionReplayHandler.$r8$lambda$v9Q9BIf7q8sZZYYcqMveXLmCf54(this.f$0, jsonArray, atomicReference, atomicReference2, (String) obj);
                    }
                });
                bufferedReaderNewBufferedFileReader.close();
                if (jsonArray.isEmpty()) {
                    return;
                }
                HashMap map2 = new HashMap(map);
                map2.put(Constants.SessionReplay.FIRST_TIMESTAMP, atomicReference.get());
                map2.put(Constants.SessionReplay.LAST_TIMESTAMP, atomicReference2.get());
                SessionReplayReporter.reportSessionReplayData(jsonArray.toString().getBytes(), map2);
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
        } catch (IOException e) {
            log.error("Error reading session replay file: " + file.getName(), e);
        }
    }

    public static /* synthetic */ void $r8$lambda$v9Q9BIf7q8sZZYYcqMveXLmCf54(CrashSessionReplayHandler crashSessionReplayHandler, JsonArray jsonArray, AtomicReference atomicReference, AtomicReference atomicReference2, String str) {
        crashSessionReplayHandler.getClass();
        if (str == null || str.isEmpty()) {
            return;
        }
        crashSessionReplayHandler.processSessionReplayLine(str, jsonArray, atomicReference, atomicReference2);
    }

    private void processSessionReplayLine(String str, JsonArray jsonArray, AtomicReference<Long> atomicReference, AtomicReference<Long> atomicReference2) {
        try {
            JsonObject jsonObject = (JsonObject) new Gson().fromJson(str, JsonObject.class);
            if (jsonObject.has(AnalyticsAttribute.TYPE_ATTRIBUTE) && (jsonObject.get(AnalyticsAttribute.TYPE_ATTRIBUTE).getAsInt() == 2 || jsonObject.get(AnalyticsAttribute.TYPE_ATTRIBUTE).getAsInt() == 3)) {
                updateTimestamps(jsonObject, atomicReference, atomicReference2);
            }
            jsonArray.add(jsonObject);
        } catch (JsonSyntaxException e) {
            log.error("Invalid JSON entry skipped [" + str + "]", e);
        }
    }

    private void updateTimestamps(JsonObject jsonObject, AtomicReference<Long> atomicReference, AtomicReference<Long> atomicReference2) {
        if (jsonObject.has("timestamp")) {
            long asLong = jsonObject.get("timestamp").getAsLong();
            if (atomicReference.get().longValue() == 0 && atomicReference2.get().longValue() == 0) {
                atomicReference.set(Long.valueOf(asLong));
                atomicReference2.set(Long.valueOf(asLong));
            } else if (asLong > atomicReference2.get().longValue()) {
                atomicReference2.set(Long.valueOf(asLong));
            } else if (asLong < atomicReference.get().longValue()) {
                atomicReference.set(Long.valueOf(asLong));
            }
        }
    }

    private void cleanupOldSessionReplayFiles() {
        File sessionReplayDataStore = getSessionReplayDataStore();
        final String sessionID = this.agentConfiguration.getSessionID();
        for (File file : (Set) Streams.list(sessionReplayDataStore).filter(new Predicate() { // from class: com.newrelic.agent.android.sessionReplay.CrashSessionReplayHandler$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return CrashSessionReplayHandler.$r8$lambda$EqKTnVy8DPmEDwohanuhtcJo1pU(sessionID, (File) obj);
            }
        }).collect(Collectors.toSet())) {
            if (!file.delete()) {
                log.warn("Failed to delete old session replay file: " + file.getName());
            }
        }
    }

    public static /* synthetic */ boolean $r8$lambda$EqKTnVy8DPmEDwohanuhtcJo1pU(String str, File file) {
        return file.isFile() && !file.getName().contains(str);
    }

    private File getSessionReplayDataStore() {
        return new File(System.getProperty("java.io.tmpdir", "/tmp"), Constants.SessionReplay.SESSION_REPLAY_DATA_DIR).getAbsoluteFile();
    }
}
