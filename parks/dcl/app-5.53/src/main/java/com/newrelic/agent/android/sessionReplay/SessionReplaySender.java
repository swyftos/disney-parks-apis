package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.ApplicationFramework;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.harvest.HarvestConfiguration;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.Payload;
import com.newrelic.agent.android.payload.PayloadSender;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import com.twilio.voice.VoiceURLConnection;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplaySender extends PayloadSender {
    private HarvestConfiguration harvestConfiguration;
    protected Payload payload;
    private Map<String, Object> replayDataMap;

    public SessionReplaySender(byte[] bArr, AgentConfiguration agentConfiguration) {
        super(bArr, agentConfiguration);
    }

    public SessionReplaySender(Payload payload, AgentConfiguration agentConfiguration, HarvestConfiguration harvestConfiguration, Map<String, Object> map) throws IOException {
        super(payload, agentConfiguration);
        this.payload = payload;
        this.harvestConfiguration = harvestConfiguration;
        this.replayDataMap = map;
        setPayload(payload.getBytes());
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    protected HttpURLConnection getConnection() throws IOException {
        AnalyticsControllerImpl analyticsControllerImpl = AnalyticsControllerImpl.getInstance();
        HashMap map = new HashMap();
        map.put(Constants.SessionReplay.ENTITY_GUID, AgentConfiguration.getInstance().getEntityGuid());
        map.put(Constants.SessionReplay.IS_FIRST_CHUNK, String.valueOf(this.replayDataMap.get(Constants.SessionReplay.IS_FIRST_CHUNK)));
        map.put(Constants.SessionReplay.RRWEB_VERSION, Constants.SessionReplay.RRWEB_VERSION_VALUE);
        map.put(Constants.SessionReplay.DECOMPRESSED_BYTES, String.valueOf(this.replayDataMap.get(Constants.SessionReplay.DECOMPRESSED_BYTES)));
        map.put(Constants.SessionReplay.PAYLOAD_TYPE, Constants.SessionReplay.PAYLOAD_TYPE_STANDARD);
        map.put(Constants.SessionReplay.REPLAY_FIRST_TIMESTAMP, String.valueOf(this.replayDataMap.get(Constants.SessionReplay.FIRST_TIMESTAMP)));
        map.put(Constants.SessionReplay.REPLAY_LAST_TIMESTAMP, String.valueOf(this.replayDataMap.get(Constants.SessionReplay.LAST_TIMESTAMP)));
        map.put(Constants.SessionReplay.CONTENT_ENCODING, "gzip");
        map.put("appVersion", Agent.getApplicationInformation().getAppVersion());
        map.put(Constants.INSTRUMENTATION_PROVIDER, Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE);
        map.put(Constants.INSTRUMENTATION_NAME, AgentConfiguration.getInstance().getApplicationFramework().equals(ApplicationFramework.Native) ? Constants.INSTRUMENTATION_ANDROID_NAME : AgentConfiguration.getInstance().getApplicationFramework().name());
        map.put(Constants.INSTRUMENTATION_VERSION, AgentConfiguration.getInstance().getApplicationFrameworkVersion());
        map.put(Constants.INSTRUMENTATION_COLLECTOR_NAME, Constants.INSTRUMENTATION_ANDROID_NAME);
        for (AnalyticsAttribute analyticsAttribute : analyticsControllerImpl.getSessionAttributes()) {
            map.put(analyticsAttribute.getName(), analyticsAttribute.asJsonElement().getAsString());
        }
        map.put(Constants.SessionReplay.HAS_META, String.valueOf(this.replayDataMap.get(Constants.SessionReplay.HAS_META)));
        if (this.replayDataMap.get("sessionId") != null) {
            map.put("sessionId", String.valueOf(this.replayDataMap.get("sessionId")));
        }
        final StringBuilder sb = new StringBuilder();
        try {
            map.forEach(new BiConsumer() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplaySender$$ExternalSyntheticLambda0
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    SessionReplaySender.$r8$lambda$iw5ZvAS4PGKKFrlT0JEGsatB3Gc(this.f$0, sb, (String) obj, (String) obj2);
                }
            });
        } catch (Exception e) {
            PayloadSender.log.error("Error encoding attributes: " + e.getMessage());
        }
        return getHttpURLConnection(String.valueOf(getCollectorURI()) + "type=SessionReplay&app_id=" + this.harvestConfiguration.getApplication_id() + "&protocol_version=0&timestamp=" + System.currentTimeMillis() + "&attributes=" + String.valueOf(sb));
    }

    public static /* synthetic */ void $r8$lambda$iw5ZvAS4PGKKFrlT0JEGsatB3Gc(SessionReplaySender sessionReplaySender, StringBuilder sb, String str, String str2) {
        sessionReplaySender.getClass();
        if (sb.length() > 0) {
            sb.append(Constants.SessionReplay.URL_ENCODED_AMPERSAND);
        }
        sb.append(sessionReplaySender.encodeValue(str));
        sb.append(Constants.SessionReplay.URL_ENCODED_EQUALS);
        sb.append(sessionReplaySender.encodeValue(str2));
    }

    private HttpURLConnection getHttpURLConnection(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestMethod(VoiceURLConnection.METHOD_TYPE_POST);
        httpURLConnection.setRequestProperty(this.agentConfiguration.getAppTokenHeader(), this.agentConfiguration.getApplicationToken());
        httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, Constants.Network.ContentType.OCTET_STREAM);
        httpURLConnection.setRequestProperty(Constants.Network.CONTENT_ENCODING_HEADER, "gzip");
        return httpURLConnection;
    }

    private String encodeValue(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            PayloadSender.log.error("Encoding error: " + e.getMessage());
            return "";
        }
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    protected void onRequestResponse(HttpURLConnection httpURLConnection) throws IOException {
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode == 200 || responseCode == 202) {
            StatsEngine.get().sampleTimeMs(MetricNames.SUPPORTABILITY_SESSION_REPLAY_UPLOAD_TIME, this.timer.peek());
            int payloadSize = getPayloadSize();
            StatsEngine statsEngine = StatsEngine.SUPPORTABILITY;
            statsEngine.inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_COMPRESSED, payloadSize);
            statsEngine.inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_UNCOMPRESSED, ((Integer) this.replayDataMap.get(Constants.SessionReplay.DECOMPRESSED_BYTES)).intValue());
            PayloadSender.log.info("Session Replay Blob: [" + payloadSize + "] bytes successfully submitted.");
        } else if (responseCode == 403) {
            onFailedUpload("The data payload [" + this.payload.getUuid() + "] was rejected and will be deleted - Response code [" + responseCode + "]");
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_FAILED_UPLOAD, this.timer.peek());
        } else if (responseCode == 408) {
            onFailedUpload("The request to submit the payload [" + this.payload.getUuid() + "] has timed out (will try again later) - Response code [" + responseCode + "]");
            StatsEngine.get().sampleTimeMs(MetricNames.SUPPORTABILITY_SESSION_REPLAY_UPLOAD_TIMEOUT, this.timer.peek());
        } else if (responseCode == 414) {
            onFailedUpload("The request URL to submit the payload [" + this.payload.getUuid() + "] is to large (will try again later) - Response code [" + responseCode + "]");
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_URL_SIZE_LIMIT_EXCEEDED);
        } else if (responseCode == 429) {
            onFailedUpload("The request to submit the payload [" + this.payload.getUuid() + "] was throttled (will try again later) - Response code [" + responseCode + "]");
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_UPLOAD_THROTTLED);
        } else if (responseCode == 500) {
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_UPLOAD_REJECTED);
            onFailedUpload("Session Replay Blob upload requests have been throttled (will try again later) - Response code [" + responseCode + "]");
        } else {
            onFailedUpload("Something went wrong while submitting the payload [" + this.payload.getUuid() + "] - (will try again later) - Response code [" + responseCode + "]");
        }
        PayloadSender.log.debug("Payload [" + this.payload.getUuid() + "] delivery took " + this.timer.toc() + "ms");
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    protected void onFailedUpload(String str) {
        PayloadSender.log.error(str);
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_FAILED_UPLOAD);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.payload.PayloadSender, java.util.concurrent.Callable
    public PayloadSender call() throws Exception {
        if (shouldUploadOpportunistically()) {
            this.timer.tic();
            return super.call();
        }
        PayloadSender.log.warn("Session Replay: endpoint is not reachable. Will try later...");
        return this;
    }

    @Override // com.newrelic.agent.android.payload.PayloadSender
    protected URI getCollectorURI() {
        return URI.create(getProtocol() + this.agentConfiguration.getCollectorHost() + "/mobile/blobs?");
    }
}
