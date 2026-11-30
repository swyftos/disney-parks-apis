package com.newrelic.agent.android.sessionReplay;

import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.harvest.HarvestConfiguration;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.Payload;
import com.newrelic.agent.android.payload.PayloadController;
import com.newrelic.agent.android.payload.PayloadReporter;
import com.newrelic.agent.android.payload.PayloadSender;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class SessionReplayReporter extends PayloadReporter {
    protected static final AtomicReference<SessionReplayReporter> instance = new AtomicReference<>(null);
    private Boolean hasMeta;
    protected final Callable reportCachedSessionReplayDataCallable;
    protected final SessionReplayStore sessionReplayStore;

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void stop() {
    }

    public static SessionReplayReporter getInstance() {
        return instance.get();
    }

    public static SessionReplayReporter initialize(AgentConfiguration agentConfiguration) {
        AtomicReference<SessionReplayReporter> atomicReference = instance;
        MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(atomicReference, null, new SessionReplayReporter(agentConfiguration));
        return atomicReference.get();
    }

    public static void shutdown() {
        if (isInitialized()) {
            try {
                instance.get().stop();
            } finally {
                instance.set(null);
            }
        }
    }

    public static boolean reportSessionReplayData(byte[] bArr, Map<String, Object> map) {
        if (isInitialized()) {
            instance.get().storeAndReportSessionReplayData(new Payload(bArr), map);
            return true;
        }
        PayloadReporter.log.error("SessionReplayDataReporter not initialized");
        return false;
    }

    private static byte[] gzipCompress(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                gZIPOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    protected static boolean isInitialized() {
        return instance.get() != null;
    }

    protected SessionReplayReporter(AgentConfiguration agentConfiguration) {
        super(agentConfiguration);
        this.hasMeta = Boolean.TRUE;
        this.reportCachedSessionReplayDataCallable = new Callable() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayReporter.1
            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                SessionReplayReporter.this.reportCachedSessionReplayData();
                return null;
            }
        };
        this.sessionReplayStore = agentConfiguration.getSessionReplayStore();
        this.isEnabled.set(FeatureFlag.featureEnabled(FeatureFlag.HandledExceptions));
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void start() {
        if (PayloadController.isInitialized()) {
            if (isEnabled()) {
                this.isStarted.compareAndSet(false, true);
                return;
            }
            return;
        }
        PayloadReporter.log.error("SessionReplayDataReporter.start(): Must initialize PayloadController first.");
    }

    protected void reportCachedSessionReplayData() {
        if (isInitialized()) {
            reportSessionReplayData(this.agentConfiguration.getSessionReplayStore().fetchAll().get(0).toString().getBytes(), (Map<String, Object>) null);
        } else {
            PayloadReporter.log.error("SessionReplayDataReporter not initialized");
        }
    }

    public Future reportSessionReplayData(Payload payload, Map<String, Object> map) throws IOException {
        map.put(Constants.SessionReplay.HAS_META, this.hasMeta);
        map.put(Constants.SessionReplay.DECOMPRESSED_BYTES, Integer.valueOf(payload.getBytes().length));
        byte[] bArrGzipCompress = gzipCompress(payload.getBytes());
        if (bArrGzipCompress.length > Constants.Network.MAX_PAYLOAD_SIZE) {
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MAXPAYLOADSIZELIMIT_ENDPOINT.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR).replace(MetricNames.TAG_SUBDESTINATION, "SessionReplay"));
            PayloadReporter.log.warn("SessionReplayReporter.reportSessionReplayData(Payload): Payload size exceeds maximum allowed size. Payload not sent.");
            return null;
        }
        return PayloadController.submitPayload(new SessionReplaySender(new Payload(bArrGzipCompress), getAgentConfiguration(), HarvestConfiguration.getDefaultHarvestConfiguration(), map), new PayloadSender.CompletionHandler() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayReporter.2
            @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
            public void onResponse(PayloadSender payloadSender) {
                if (!payloadSender.isSuccessfulResponse() && FeatureFlag.featureEnabled(FeatureFlag.OfflineStorage)) {
                    PayloadReporter.log.warn("SessionReplayReporter didn't send due to lack of network connection");
                }
            }

            @Override // com.newrelic.agent.android.payload.PayloadSender.CompletionHandler
            public void onException(PayloadSender payloadSender, Exception exc) {
                PayloadReporter.log.error("SessionReplayReporter.reportSessionReplayData(Payload): " + String.valueOf(exc));
            }
        });
    }

    public void storeAndReportSessionReplayData(Payload payload, Map<String, Object> map) {
        try {
            reportSessionReplayData(payload, map);
        } catch (IOException e) {
            PayloadReporter.log.error("SessionReplayReporter.storeAndReportSessionReplayData(Payload): " + String.valueOf(e));
        }
    }
}
