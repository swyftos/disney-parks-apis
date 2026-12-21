package com.twilio.voice;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.util.Pair;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class CallInviteProxy implements MessageListener {
    private static final Logger logger = Logger.getLogger(CallInviteProxy.class);
    private Call call;
    private CallInvite callInvite;
    String codecParams;
    private final Context context;
    private Call.EventListener eventListener;
    private String gateway;
    private final Handler handler;
    private final MediaFactory mediaFactory;
    private final MessageListener messageListener;
    long nativeCallInviteProxy;
    private EventPublisher publisher;
    private String region;
    String selectedCodec;
    private String tempCallSid;
    private final ThreadUtils.ThreadChecker threadChecker;
    private boolean released = false;
    private ConnectivityReceiver connectivityReceiver = null;
    private String selectedRegion = Voice.region;
    private final Call.EventListener eventListenerProxy = new AnonymousClass1();

    private native void nativeNetworkChange(long j, Voice.NetworkChangeEvent networkChangeEvent);

    private native void nativeRelease(long j);

    private native String nativeSendMessage(long j, CallMessage callMessage);

    /* JADX INFO: renamed from: com.twilio.voice.CallInviteProxy$1, reason: invalid class name */
    class AnonymousClass1 implements Call.EventListener {
        AnonymousClass1() {
        }

        @Override // com.twilio.voice.Call.EventListener
        public void onEvent(final Map<String, Pair<String, Class>> map) {
            CallInviteProxy.this.handler.post(new Runnable() { // from class: com.twilio.voice.CallInviteProxy$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CallInviteProxy.AnonymousClass1.m2418$r8$lambda$sP4q1fgpfQrVOtUclbVJDqMJ1o(this.f$0, map);
                }
            });
        }

        /* JADX INFO: renamed from: $r8$lambda$sP4q1fgpfQrVOtUclbVJDqM-J1o, reason: not valid java name */
        public static /* synthetic */ void m2418$r8$lambda$sP4q1fgpfQrVOtUclbVJDqMJ1o(AnonymousClass1 anonymousClass1, Map map) {
            CallInviteProxy.this.threadChecker.checkIsOnValidThread();
            CallInviteProxy.logger.d("CallInviteProxy::eventListenerProxy::onEvent(...)");
            if (((String) ((Pair) map.get(EventKeys.EVENT_GROUP)).first).equals(EventGroupType.REGISTRATION_EVENT_GROUP) && ((String) ((Pair) map.get("name")).first).equals("unsupported-cancel-message-error")) {
                CallInviteProxy.this.release((String) ((Pair) map.get(EventKeys.CALL_SID_KEY)).first);
            }
            if (CallInviteProxy.this.eventListener != null) {
                CallInviteProxy.this.eventListener.onEvent(map);
            }
            CallInviteProxy.this.publishEvent(map);
        }

        @Override // com.twilio.voice.Call.EventListener
        public void onMetric(final Map<String, Pair<String, Class>> map) {
            CallInviteProxy.this.handler.post(new Runnable() { // from class: com.twilio.voice.CallInviteProxy$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    CallInviteProxy.AnonymousClass1.m2417$r8$lambda$83oeq9SC3ZI9zRSVYA8UqTNzlA(this.f$0, map);
                }
            });
        }

        /* JADX INFO: renamed from: $r8$lambda$83oeq9SC3ZI9zRSVYA8UqTNzl-A, reason: not valid java name */
        public static /* synthetic */ void m2417$r8$lambda$83oeq9SC3ZI9zRSVYA8UqTNzlA(AnonymousClass1 anonymousClass1, Map map) {
            CallInviteProxy.this.threadChecker.checkIsOnValidThread();
            CallInviteProxy.logger.d("onMetric");
            if (CallInviteProxy.this.eventListener != null) {
                CallInviteProxy.this.eventListener.onMetric(map);
            }
            if (((String) ((Pair) map.get(EventKeys.EVENT_GROUP)).first).equals(EventGroupType.CALL_QUALITY_STATS_GROUP)) {
                CallInviteProxy.this.call.onSample(InsightsUtils.createRtcSample(map));
            }
        }
    }

    @Override // com.twilio.voice.MessageListener
    public void onCallInvite(final CallInvite callInvite) {
        this.handler.post(new Runnable() { // from class: com.twilio.voice.CallInviteProxy$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                CallInviteProxy.$r8$lambda$KrS67fDEDoaHy8Cg_VxxlhYmJhs(this.f$0, callInvite);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$KrS67fDEDoaHy8Cg_VxxlhYmJhs(CallInviteProxy callInviteProxy, CallInvite callInvite) {
        callInviteProxy.threadChecker.checkIsOnValidThread();
        callInviteProxy.threadChecker.checkIsOnValidThread();
        logger.d("onCallInvite");
        Voice.callInviteProxyMap.put(callInvite.getCallSid(), callInviteProxy);
        callInviteProxy.registerConnectivityBroadcastReceiver();
        callInviteProxy.messageListener.onCallInvite(callInvite);
    }

    @Override // com.twilio.voice.MessageListener
    public void onCancelledCallInvite(final CancelledCallInvite cancelledCallInvite, final CallException callException) {
        this.handler.post(new Runnable() { // from class: com.twilio.voice.CallInviteProxy$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CallInviteProxy.$r8$lambda$TcL3gILMKtTOuHsXelkHOUt2lUI(this.f$0, callException, cancelledCallInvite);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$TcL3gILMKtTOuHsXelkHOUt2lUI(CallInviteProxy callInviteProxy, CallException callException, CancelledCallInvite cancelledCallInvite) {
        Object objValueOf;
        callInviteProxy.threadChecker.checkIsOnValidThread();
        Logger logger2 = logger;
        StringBuilder sb = new StringBuilder();
        sb.append("onCancelledCallInvite: CallException code: ");
        if (callException == null) {
            objValueOf = SafeJsonPrimitive.NULL_STRING;
        } else {
            objValueOf = Integer.valueOf(callException.getErrorCode());
        }
        sb.append(objValueOf);
        logger2.d(sb.toString());
        boolean z = callInviteProxy.released;
        callInviteProxy.release(cancelledCallInvite.getCallSid());
        if (z) {
            return;
        }
        callInviteProxy.messageListener.onCancelledCallInvite(cancelledCallInvite, callException);
    }

    synchronized void setEventListener(Call.EventListener eventListener) {
        this.threadChecker.checkIsOnValidThread();
        this.eventListener = eventListener;
    }

    synchronized void setCall(Call call) {
        this.threadChecker.checkIsOnValidThread();
        this.call = call;
    }

    synchronized void setTempCallSid(String str) {
        this.threadChecker.checkIsOnValidThread();
        this.tempCallSid = str;
    }

    synchronized EventPublisher getPublisher() {
        this.threadChecker.checkIsOnValidThread();
        return this.publisher;
    }

    void networkChange(Voice.NetworkChangeEvent networkChangeEvent) {
        this.threadChecker.checkIsOnValidThread();
        if (!this.released) {
            long j = this.nativeCallInviteProxy;
            if (j != 0) {
                nativeNetworkChange(j, networkChangeEvent);
                return;
            }
        }
        logger.d("Ignoring networkChangeEvent: " + networkChangeEvent.name() + " because CallInviteProxy is either released or is not set.");
    }

    synchronized void release(String str) {
        try {
            logger.d("CallInviteProxy::release");
            this.threadChecker.checkIsOnValidThread();
            if (!this.released) {
                unregisterConnectivityBroadcastReceiver();
                Voice.callInviteProxyMap.remove(str);
                long j = this.nativeCallInviteProxy;
                if (j != 0) {
                    nativeRelease(j);
                    this.nativeCallInviteProxy = 0L;
                }
                this.mediaFactory.release(this);
                this.released = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    String sendMessage(CallMessage callMessage) {
        if (!this.released) {
            long j = this.nativeCallInviteProxy;
            if (j != 0) {
                return nativeSendMessage(j, callMessage);
            }
        }
        logger.d("Ignoring sendMessage:" + callMessage.getContent() + " because CallInviteProxy is either released or is not set.");
        return "";
    }

    CallInviteProxy(Context context, Handler handler, MessageListener messageListener, Call.EventListener eventListener, CallInvite callInvite) {
        String str = null;
        Preconditions.checkApplicationContext(context, "must create Call with application context");
        this.context = context;
        this.handler = handler;
        this.threadChecker = new ThreadUtils.ThreadChecker(handler.getLooper().getThread());
        this.messageListener = messageListener;
        this.eventListener = eventListener;
        this.mediaFactory = MediaFactory.instance(this, context);
        this.callInvite = callInvite;
        Pair<String, String> pair = Voice.callSidBridgeTokenPair;
        if (pair != null && ((String) pair.first).equals(callInvite.getCallSid())) {
            str = (String) Voice.callSidBridgeTokenPair.second;
        }
        if (str != null) {
            EventPublisher eventPublisher = new EventPublisher(context, Constants.getClientSdkProductName(), str);
            this.publisher = eventPublisher;
            eventPublisher.addListener(new EventPublisher.EventPublisherListener() { // from class: com.twilio.voice.CallInviteProxy$$ExternalSyntheticLambda1
                @Override // com.twilio.voice.EventPublisher.EventPublisherListener
                public final void onError(VoiceException voiceException) {
                    CallInviteProxy.logger.e("Error publishing data : " + voiceException.getMessage() + ":" + voiceException.getErrorCode());
                }
            });
        }
    }

    private void registerConnectivityBroadcastReceiver() {
        ConnectivityReceiver connectivityReceiver = new ConnectivityReceiver();
        this.connectivityReceiver = connectivityReceiver;
        this.context.registerReceiver(connectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    private void unregisterConnectivityBroadcastReceiver() {
        ConnectivityReceiver connectivityReceiver = this.connectivityReceiver;
        if (connectivityReceiver != null) {
            this.context.unregisterReceiver(connectivityReceiver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void publishEvent(Map<String, Pair<String, Class>> map) {
        if (((String) map.get(EventKeys.EVENT_GROUP).first).equals(EventGroupType.SETTINGS_GROUP)) {
            if (((String) map.get("name").first).equals("codec")) {
                this.codecParams = (String) map.get(EventKeys.CODEC_PARAMS).first;
                this.selectedCodec = (String) map.get(EventKeys.SELECTED_CODEC).first;
            } else if (((String) map.get("name").first).equals(EventKeys.EDGE_HOST_REGION)) {
                this.gateway = (String) map.get(EventKeys.EDGE_HOST_NAME).first;
                this.region = (String) map.get(EventKeys.EDGE_HOST_REGION).first;
            }
            InsightsUtils.processEvent(map, createEventPayloadBuilderForSettingsEvent(), this.publisher, Constants.Direction.INCOMING);
            return;
        }
        InsightsUtils.processEvent(map, createEventPayloadBuilder(), this.publisher, Constants.Direction.INCOMING);
    }

    private EventPayload.Builder createEventPayloadBuilder() {
        return new EventPayload.Builder().callSid(this.callInvite.getCallSid()).tempCallSid(this.tempCallSid).messageSid(this.callInvite.getMessageSid()).direction(Constants.Direction.INCOMING).selectedRegion(this.selectedRegion).gateway(this.gateway).region(this.region).productName(Constants.getClientSdkProductName()).clientName(Utils.parseClientIdentity(this.callInvite.getTo())).payLoadType("application/json");
    }

    EventPayload.Builder createEventPayloadBuilderForSettingsEvent() {
        return createEventPayloadBuilder().codecParams(this.codecParams).selectedCodec(this.selectedCodec);
    }
}
