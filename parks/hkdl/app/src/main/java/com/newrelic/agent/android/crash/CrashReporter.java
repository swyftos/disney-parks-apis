package com.newrelic.agent.android.crash;

import androidx.camera.view.i;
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

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class CrashReporter extends PayloadReporter {
    protected static AtomicReference<CrashReporter> instance = new AtomicReference<>(null);
    private static boolean jitCrashReporting = false;
    protected final CrashStore crashStore;
    private final CrashSessionReplayHandler sessionReplayHandler;
    private final UncaughtExceptionHandler uncaughtExceptionHandler;

    protected CrashReporter(AgentConfiguration agentConfiguration) {
        super(agentConfiguration);
        this.uncaughtExceptionHandler = new UncaughtExceptionHandler(this);
        this.crashStore = agentConfiguration.getCrashStore();
        this.sessionReplayHandler = new CrashSessionReplayHandler(agentConfiguration);
        this.isEnabled.set(FeatureFlag.featureEnabled(FeatureFlag.CrashReporting));
    }

    public static CrashReporter getInstance() {
        return instance.get();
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

    public static CrashReporter initialize(AgentConfiguration agentConfiguration) {
        i.a(instance, (Object) null, new CrashReporter(agentConfiguration));
        Harvest.addHarvestListener(instance.get());
        return instance.get();
    }

    protected static boolean isInitialized() {
        return instance.get() != null;
    }

    public static void setReportCrashes(boolean z) {
        if (isInitialized()) {
            jitCrashReporting = z;
        }
    }

    public static void shutdown() {
        if (isInitialized()) {
            instance.get().stop();
            instance.set(null);
        }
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
                    if (crash.asJsonObject().toString().getBytes().length <= Constants.Network.MAX_PAYLOAD_SIZE) {
                        PayloadSender.CompletionHandler completionHandler = new PayloadSender.CompletionHandler() { // from class: com.newrelic.agent.android.crash.CrashReporter.1
                            @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
                            public void onException(PayloadSender payloadSender, Exception exc) {
                                PayloadReporter.log.error("CrashReporter: Crash upload failed: " + String.valueOf(exc));
                            }

                            @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
                            public void onResponse(PayloadSender payloadSender) {
                                if (!payloadSender.isSuccessfulResponse()) {
                                    if (FeatureFlag.featureEnabled(FeatureFlag.OfflineStorage)) {
                                        PayloadReporter.log.warn("CrashReporter didn't send due to lack of network connection");
                                    }
                                } else {
                                    CrashStore crashStore = CrashReporter.this.crashStore;
                                    if (crashStore != null) {
                                        crashStore.delete(crash);
                                    }
                                    StatsEngine.get().sampleMetricDataUsage(MetricNames.SUPPORTABILITY_SUBDESTINATION_OUTPUT_BYTES.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "mobile_crash"), crash.asJsonObject().toString().getBytes().length, 0.0f);
                                }
                            }
                        };
                        if (!crashSender.shouldUploadOpportunistically()) {
                            PayloadReporter.log.warn("CrashReporter: network is unreachable. Crash will be uploaded on next app launch");
                        }
                        return PayloadController.submitPayload(crashSender, completionHandler);
                    }
                    StatsEngine.notice().inc(MetricNames.SUPPORTABILITY_MAXPAYLOADSIZELIMIT_ENDPOINT.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "mobile_crash"));
                    this.crashStore.delete(crash);
                    PayloadReporter.log.error("Unable to upload crashes because payload is larger than 1 MB, crash report is discarded.");
                    return null;
                }
                PayloadReporter.log.warn("CrashReporter: attempted to report null crash.");
            }
        }
        return null;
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

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void start() {
        if (!isInitialized()) {
            PayloadReporter.log.error("CrashReporter: Must initialize PayloadController first.");
            return;
        }
        if (!isEnabled()) {
            PayloadReporter.log.warn("CrashReporter: Crash reporting feature is disabled.");
        } else if (this.isStarted.compareAndSet(false, true)) {
            this.uncaughtExceptionHandler.installExceptionHandler();
            jitCrashReporting = this.agentConfiguration.getReportCrashes();
        }
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    protected void stop() {
        if (getUncaughtExceptionHandler() != null) {
            getUncaughtExceptionHandler().resetExceptionHandler();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:14:0x002a, B:16:0x002e, B:19:0x0034, B:21:0x003c), top: B:26:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0032 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0034 A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:14:0x002a, B:16:0x002e, B:19:0x0034, B:21:0x003c), top: B:26:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[Catch: Exception -> 0x0044, TRY_LEAVE, TryCatch #0 {Exception -> 0x0044, blocks: (B:14:0x002a, B:16:0x002e, B:19:0x0034, B:21:0x003c), top: B:26:0x002a }] */
    public void storeAndReportCrash(Crash crash, boolean z) {
        CrashStore crashStore;
        boolean zStore2;
        try {
            if ((!z || !jitCrashReporting) && (crashStore = this.crashStore) != null) {
                if (crash != null) {
                    zStore2 = crashStore.store(crash);
                    if (!zStore2) {
                        PayloadReporter.log.warn("CrashReporter: failed to store passed crash.");
                    }
                } else {
                    PayloadReporter.log.warn("CrashReporter: attempted to store null crash.");
                }
                if (jitCrashReporting) {
                    reportCrash(crash);
                    return;
                } else if (zStore2) {
                    PayloadReporter.log.debug("CrashReporter: Crash has been recorded and will be uploaded during the next app launch.");
                    return;
                } else {
                    PayloadReporter.log.error("CrashReporter: Crash was dropped (Crash not stored and Just-in-time crash reporting is disabled).");
                    return;
                }
            }
            PayloadReporter.log.warn("CrashReporter: attempted to store crash without a crash store.");
            if (jitCrashReporting) {
                reportCrash(crash);
                return;
            } else if (zStore2) {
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
        zStore2 = false;
    }
}
