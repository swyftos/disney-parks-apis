package com.newrelic.agent.android.logging;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.FileBackedPayload;
import com.newrelic.agent.android.payload.PayloadSender;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import com.twilio.voice.VoiceURLConnection;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class LogForwarder extends PayloadSender {
    @Override // com.newrelic.agent.android.payload.PayloadSender
    public boolean shouldRetry() {
        return true;
    }

    public LogForwarder(File file, AgentConfiguration agentConfiguration) throws IOException {
        super(agentConfiguration);
        FileBackedPayload fileBackedPayload = new FileBackedPayload(file);
        fileBackedPayload.compress(true);
        this.payload = fileBackedPayload;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.payload.PayloadSender, java.util.concurrent.Callable
    public PayloadSender call() throws Exception {
        if (Agent.hasReachableNetworkConnection(null)) {
            this.timer.tic();
            return super.call();
        }
        PayloadSender.log.warn("LogForwarder: endpoint is not reachable. Will try later...");
        return this;
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    protected HttpURLConnection getConnection() throws IOException {
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) getCollectorURI().toURL().openConnection();
        httpsURLConnection.setRequestMethod(VoiceURLConnection.METHOD_TYPE_POST);
        httpsURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, "application/json");
        httpsURLConnection.setRequestProperty(Constants.Network.CONTENT_ENCODING_HEADER, "gzip");
        httpsURLConnection.setRequestProperty(Constants.Network.APPLICATION_LICENSE_HEADER, this.agentConfiguration.getApplicationToken());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        httpsURLConnection.setConnectTimeout((int) timeUnit.convert(10L, timeUnit2));
        httpsURLConnection.setReadTimeout((int) timeUnit.convert(10L, timeUnit2));
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setDoInput(true);
        return httpsURLConnection;
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    protected void onRequestResponse(HttpURLConnection httpURLConnection) throws IOException {
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode == 200 || responseCode == 202) {
            StatsEngine statsEngine = StatsEngine.SUPPORTABILITY;
            statsEngine.sampleTimeMs(MetricNames.SUPPORTABILITY_LOG_UPLOAD_TIME, this.timer.duration());
            AgentLog agentLog = PayloadSender.log;
            agentLog.debug("LogForwarder: Log data forwarding took " + this.timer.duration() + "ms");
            int payloadSize = getPayloadSize();
            statsEngine.sample(MetricNames.SUPPORTABILITY_LOG_UNCOMPRESSED, (float) payloadSize);
            agentLog.info("LogForwarder: [" + payloadSize + "] bytes successfully submitted.");
        } else if (responseCode == 408) {
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_LOG_UPLOAD_TIMEOUT);
            onFailedUpload("The request to submit the log data payload has timed out - (will try again later) - Response code [" + this.responseCode + "]");
        } else if (responseCode == 413) {
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_LOG_UPLOAD_REJECTED);
            onFailedUpload("The request was rejected due to payload size limits - Response code [" + this.responseCode + "]");
        } else if (responseCode == 429) {
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_LOG_UPLOAD_THROTTLED);
            onFailedUpload("Log upload requests have been throttled (will try again later) - Response code [" + this.responseCode + "]");
        } else if (responseCode == 500) {
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_LOG_REMOVED_REJECTED);
            onFailedUpload("The log data was rejected and will be deleted - Response code " + httpURLConnection.getResponseCode());
        } else {
            onFailedUpload("Something went wrong while forwarding (will try again later) - Response code " + httpURLConnection.getResponseCode());
        }
        PayloadSender.log.debug("Payload [" + this.payload.getUuid() + "] delivery took " + this.timer.duration() + "ms");
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    protected void onFailedUpload(String str) {
        PayloadSender.log.error("LogForwarder: " + str);
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_LOG_FAILED_UPLOAD);
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    protected void onRequestException(Exception exc) {
        onFailedUpload(exc.toString());
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    protected boolean shouldUploadOpportunistically() {
        return Agent.hasReachableNetworkConnection(null);
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    protected URI getCollectorURI() {
        return URI.create(getProtocol() + this.agentConfiguration.getCollectorHost() + "/mobile/logs");
    }
}
