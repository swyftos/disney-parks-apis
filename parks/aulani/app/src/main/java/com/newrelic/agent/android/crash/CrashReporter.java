package com.newrelic.agent.android.crash;

import androidx.compose.animation.core.MutatorMutex$;
import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.PayloadController;
import com.newrelic.agent.android.payload.PayloadReporter;
import com.newrelic.agent.android.payload.PayloadSender;
import com.newrelic.agent.android.sessionReplay.CrashSessionReplayHandler;
import com.newrelic.agent.android.stats.StatsEngine;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class CrashReporter extends PayloadReporter {
    protected static AtomicReference<CrashReporter> instance = new AtomicReference<>(null);
    private static boolean jitCrashReporting = false;
    protected final CrashStore crashStore;
    private final CrashSessionReplayHandler sessionReplayHandler;
    private final UncaughtExceptionHandler uncaughtExceptionHandler;

    public static CrashReporter getInstance() {
        return instance.get();
    }

    public static CrashReporter initialize(AgentConfiguration agentConfiguration) {
        MutatorMutex$.ExternalSyntheticBackportWithForwarding0.m(instance, (Object) null, new CrashReporter(agentConfiguration));
        Harvest.addHarvestListener(instance.get());
        return instance.get();
    }

    public static void shutdown() {
        if (isInitialized()) {
            instance.get().stop();
            instance.set(null);
        }
    }

    public static void setReportCrashes(boolean z) {
        if (isInitialized()) {
            jitCrashReporting = z;
        }
    }

    public static boolean getReportCrashes() {
        return jitCrashReporting;
    }

    public static UncaughtExceptionHandler getUncaughtExceptionHandler() {
        if (isInitialized()) {
            return instance.get().uncaughtExceptionHandler;
        }
        return null;
    }

    protected static boolean isInitialized() {
        return instance.get() != null;
    }

    protected CrashReporter(AgentConfiguration agentConfiguration) {
        super(agentConfiguration);
        this.uncaughtExceptionHandler = new UncaughtExceptionHandler(this);
        this.crashStore = agentConfiguration.getCrashStore();
        this.sessionReplayHandler = new CrashSessionReplayHandler(agentConfiguration);
        this.isEnabled.set(FeatureFlag.featureEnabled(FeatureFlag.CrashReporting));
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void start() {
        if (isInitialized()) {
            if (isEnabled()) {
                if (this.isStarted.compareAndSet(false, true)) {
                    this.uncaughtExceptionHandler.installExceptionHandler();
                    jitCrashReporting = this.agentConfiguration.getReportCrashes();
                    return;
                }
                return;
            }
            log.warn("CrashReporter: Crash reporting feature is disabled.");
            return;
        }
        log.error("CrashReporter: Must initialize PayloadController first.");
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    protected void stop() {
        if (getUncaughtExceptionHandler() != null) {
            getUncaughtExceptionHandler().resetExceptionHandler();
        }
    }

    protected void reportSavedCrashes() {
        CrashStore crashStore = this.crashStore;
        if (crashStore != null) {
            for (Crash crash : crashStore.fetchAll()) {
                if (crash.isStale()) {
                    this.crashStore.delete(crash);
                    log.info("CrashReporter: Crash [" + crash.getUuid().toString() + "] has become stale, and has been removed");
                    StatsEngine.get().inc(MetricNames.SUPPORTABILITY_CRASH_REMOVED_STALE);
                } else {
                    reportCrash(crash);
                }
            }
        }
    }

    protected Future reportCrash(final Crash crash) {
        if (crash != null) {
            if (this.agentConfiguration.getSessionReplayConfiguration().isEnabled()) {
                this.sessionReplayHandler.handleCrashSessionReplay(crash);
            }
            boolean zIsValid = crash.getDataToken().isValid();
            if (!isEnabled()) {
                log.warn("CrashReporter: agent has not successfully connected and cannot report crashes.");
            } else {
                if (zIsValid) {
                    CrashSender crashSender = new CrashSender(crash, this.agentConfiguration);
                    if (crash.asJsonObject().toString().getBytes().length > 1000000) {
                        StatsEngine.notice().inc(MetricNames.SUPPORTABILITY_MAXPAYLOADSIZELIMIT_ENDPOINT.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "mobile_crash"));
                        this.crashStore.delete(crash);
                        log.error("Unable to upload crashes because payload is larger than 1 MB, crash report is discarded.");
                        return null;
                    }
                    PayloadSender.CompletionHandler completionHandler = new PayloadSender.CompletionHandler() { // from class: com.newrelic.agent.android.crash.CrashReporter.1
                        @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
                        public void onResponse(PayloadSender payloadSender) {
                            if (payloadSender.isSuccessfulResponse()) {
                                if (CrashReporter.this.crashStore != null) {
                                    CrashReporter.this.crashStore.delete(crash);
                                }
                                StatsEngine.get().sampleMetricDataUsage(MetricNames.SUPPORTABILITY_SUBDESTINATION_OUTPUT_BYTES.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "mobile_crash"), crash.asJsonObject().toString().getBytes().length, 0.0f);
                                return;
                            }
                            if (FeatureFlag.featureEnabled(FeatureFlag.OfflineStorage)) {
                                CrashReporter.log.warn("CrashReporter didn't send due to lack of network connection");
                            }
                        }

                        @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
                        public void onException(PayloadSender payloadSender, Exception exc) {
                            CrashReporter.log.error("CrashReporter: Crash upload failed: " + String.valueOf(exc));
                        }
                    };
                    if (!crashSender.shouldUploadOpportunistically()) {
                        log.warn("CrashReporter: network is unreachable. Crash will be uploaded on next app launch");
                    }
                    return PayloadController.submitPayload(crashSender, completionHandler);
                }
                log.warn("CrashReporter: attempted to report null crash.");
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:14:0x002a, B:16:0x002e, B:19:0x0034, B:21:0x003c), top: B:26:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0032 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0034 A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:14:0x002a, B:16:0x002e, B:19:0x0034, B:21:0x003c), top: B:26:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[Catch: Exception -> 0x0044, TRY_LEAVE, TryCatch #0 {Exception -> 0x0044, blocks: (B:14:0x002a, B:16:0x002e, B:19:0x0034, B:21:0x003c), top: B:26:0x002a }] */
    public void storeAndReportCrash(Crash crash, boolean z) {
        CrashStore crashStore;
        boolean zStore2;
        try {
            if ((z && jitCrashReporting) || (crashStore = this.crashStore) == null) {
                log.warn("CrashReporter: attempted to store crash without a crash store.");
            } else {
                if (crash != null) {
                    zStore2 = crashStore.store(crash);
                    if (!zStore2) {
                        log.warn("CrashReporter: failed to store passed crash.");
                    }
                } else {
                    log.warn("CrashReporter: attempted to store null crash.");
                }
                if (jitCrashReporting) {
                    reportCrash(crash);
                    return;
                } else if (zStore2) {
                    log.debug("CrashReporter: Crash has been recorded and will be uploaded during the next app launch.");
                    return;
                } else {
                    log.error("CrashReporter: Crash was dropped (Crash not stored and Just-in-time crash reporting is disabled).");
                    return;
                }
            }
            if (jitCrashReporting) {
                reportCrash(crash);
                return;
            } else if (zStore2) {
                log.debug("CrashReporter: Crash has been recorded and will be uploaded during the next app launch.");
                return;
            } else {
                log.error("CrashReporter: Crash was dropped (Crash not stored and Just-in-time crash reporting is disabled).");
                return;
            }
        } catch (Exception e) {
            log.warn("CrashReporter.storeAndReportCrash(Crash): " + String.valueOf(e));
            return;
        }
        zStore2 = false;
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestConnected() {
        PayloadController.submitCallable(new Callable() { // from class: com.newrelic.agent.android.crash.CrashReporter.2
            @Override // java.util.concurrent.Callable
            public Void call() {
                CrashReporter.this.reportSavedCrashes();
                return null;
            }
        });
    }
}
