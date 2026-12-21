package com.twilio.voice;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.util.Pair;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import tvo.webrtc.voiceengine.WebRtcAudioManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class Call extends InternalCall {
    private static final Field blacklistDeviceForOpenSLESUsageField;
    private static final Field blacklistDeviceForOpenSLESUsageIsOverriddenField;
    private static final Logger logger;
    private CallMessageListener callMessageListener;
    private CallMessageListenerProxy callMessageListenerProxy;
    private Set<CallQualityWarning> currentCallQualityWarning;
    private EventListener eventListener;
    private Listener listener;
    private MediaFactory mediaFactory;
    private long nativeCallDelegate;
    private Queue<Pair<Handler, StatsListener>> statsListenersQueue;
    private final ThreadUtils.ThreadChecker threadChecker;
    private List<LocalAudioTrack> localAudioTracks = Collections.EMPTY_LIST;
    private ConnectivityReceiver connectivityReceiver = null;
    private final Listener callListenerProxy = new AnonymousClass1();
    EventListener eventListenerProxy = new AnonymousClass2();
    private final StatsListener statsListenerProxy = new StatsListener() { // from class: com.twilio.voice.Call$$ExternalSyntheticLambda1
        @Override // com.twilio.voice.StatsListener
        public final void onStats(List list) {
            Call.m2396$r8$lambda$XzQgto1l5iWJoC8Vt8YdJB018(this.f$0, list);
        }
    };

    public interface CallMessageListener {
        void onMessageFailure(String str, String str2, VoiceException voiceException);

        void onMessageReceived(String str, CallMessage callMessage);

        void onMessageSent(String str, String str2);
    }

    interface EventListener {
        void onEvent(Map<String, Pair<String, Class>> map);

        void onMetric(Map<String, Pair<String, Class>> map);
    }

    public interface Listener {
        default void onCallQualityWarningsChanged(Call call, Set<CallQualityWarning> set, Set<CallQualityWarning> set2) {
        }

        void onConnectFailure(Call call, CallException callException);

        void onConnected(Call call);

        void onDisconnected(Call call, CallException callException);

        void onReconnected(Call call);

        void onReconnecting(Call call, CallException callException);

        void onRinging(Call call);
    }

    public enum State {
        CONNECTING,
        RINGING,
        CONNECTED,
        RECONNECTING,
        DISCONNECTED
    }

    private native long nativeAccept(AcceptOptions acceptOptions, Listener listener, StatsListener statsListener, EventListener eventListener, CallMessageListener callMessageListener, Handler handler, long j);

    private native long nativeConnect(ConnectOptions connectOptions, Listener listener, StatsListener statsListener, EventListener eventListener, CallMessageListener callMessageListener, long j, Handler handler);

    private native void nativeDisconnect(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native String nativeGetSid(long j);

    private native void nativeGetStats(long j);

    private native void nativeHold(long j, boolean z);

    private native void nativeMute(long j, boolean z);

    private native void nativeNetworkChange(long j, Voice.NetworkChangeEvent networkChangeEvent);

    private native long nativeReject(AcceptOptions acceptOptions, Listener listener, EventListener eventListener, CallMessageListener callMessageListener, Handler handler, long j);

    private native void nativeRelease(long j);

    private native void nativeReleaseCall(long j);

    private native String nativeSendCallMessage(long j, CallMessage callMessage);

    private native void nativeSendDigits(long j, String str);

    @Override // com.twilio.voice.InternalCall, com.twilio.voice.EventPublisher.EventPublisherListener
    public /* bridge */ /* synthetic */ void onError(VoiceException voiceException) {
        super.onError(voiceException);
    }

    static {
        try {
            Field declaredField = WebRtcAudioManager.class.getDeclaredField("blacklistDeviceForOpenSLESUsage");
            blacklistDeviceForOpenSLESUsageField = declaredField;
            Field declaredField2 = WebRtcAudioManager.class.getDeclaredField("blacklistDeviceForOpenSLESUsageIsOverridden");
            blacklistDeviceForOpenSLESUsageIsOverriddenField = declaredField2;
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            logger = Logger.getLogger(Call.class);
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public enum Score {
        NOT_REPORTED(0),
        ONE(1),
        TWO(2),
        THREE(3),
        FOUR(4),
        FIVE(5);

        private final int score;

        Score(int i) {
            this.score = i;
        }

        public int getValue() {
            return this.score;
        }
    }

    public enum Issue {
        NOT_REPORTED("not-reported"),
        DROPPED_CALL("dropped-call"),
        AUDIO_LATENCY("audio-latency"),
        ONE_WAY_AUDIO("one-way-audio"),
        CHOPPY_AUDIO("choppy-audio"),
        NOISY_CALL("noisy-call"),
        ECHO("echo");

        private final String issueName;

        Issue(String str) {
            this.issueName = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.issueName;
        }
    }

    public enum CallQualityWarning {
        WARN_HIGH_RTT("high-rtt"),
        WARN_HIGH_JITTER("high-jitter"),
        WARN_HIGH_PACKET_LOSS("high-packet-loss"),
        WARN_LOW_MOS("low-mos"),
        WARN_CONSTANT_AUDIO_IN_LEVEL("constant-audio-input-level"),
        WARN_CONSTANT_AUDIO_OUTPUT_LEVEL("constant-audio-output-level");

        private final String warningName;

        CallQualityWarning(String str) {
            this.warningName = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.warningName;
        }

        public static CallQualityWarning fromString(String str) {
            CallQualityWarning callQualityWarning = WARN_HIGH_RTT;
            if (str.equals(callQualityWarning.warningName)) {
                return callQualityWarning;
            }
            CallQualityWarning callQualityWarning2 = WARN_HIGH_JITTER;
            if (str.equals(callQualityWarning2.warningName)) {
                return callQualityWarning2;
            }
            CallQualityWarning callQualityWarning3 = WARN_HIGH_PACKET_LOSS;
            if (str.equals(callQualityWarning3.warningName)) {
                return callQualityWarning3;
            }
            CallQualityWarning callQualityWarning4 = WARN_LOW_MOS;
            if (str.equals(callQualityWarning4.warningName)) {
                return callQualityWarning4;
            }
            CallQualityWarning callQualityWarning5 = WARN_CONSTANT_AUDIO_IN_LEVEL;
            if (str.equals(callQualityWarning5.warningName)) {
                return callQualityWarning5;
            }
            CallQualityWarning callQualityWarning6 = WARN_CONSTANT_AUDIO_OUTPUT_LEVEL;
            if (str.equals(callQualityWarning6.warningName)) {
                return callQualityWarning6;
            }
            throw new RuntimeException("Unsupported warning name string -> " + str);
        }
    }

    /* JADX INFO: renamed from: com.twilio.voice.Call$1, reason: invalid class name */
    class AnonymousClass1 implements Listener {
        AnonymousClass1() {
        }

        @Override // com.twilio.voice.Call.Listener
        public void onRinging(final Call call) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.$r8$lambda$uRL0UHXuvFHC5agpEstV5MWuA2g(this.f$0, call);
                }
            });
        }

        public static /* synthetic */ void $r8$lambda$uRL0UHXuvFHC5agpEstV5MWuA2g(AnonymousClass1 anonymousClass1, Call call) {
            Call.this.threadChecker.checkIsOnValidThread();
            Call.logger.d("Call::callListenerProxy::onRinging(): {" + Call.this + "}");
            Call call2 = Call.this;
            call2.state = State.RINGING;
            call.sid = call2.nativeGetSid(call2.nativeCallDelegate);
            Call.this.listener.onRinging(call);
        }

        @Override // com.twilio.voice.Call.Listener
        public void onConnected(final Call call) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.$r8$lambda$oVwWnrmYzPpWfFRmGPYLJ3C7nP4(this.f$0, call);
                }
            });
        }

        public static /* synthetic */ void $r8$lambda$oVwWnrmYzPpWfFRmGPYLJ3C7nP4(AnonymousClass1 anonymousClass1, Call call) {
            Call.this.threadChecker.checkIsOnValidThread();
            Call.logger.d("Call::callListenerProxy::onConnected(): {" + Call.this + "}");
            Call call2 = Call.this;
            call2.state = State.CONNECTED;
            call.sid = call2.nativeGetSid(call2.nativeCallDelegate);
            Call.this.listener.onConnected(call);
        }

        @Override // com.twilio.voice.Call.Listener
        public void onReconnecting(final Call call, final CallException callException) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.$r8$lambda$Xg7F34xUChOB02sBdV4JdBXyPlA(this.f$0, call, callException);
                }
            });
        }

        public static /* synthetic */ void $r8$lambda$Xg7F34xUChOB02sBdV4JdBXyPlA(AnonymousClass1 anonymousClass1, Call call, CallException callException) {
            Call.this.threadChecker.checkIsOnValidThread();
            Call.logger.d("Call::callListenerProxy::onReconnecting(): {" + Call.this + "}");
            Call call2 = Call.this;
            call2.state = State.RECONNECTING;
            call2.listener.onReconnecting(call, callException);
        }

        @Override // com.twilio.voice.Call.Listener
        public void onReconnected(final Call call) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.m2407$r8$lambda$Ydgo2WBgWMXHC0UGzmJOGaRt10(this.f$0, call);
                }
            });
        }

        /* JADX INFO: renamed from: $r8$lambda$Ydgo2WBgWMXHC0UGzmJOGaRt1-0, reason: not valid java name */
        public static /* synthetic */ void m2407$r8$lambda$Ydgo2WBgWMXHC0UGzmJOGaRt10(AnonymousClass1 anonymousClass1, Call call) {
            Call.this.threadChecker.checkIsOnValidThread();
            Call.logger.d("Call::callListenerProxy::onConnectFailure(): {" + Call.this + "}");
            Call call2 = Call.this;
            call2.state = State.CONNECTED;
            call2.listener.onReconnected(call);
        }

        @Override // com.twilio.voice.Call.Listener
        public void onConnectFailure(final Call call, final CallException callException) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.$r8$lambda$jIxDk2K8PnmSHbYRLjHLNoNV5mI(this.f$0, call, callException);
                }
            });
        }

        public static /* synthetic */ void $r8$lambda$jIxDk2K8PnmSHbYRLjHLNoNV5mI(AnonymousClass1 anonymousClass1, Call call, CallException callException) {
            anonymousClass1.getClass();
            Call.logger.d("Call::callListenerProxy::onConnectFailure(): {" + Call.this + "}");
            Call.this.threadChecker.checkIsOnValidThread();
            Call.this.releaseCall();
            Call call2 = Call.this;
            call2.unregisterConnectivityBroadcastReceiver(call2.context);
            Voice.calls.remove(Call.this);
            Voice.rejects.remove(Call.this);
            Call call3 = Call.this;
            call3.state = State.DISCONNECTED;
            call3.release();
            Call.this.listener.onConnectFailure(call, callException);
        }

        @Override // com.twilio.voice.Call.Listener
        public void onDisconnected(final Call call, final CallException callException) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.$r8$lambda$Qu_SDXEaFvWtQJmhsK0c6wySFrE(this.f$0, call, callException);
                }
            });
        }

        public static /* synthetic */ void $r8$lambda$Qu_SDXEaFvWtQJmhsK0c6wySFrE(AnonymousClass1 anonymousClass1, Call call, CallException callException) {
            anonymousClass1.getClass();
            Call.logger.d("Call::callListenerProxy::onDisconnected(): {" + Call.this + "}");
            Call.this.threadChecker.checkIsOnValidThread();
            Call.this.releaseCall();
            Call call2 = Call.this;
            call2.unregisterConnectivityBroadcastReceiver(call2.context);
            Voice.calls.remove(Call.this);
            Voice.rejects.remove(Call.this);
            Call call3 = Call.this;
            call3.state = State.DISCONNECTED;
            call3.release();
            Call.this.listener.onDisconnected(call, callException);
        }

        @Override // com.twilio.voice.Call.Listener
        public void onCallQualityWarningsChanged(final Call call, final Set<CallQualityWarning> set, final Set<CallQualityWarning> set2) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$1$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass1.m2406$r8$lambda$3uyBZMb1sj2MranBXzO6CuIhHM(this.f$0, set, call, set2);
                }
            });
        }

        /* JADX INFO: renamed from: $r8$lambda$3uyBZM-b1sj2MranBXzO6CuIhHM, reason: not valid java name */
        public static /* synthetic */ void m2406$r8$lambda$3uyBZMb1sj2MranBXzO6CuIhHM(AnonymousClass1 anonymousClass1, Set set, Call call, Set set2) {
            Call.this.threadChecker.checkIsOnValidThread();
            Call.logger.d("Call::callListenerProxy::onCallQualityWarningsChanged(): {" + Call.this + "}");
            Call.this.currentCallQualityWarning = set;
            Call.this.listener.onCallQualityWarningsChanged(call, set, set2);
        }
    }

    /* JADX INFO: renamed from: com.twilio.voice.Call$2, reason: invalid class name */
    class AnonymousClass2 implements EventListener {
        AnonymousClass2() {
        }

        @Override // com.twilio.voice.Call.EventListener
        public void onEvent(final Map<String, Pair<String, Class>> map) {
            Call.this.handler.post(new Runnable() { // from class: com.twilio.voice.Call$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Call.AnonymousClass2.m2408$r8$lambda$EvTLncrqNyQjQU1fuHAvdJH6Yg(this.f$0, map);
                }
            });
        }

        /* JADX INFO: renamed from: $r8$lambda$EvTLncrqNyQjQU1fuHAvdJ-H6Yg, reason: not valid java name */
        public static /* synthetic */ void m2408$r8$lambda$EvTLncrqNyQjQU1fuHAvdJH6Yg(AnonymousClass2 anonymousClass2, Map map) {
            if (Call.this.eventListener != null) {
                Call.this.eventListener.onEvent(map);
            }
            if (((String) ((Pair) map.get(EventKeys.EVENT_GROUP)).first).equals(EventGroupType.AUDIO_LEVEL_WARNING_RAISED) || ((String) ((Pair) map.get(EventKeys.EVENT_GROUP)).first).equals(EventGroupType.NETWORK_QUALITY_WARNING_RAISED)) {
                InsightsUtils.processWarningEvent(map, Call.this.createEventPayloadBuilder(), Call.this.publisher);
                return;
            }
            if (((String) ((Pair) map.get(EventKeys.EVENT_GROUP)).first).equals(EventGroupType.CONNECTION_EVENT_GROUP) && ((String) ((Pair) map.get("name")).first).equals("ringing")) {
                Call.this.sid = (String) ((Pair) map.get(EventKeys.CALL_SID_KEY)).first;
            }
            if (((String) ((Pair) map.get(EventKeys.EVENT_GROUP)).first).equals(EventGroupType.SETTINGS_GROUP)) {
                if (((String) ((Pair) map.get("name")).first).equals("codec")) {
                    Call.this.codecParams = (String) ((Pair) map.get(EventKeys.CODEC_PARAMS)).first;
                    Call.this.selectedCodec = (String) ((Pair) map.get(EventKeys.SELECTED_CODEC)).first;
                } else if (((String) ((Pair) map.get("name")).first).equals(EventKeys.EDGE_HOST_REGION)) {
                    Call.this.gateway = (String) ((Pair) map.get(EventKeys.EDGE_HOST_NAME)).first;
                    Call.this.region = (String) ((Pair) map.get(EventKeys.EDGE_HOST_REGION)).first;
                }
                EventPayload.Builder builderCreateEventPayloadBuilderForSettingsEvent = Call.this.createEventPayloadBuilderForSettingsEvent();
                Call call = Call.this;
                InsightsUtils.processEvent(map, builderCreateEventPayloadBuilderForSettingsEvent, call.publisher, call.direction);
                return;
            }
            EventPayload.Builder builderCreateEventPayloadBuilder = Call.this.createEventPayloadBuilder();
            Call call2 = Call.this;
            InsightsUtils.processEvent(map, builderCreateEventPayloadBuilder, call2.publisher, call2.direction);
        }

        @Override // com.twilio.voice.Call.EventListener
        public void onMetric(Map<String, Pair<String, Class>> map) {
            if (Call.this.eventListener != null) {
                Call.this.eventListener.onMetric(map);
            }
            if (((String) map.get(EventKeys.EVENT_GROUP).first).equals(EventGroupType.CALL_QUALITY_STATS_GROUP)) {
                Call.this.onSample(InsightsUtils.createRtcSample(map));
            }
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$XzQgt-o1l-5iWJoC8Vt8YdJB018, reason: not valid java name */
    public static /* synthetic */ void m2396$r8$lambda$XzQgto1l5iWJoC8Vt8YdJB018(Call call, final List list) {
        final Pair<Handler, StatsListener> pairPoll = call.statsListenersQueue.poll();
        if (pairPoll != null) {
            ((Handler) pairPoll.first).post(new Runnable() { // from class: com.twilio.voice.Call$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ((StatsListener) pairPoll.second).onStats(list);
                }
            });
        }
    }

    Call(Context context, CallInvite callInvite, Listener listener) {
        Preconditions.checkApplicationContext(context, "must create Call with application context");
        this.context = context;
        this.listener = listener;
        this.from = callInvite.getFrom();
        this.to = callInvite.getTo();
        this.sid = callInvite.getCallSid();
        this.bridgeToken = callInvite.getBridgeToken();
        this.disconnectCalled = false;
        this.direction = Constants.Direction.INCOMING;
        Handler handlerCreateHandler = Utils.createHandler();
        this.handler = handlerCreateHandler;
        this.threadChecker = new ThreadUtils.ThreadChecker(handlerCreateHandler.getLooper().getThread());
        this.state = State.CONNECTING;
        EventPublisher eventPublisher = new EventPublisher(context, Constants.getClientSdkProductName(), this.bridgeToken);
        this.publisher = eventPublisher;
        eventPublisher.addListener(this);
        this.statsListenersQueue = new ConcurrentLinkedQueue();
        configureOpenSLES();
    }

    Call(Context context, String str, Listener listener) {
        Preconditions.checkApplicationContext(context, "must create Call with application context");
        this.context = context;
        this.listener = listener;
        this.state = State.CONNECTING;
        this.direction = Constants.Direction.OUTGOING;
        Handler handlerCreateHandler = Utils.createHandler();
        this.handler = handlerCreateHandler;
        this.threadChecker = new ThreadUtils.ThreadChecker(handlerCreateHandler.getLooper().getThread());
        EventPublisher eventPublisher = new EventPublisher(context, Constants.getClientSdkProductName(), str);
        this.publisher = eventPublisher;
        eventPublisher.addListener(this);
        this.statsListenersQueue = new ConcurrentLinkedQueue();
        configureOpenSLES();
    }

    public String getFrom() {
        return this.from;
    }

    public String getTo() {
        return this.to;
    }

    @Override // com.twilio.voice.InternalCall
    public String getSid() {
        return this.sid;
    }

    @Override // com.twilio.voice.InternalCall
    public State getState() {
        return this.state;
    }

    public synchronized void getStats(StatsListener statsListener) {
        this.threadChecker.checkIsOnValidThread();
        Preconditions.checkNotNull(statsListener, "statsListener must not be null");
        if (this.state == State.DISCONNECTED) {
            return;
        }
        this.statsListenersQueue.offer(new Pair<>(Utils.createHandler(), statsListener));
        nativeGetStats(this.nativeCallDelegate);
    }

    public Set<CallQualityWarning> getCallQualityWarnings() {
        return this.currentCallQualityWarning;
    }

    public void postFeedback(Score score, Issue issue) {
        Preconditions.checkNotNull(score, "score must not be null");
        Preconditions.checkNotNull(issue, "issue must not be null");
        publishFeedbackEvent(score, issue);
    }

    void connect(ConnectOptions connectOptions) {
        logger.d("Call::connect(): {" + this + "}");
        this.threadChecker.checkIsOnValidThread();
        registerConnectivityBroadcastReceiver(this.context);
        Voice.calls.add(this);
        publishLoggerEventToInsights();
        CallOptions.checkAudioTracksReleased(connectOptions.getAudioTracks());
        this.localAudioTracks = connectOptions.getAudioTracks();
        CallMessageListener callMessageListener = connectOptions.getCallMessageListener();
        this.callMessageListener = callMessageListener;
        this.callMessageListenerProxy = new CallMessageListenerProxy(this.publisher, callMessageListener);
        synchronized (this.callListenerProxy) {
            try {
                Voice.loadLibrary(this.context);
                this.mediaFactory = MediaFactory.instance(this, this.context);
                if (connectOptions.getEventListener() != null) {
                    this.eventListener = connectOptions.getEventListener();
                }
                this.nativeCallDelegate = nativeConnect(connectOptions, this.callListenerProxy, this.statsListenerProxy, this.eventListenerProxy, this.callMessageListenerProxy, this.mediaFactory.getNativeMediaFactoryHandle(), this.handler);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void accept(AcceptOptions acceptOptions, long j) {
        logger.d("Call::accept(): {" + this + "}");
        this.threadChecker.checkIsOnValidThread();
        registerConnectivityBroadcastReceiver(this.context);
        Voice.calls.add(this);
        publishLoggerEventToInsights();
        CallOptions.checkAudioTracksReleased(acceptOptions.getAudioTracks());
        this.localAudioTracks = acceptOptions.getAudioTracks();
        CallMessageListener callMessageListener = acceptOptions.getCallMessageListener();
        this.callMessageListener = callMessageListener;
        this.callMessageListenerProxy = new CallMessageListenerProxy(this.publisher, callMessageListener);
        synchronized (this.callListenerProxy) {
            Voice.loadLibrary(this.context);
            this.mediaFactory = MediaFactory.instance(this, this.context);
            this.nativeCallDelegate = nativeAccept(acceptOptions, this.callListenerProxy, this.statsListenerProxy, this.eventListenerProxy, this.callMessageListenerProxy, this.handler, j);
        }
    }

    void reject(AcceptOptions acceptOptions, CallInviteProxy callInviteProxy) {
        logger.d("Call::reject(): {" + this + "}");
        this.threadChecker.checkIsOnValidThread();
        registerConnectivityBroadcastReceiver(this.context);
        Voice.rejects.add(this);
        Iterator<LocalAudioTrack> it = acceptOptions.getAudioTracks().iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        CallMessageListener callMessageListener = acceptOptions.getCallMessageListener();
        this.callMessageListener = callMessageListener;
        this.callMessageListenerProxy = new CallMessageListenerProxy(this.publisher, callMessageListener);
        synchronized (this.callListenerProxy) {
            Voice.loadLibrary(this.context);
            this.nativeCallDelegate = nativeReject(acceptOptions, this.callListenerProxy, this.eventListenerProxy, this.callMessageListenerProxy, this.handler, callInviteProxy.nativeCallInviteProxy);
        }
    }

    @Override // com.twilio.voice.InternalCall
    public synchronized void mute(boolean z) {
        this.threadChecker.checkIsOnValidThread();
        if (isValidState()) {
            this.isMuted = z;
            nativeMute(this.nativeCallDelegate, z);
        }
    }

    @Override // com.twilio.voice.InternalCall
    public synchronized void sendDigits(String str) {
        this.threadChecker.checkIsOnValidThread();
        Preconditions.checkNotNull(str, "digits must not be null");
        if (!str.matches("^[0-9\\*\\#w]+$")) {
            throw new IllegalArgumentException("digits string must not be null and should only contains 0-9, *, #, or w characters");
        }
        if (isValidState()) {
            nativeSendDigits(this.nativeCallDelegate, str);
        }
    }

    public synchronized void hold(boolean z) {
        this.threadChecker.checkIsOnValidThread();
        if (isValidState()) {
            this.isOnHold = z;
            nativeHold(this.nativeCallDelegate, z);
        }
    }

    @Override // com.twilio.voice.InternalCall
    public boolean isMuted() {
        return this.isMuted;
    }

    public boolean isOnHold() {
        return this.isOnHold;
    }

    @Override // com.twilio.voice.InternalCall
    public synchronized void disconnect() {
        logger.d("Call::disconnect(): {" + this + "}");
        this.threadChecker.checkIsOnValidThread();
        if (!this.disconnectCalled && isValidState()) {
            long j = this.nativeCallDelegate;
            if (j != 0) {
                this.disconnectCalled = true;
                nativeDisconnect(j);
            }
        }
    }

    public String sendMessage(CallMessage callMessage) {
        logger.d("Call::sendMessage(): {" + this + "}");
        return nativeSendCallMessage(this.nativeCallDelegate, callMessage);
    }

    void networkChange(Voice.NetworkChangeEvent networkChangeEvent) {
        this.threadChecker.checkIsOnValidThread();
        if (isValidState() && isPermittedNetworkChangeEvent(networkChangeEvent)) {
            nativeNetworkChange(this.nativeCallDelegate, networkChangeEvent);
            return;
        }
        logger.d("Ignoring networkChangeEvent: " + networkChangeEvent.name() + " in Call.State: " + this.state);
    }

    void publishLoggerEventToInsights() {
        InsightsUtils.publishLoggerEvent(this.publisher, createEventPayloadBuilder().build());
    }

    public synchronized void release() {
        try {
            logger.d("Call::release(): {" + this + "}");
            this.threadChecker.checkIsOnValidThread();
            Iterator<LocalAudioTrack> it = this.localAudioTracks.iterator();
            while (it.hasNext()) {
                it.next().release();
            }
            long j = this.nativeCallDelegate;
            if (j != 0) {
                nativeRelease(j);
                this.nativeCallDelegate = 0L;
            }
            MediaFactory mediaFactory = this.mediaFactory;
            if (mediaFactory != null) {
                mediaFactory.release(this);
                this.mediaFactory = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    static void configureOpenSLES() {
        if (openSLESEnabled()) {
            return;
        }
        WebRtcAudioManager.setBlacklistDeviceForOpenSLESUsage(true);
    }

    static boolean openSLESEnabled() {
        try {
            return !((Boolean) blacklistDeviceForOpenSLESUsageField.get(null)).booleanValue() && ((Boolean) blacklistDeviceForOpenSLESUsageIsOverriddenField.get(null)).booleanValue();
        } catch (Exception unused) {
            throw new RuntimeException("Failed to determine if OpenSLES is enabled.");
        }
    }

    private void registerConnectivityBroadcastReceiver(Context context) {
        ConnectivityReceiver connectivityReceiver = new ConnectivityReceiver();
        this.connectivityReceiver = connectivityReceiver;
        context.registerReceiver(connectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    private boolean isPermittedNetworkChangeEvent(Voice.NetworkChangeEvent networkChangeEvent) {
        if (networkChangeEvent != Voice.NetworkChangeEvent.CONNECTION_CHANGED) {
            return true;
        }
        State state = this.state;
        return (state == State.CONNECTING || state == State.RINGING) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterConnectivityBroadcastReceiver(Context context) {
        context.unregisterReceiver(this.connectivityReceiver);
        this.connectivityReceiver = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void releaseCall() {
        long j = this.nativeCallDelegate;
        if (j != 0) {
            nativeReleaseCall(j);
        }
    }
}
