package com.newrelic.agent.android.crash;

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
import com.newrelic.agent.android.util.Constants;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
        instance.compareAndSet(null, new CrashReporter(agentConfiguration));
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
            PayloadReporter.log.warn("CrashReporter: Crash reporting feature is disabled.");
            return;
        }
        PayloadReporter.log.error("CrashReporter: Must initialize PayloadController first.");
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
                    PayloadReporter.log.info("CrashReporter: Crash [" + crash.getUuid().toString() + "] has become stale, and has been removed");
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
                PayloadReporter.log.warn("CrashReporter: agent has not successfully connected and cannot report crashes.");
            } else {
                if (zIsValid) {
                    CrashSender crashSender = new CrashSender(crash, this.agentConfiguration);
                    if (crash.asJsonObject().toString().getBytes().length > Constants.Network.MAX_PAYLOAD_SIZE) {
                        StatsEngine.notice().inc(MetricNames.SUPPORTABILITY_MAXPAYLOADSIZELIMIT_ENDPOINT.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "mobile_crash"));
                        this.crashStore.delete(crash);
                        PayloadReporter.log.error("Unable to upload crashes because payload is larger than 1 MB, crash report is discarded.");
                        return null;
                    }
                    PayloadSender.CompletionHandler completionHandler = new PayloadSender.CompletionHandler() { // from class: com.newrelic.agent.android.crash.CrashReporter.1
                        @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
                        public void onResponse(PayloadSender payloadSender) {
                            if (payloadSender.isSuccessfulResponse()) {
                                CrashStore crashStore = CrashReporter.this.crashStore;
                                if (crashStore != null) {
                                    crashStore.delete(crash);
                                }
                                StatsEngine.get().sampleMetricDataUsage(MetricNames.SUPPORTABILITY_SUBDESTINATION_OUTPUT_BYTES.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "mobile_crash"), crash.asJsonObject().toString().getBytes().length, 0.0f);
                                return;
                            }
                            if (FeatureFlag.featureEnabled(FeatureFlag.OfflineStorage)) {
                                PayloadReporter.log.warn("CrashReporter didn't send due to lack of network connection");
                            }
                        }

                        @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
                        public void onException(PayloadSender payloadSender, Exception exc) {
                            PayloadReporter.log.error("CrashReporter: Crash upload failed: " + String.valueOf(exc));
                        }
                    };
                    if (!crashSender.shouldUploadOpportunistically()) {
                        PayloadReporter.log.warn("CrashReporter: network is unreachable. Crash will be uploaded on next app launch");
                    }
                    return PayloadController.submitPayload(crashSender, completionHandler);
                }
                PayloadReporter.log.warn("CrashReporter: attempted to report null crash.");
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:11:0x0024, B:13:0x0028, B:16:0x002e, B:18:0x0036), top: B:23:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x002c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x002e A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:11:0x0024, B:13:0x0028, B:16:0x002e, B:18:0x0036), top: B:23:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0036 A[Catch: Exception -> 0x003e, TRY_LEAVE, TryCatch #0 {Exception -> 0x003e, blocks: (B:11:0x0024, B:13:0x0028, B:16:0x002e, B:18:0x0036), top: B:23:0x0024 }] */
    public void storeAndReportCrash(Crash crash) {
        boolean zStore;
        CrashStore crashStore = this.crashStore;
        try {
            if (crashStore == null) {
                PayloadReporter.log.warn("CrashReporter: attempted to store crash without a crash store.");
            } else {
                if (crash != null) {
                    zStore = crashStore.store(crash);
                    if (!zStore) {
                        PayloadReporter.log.warn("CrashReporter: failed to store passed crash.");
                    }
                } else {
                    PayloadReporter.log.warn("CrashReporter: attempted to store null crash.");
                }
                if (jitCrashReporting) {
                    reportCrash(crash);
                    return;
                } else if (zStore) {
                    PayloadReporter.log.debug("CrashReporter: Crash has been recorded and will be uploaded during the next app launch.");
                    return;
                } else {
                    PayloadReporter.log.error("CrashReporter: Crash was dropped (Crash not stored and Just-in-time crash reporting is disabled).");
                    return;
                }
            }
            if (jitCrashReporting) {
                reportCrash(crash);
                return;
            } else if (zStore) {
                PayloadReporter.log.debug("CrashReporter: Crash has been recorded and will be uploaded during the next app launch.");
                return;
            } else {
                PayloadReporter.log.error("CrashReporter: Crash was dropped (Crash not stored and Just-in-time crash reporting is disabled).");
                return;
            }
        } catch (Exception e) {
            PayloadReporter.log.warn("CrashReporter.storeAndReportCrash(Crash): " + String.valueOf(e));
            return;
        }
        zStore = false;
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
