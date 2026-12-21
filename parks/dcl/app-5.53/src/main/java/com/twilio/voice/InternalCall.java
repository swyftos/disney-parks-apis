package com.twilio.voice;

import android.content.Context;
import android.os.Handler;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
abstract class InternalCall implements EventPublisher.EventPublisherListener {
    private static final String TEMP_CALL_SID_PREFIX = "TSID";
    private static final Logger logger = Logger.getLogger(InternalCall.class);
    String bridgeToken;
    String codecParams;
    Context context;
    Constants.Direction direction;
    boolean disconnectCalled;
    String from;
    String gateway;
    Handler handler;
    boolean isMuted;
    boolean isOnHold;
    private JSONArray payload;
    EventPublisher publisher;
    String region;
    String selectedCodec;
    String selectedRegion = Voice.region;
    String sid;
    Call.State state;
    final String tempCallSid;
    String to;
    private final UUID uuid;

    public abstract void disconnect();

    public abstract String getSid();

    public abstract Call.State getState();

    public abstract boolean isMuted();

    public abstract void mute(boolean z);

    public abstract void sendDigits(String str);

    InternalCall() {
        UUID uuidRandomUUID = UUID.randomUUID();
        this.uuid = uuidRandomUUID;
        this.tempCallSid = TEMP_CALL_SID_PREFIX + uuidRandomUUID;
    }

    void setSid(String str) {
        this.sid = str;
    }

    boolean isValidState() {
        return this.state != Call.State.DISCONNECTED;
    }

    @Override // com.twilio.voice.EventPublisher.EventPublisherListener
    public void onError(VoiceException voiceException) {
        logger.e("Error publishing data : " + voiceException.getMessage() + ":" + voiceException.getErrorCode());
    }

    void onSample(RTCStatsSample rTCStatsSample) {
        this.payload = InsightsUtils.publishMetrics(rTCStatsSample, this.sid, this.direction, this.payload, this.publisher);
    }

    void publishFeedbackEvent(Call.Score score, Call.Issue issue) {
        EventPayload eventPayloadBuild;
        String str;
        logger.d("Publishing event feedback event");
        if (score == Call.Score.NOT_REPORTED && issue == Call.Issue.NOT_REPORTED) {
            eventPayloadBuild = createEventPayloadBuilder().build();
            str = "received-none";
        } else {
            eventPayloadBuild = createEventPayloadBuilder().score(score).issue(issue).build();
            str = "received";
        }
        try {
            JSONObject payload = eventPayloadBuild.getPayload();
            EventPublisher eventPublisher = this.publisher;
            Constants.SeverityLevel severityLevel = Constants.SeverityLevel.INFO;
            this.publisher.publish(severityLevel, EventGroupType.FEEDBACK_EVENT_GROUP, str, eventPublisher.createEvent(severityLevel, EventGroupType.FEEDBACK_EVENT_GROUP, str, payload));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    EventPayload.Builder createEventPayloadBuilder() {
        return new EventPayload.Builder().callSid(this.sid).tempCallSid(this.tempCallSid).direction(this.direction).selectedRegion(this.selectedRegion).gateway(this.gateway).region(this.region).productName(Constants.getClientSdkProductName()).clientName(Utils.parseClientIdentity(this.to)).payLoadType("application/json");
    }

    EventPayload.Builder createEventPayloadBuilderForSettingsEvent() {
        return createEventPayloadBuilder().codecParams(this.codecParams).selectedCodec(this.selectedCodec);
    }

    EventPublisher getPublisher() {
        return this.publisher;
    }
}
