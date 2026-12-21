package com.twilio.voice;

import android.os.Handler;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class CallMessageListenerProxy implements Call.CallMessageListener {
    private final Call.CallMessageListener callMessageListener;
    private Handler handler = Utils.createHandler();
    private final EventPublisher publisher;

    public CallMessageListenerProxy(EventPublisher eventPublisher, Call.CallMessageListener callMessageListener) {
        this.publisher = eventPublisher;
        this.callMessageListener = callMessageListener;
    }

    @Override // com.twilio.voice.Call.CallMessageListener
    public void onMessageReceived(final String str, final CallMessage callMessage) {
        InsightsUtils.publishCallMessageReceivedEvent(this.publisher, new EventPayload.Builder().productName(Constants.getClientSdkProductName()).callSid(str).payLoadType("application/json").callMessageEventType(Constants.CallMessageEventType.RECEIVED).voiceEventSid(callMessage.getVoiceEventSID()).build());
        if (this.callMessageListener != null) {
            this.handler.post(new Runnable() { // from class: com.twilio.voice.CallMessageListenerProxy$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.callMessageListener.onMessageReceived(str, callMessage);
                }
            });
        }
    }

    @Override // com.twilio.voice.Call.CallMessageListener
    public void onMessageSent(final String str, final String str2) {
        InsightsUtils.publishCallMessageSentEvent(this.publisher, new EventPayload.Builder().productName(Constants.getClientSdkProductName()).callSid(str).payLoadType("application/json").callMessageEventType(Constants.CallMessageEventType.SENT).voiceEventSid(str2).build());
        if (this.callMessageListener != null) {
            this.handler.post(new Runnable() { // from class: com.twilio.voice.CallMessageListenerProxy$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.callMessageListener.onMessageSent(str, str2);
                }
            });
        }
    }

    @Override // com.twilio.voice.Call.CallMessageListener
    public void onMessageFailure(final String str, final String str2, final VoiceException voiceException) {
        InsightsUtils.publishCallMessageSendFailedEvent(this.publisher, new EventPayload.Builder().productName(Constants.getClientSdkProductName()).callSid(str).payLoadType("application/json").voiceEventSid(str2).errorCode(Long.valueOf(voiceException.getErrorCode())).errorMessage(voiceException.getLocalizedMessage()).build());
        if (this.callMessageListener != null) {
            this.handler.post(new Runnable() { // from class: com.twilio.voice.CallMessageListenerProxy$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.callMessageListener.onMessageFailure(str, str2, voiceException);
                }
            });
        }
    }
}
