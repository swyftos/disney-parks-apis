package com.twilio.voice;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class CallInvite implements Parcelable {
    private final String bridgeToken;
    final Map<String, String> callInviteMessage;
    private final Call.Listener callListenerProxy;
    private final String callSid;
    private CallerInfo callerInfo;
    final Map<String, String> customParameters;
    Call.EventListener eventListenerProxy;
    private final String from;
    private final String messageSid;
    private final String stirStatus;
    private final String to;
    private static final Logger logger = Logger.getLogger(InternalCall.class);
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: com.twilio.voice.CallInvite.3
        @Override // android.os.Parcelable.Creator
        public CallInvite createFromParcel(Parcel parcel) {
            return new CallInvite(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public CallInvite[] newArray(int i) {
            return new CallInvite[i];
        }
    };

    private static native boolean nativeIsValid(String[] strArr, String[] strArr2);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    static CallInvite create(Map<String, String> map) {
        return new CallInvite(map);
    }

    private CallInvite(Map<String, String> map) {
        this.callListenerProxy = new Call.Listener() { // from class: com.twilio.voice.CallInvite.1
            @Override // com.twilio.voice.Call.Listener
            public void onCallQualityWarningsChanged(Call call, Set<Call.CallQualityWarning> set, Set<Call.CallQualityWarning> set2) {
            }

            @Override // com.twilio.voice.Call.Listener
            public void onConnected(Call call) {
            }

            @Override // com.twilio.voice.Call.Listener
            public void onReconnected(Call call) {
            }

            @Override // com.twilio.voice.Call.Listener
            public void onReconnecting(Call call, CallException callException) {
            }

            @Override // com.twilio.voice.Call.Listener
            public void onRinging(Call call) {
            }

            @Override // com.twilio.voice.Call.Listener
            public void onConnectFailure(Call call, CallException callException) {
                call.release();
            }

            @Override // com.twilio.voice.Call.Listener
            public void onDisconnected(Call call, CallException callException) {
                call.release();
            }
        };
        this.eventListenerProxy = new Call.EventListener() { // from class: com.twilio.voice.CallInvite.2
            @Override // com.twilio.voice.Call.EventListener
            public void onEvent(Map<String, Pair<String, Class>> map2) {
            }

            @Override // com.twilio.voice.Call.EventListener
            public void onMetric(Map<String, Pair<String, Class>> map2) {
            }
        };
        this.from = map.get(VoiceConstants.FROM);
        this.to = map.get(VoiceConstants.TO);
        this.callSid = map.get(VoiceConstants.CALL_SID);
        this.bridgeToken = map.get(VoiceConstants.BRIDGE_TOKEN);
        this.messageSid = map.get(VoiceConstants.MESSAGE_SID);
        String str = map.get(VoiceConstants.STIR_STATUS);
        this.stirStatus = str;
        this.callerInfo = new CallerInfo(str);
        HashMap map2 = new HashMap();
        this.customParameters = map2;
        String str2 = map.get(VoiceConstants.CUSTOM_PARAMS);
        if (str2 != null) {
            Utils.parseCustomParams(str2, map2);
        }
        this.callInviteMessage = map;
    }

    private CallInvite(Parcel parcel) {
        this.callListenerProxy = new Call.Listener() { // from class: com.twilio.voice.CallInvite.1
            @Override // com.twilio.voice.Call.Listener
            public void onCallQualityWarningsChanged(Call call, Set<Call.CallQualityWarning> set, Set<Call.CallQualityWarning> set2) {
            }

            @Override // com.twilio.voice.Call.Listener
            public void onConnected(Call call) {
            }

            @Override // com.twilio.voice.Call.Listener
            public void onReconnected(Call call) {
            }

            @Override // com.twilio.voice.Call.Listener
            public void onReconnecting(Call call, CallException callException) {
            }

            @Override // com.twilio.voice.Call.Listener
            public void onRinging(Call call) {
            }

            @Override // com.twilio.voice.Call.Listener
            public void onConnectFailure(Call call, CallException callException) {
                call.release();
            }

            @Override // com.twilio.voice.Call.Listener
            public void onDisconnected(Call call, CallException callException) {
                call.release();
            }
        };
        this.eventListenerProxy = new Call.EventListener() { // from class: com.twilio.voice.CallInvite.2
            @Override // com.twilio.voice.Call.EventListener
            public void onEvent(Map<String, Pair<String, Class>> map2) {
            }

            @Override // com.twilio.voice.Call.EventListener
            public void onMetric(Map<String, Pair<String, Class>> map2) {
            }
        };
        String[] strArr = new String[6];
        parcel.readStringArray(strArr);
        this.from = strArr[0];
        this.to = strArr[1];
        this.callSid = strArr[2];
        this.bridgeToken = strArr[3];
        this.messageSid = strArr[4];
        String str = strArr[5];
        this.stirStatus = str;
        this.callerInfo = new CallerInfo(str);
        int i = parcel.readInt();
        this.callInviteMessage = new HashMap(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.callInviteMessage.put(parcel.readString(), parcel.readString());
        }
        int i3 = parcel.readInt();
        this.customParameters = new HashMap(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            this.customParameters.put(parcel.readString(), parcel.readString());
        }
    }

    public String getFrom() {
        return this.from;
    }

    public String getTo() {
        return this.to;
    }

    public String getCallSid() {
        return this.callSid;
    }

    String getMessageSid() {
        return this.messageSid;
    }

    public CallerInfo getCallerInfo() {
        return this.callerInfo;
    }

    public Map<String, String> getCustomParameters() {
        return this.customParameters;
    }

    String getBridgeToken() {
        return this.bridgeToken;
    }

    public synchronized Call accept(Context context, AcceptOptions acceptOptions, Call.Listener listener) {
        return accept(context, acceptOptions, listener, this.eventListenerProxy);
    }

    public synchronized Call accept(Context context, Call.Listener listener) {
        return accept(context, new AcceptOptions.Builder().build(), listener);
    }

    public synchronized void reject(Context context) {
        reject(context, this.callListenerProxy, this.eventListenerProxy);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringArray(new String[]{this.from, this.to, this.callSid, this.bridgeToken, this.messageSid, this.stirStatus});
        parcel.writeInt(this.callInviteMessage.size());
        for (Map.Entry<String, String> entry : this.callInviteMessage.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
        Map<String, String> map = this.customParameters;
        if (map != null) {
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> entry2 : this.customParameters.entrySet()) {
                parcel.writeString(entry2.getKey());
                parcel.writeString(entry2.getValue());
            }
        }
    }

    public String sendMessage(CallMessage callMessage) {
        CallInviteProxy callInviteProxy = Voice.callInviteProxyMap.get(this.callSid);
        if (callInviteProxy != null) {
            return callInviteProxy.sendMessage(callMessage);
        }
        logger.d("Attempted to accept CallInvite that was previously accepted,rejected, or cancelled.");
        return "";
    }

    synchronized Call accept(Context context, AcceptOptions acceptOptions, final Call.Listener listener, Call.EventListener eventListener) {
        final Call call;
        try {
            Preconditions.checkNotNull(context, "context must not be null");
            Preconditions.checkNotNull(acceptOptions, "acceptOptions must not be null");
            Preconditions.checkNotNull(listener, "listener must not be null");
            if (!Utils.isAudioPermissionGranted(context)) {
                throw new SecurityException("Requires the RECORD_AUDIO permission");
            }
            call = new Call(context.getApplicationContext(), this, listener);
            CallInviteProxy callInviteProxy = Voice.callInviteProxyMap.get(this.callSid);
            if (callInviteProxy != null) {
                callInviteProxy.setTempCallSid(call.tempCallSid);
                AcceptOptions.Builder builder = new AcceptOptions.Builder(this, false);
                if (acceptOptions.getIceOptions() != null) {
                    builder.iceOptions(acceptOptions.getIceOptions());
                }
                if (acceptOptions.getPreferredAudioCodecs() != null) {
                    builder.preferAudioCodecs(acceptOptions.getPreferredAudioCodecs());
                }
                builder.enableDscp(acceptOptions.enableDscp);
                builder.enableIceGatheringOnAnyAddressPorts(acceptOptions.enableIceGatheringOnAnyAddressPorts);
                builder.audioTracks(Collections.singletonList(LocalAudioTrack.create(context, true, acceptOptions.getAudioOptions())));
                builder.callMessageListener(acceptOptions.getCallMessageListener());
                builder.audioOptions(acceptOptions.getAudioOptions());
                AcceptOptions acceptOptionsBuild = builder.build();
                callInviteProxy.setCall(call);
                callInviteProxy.setEventListener(eventListener);
                call.accept(acceptOptionsBuild, callInviteProxy.nativeCallInviteProxy);
                callInviteProxy.release(this.callSid);
            } else {
                Utils.createHandler().post(new Runnable() { // from class: com.twilio.voice.CallInvite$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CallInvite.m2410$r8$lambda$zR0S5jC0wxXl2aFqLPVkI6Fb3M(call, listener);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
        return call;
    }

    /* JADX INFO: renamed from: $r8$lambda$zR0S5jC0wx-Xl2aFqLPVkI6Fb3M, reason: not valid java name */
    public static /* synthetic */ void m2410$r8$lambda$zR0S5jC0wxXl2aFqLPVkI6Fb3M(Call call, Call.Listener listener) {
        logger.d("Attempted to accept CallInvite that was previously accepted,rejected, or cancelled.");
        call.state = Call.State.DISCONNECTED;
        listener.onConnectFailure(call, CallException.CallCancelledException);
    }

    void reject(Context context, final Call.Listener listener, Call.EventListener eventListener) {
        Preconditions.checkNotNull(context, "context must not be null");
        Preconditions.checkNotNull(context, "listener must not be null");
        Preconditions.checkNotNull(context, "eventListener must not be null");
        final Call call = new Call(context.getApplicationContext(), this, listener);
        CallInviteProxy callInviteProxy = Voice.callInviteProxyMap.get(this.callSid);
        if (callInviteProxy != null) {
            AcceptOptions acceptOptionsBuild = new AcceptOptions.Builder(this, true).build();
            callInviteProxy.setEventListener(eventListener);
            call.reject(acceptOptionsBuild, callInviteProxy);
            callInviteProxy.release(this.callSid);
            return;
        }
        Utils.createHandler().post(new Runnable() { // from class: com.twilio.voice.CallInvite$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CallInvite.m2409$r8$lambda$9A_qny2gCx9rihvulx1A7V7r8w(call, listener);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$9A-_qny2gCx9rihvulx1A7V7r8w, reason: not valid java name */
    public static /* synthetic */ void m2409$r8$lambda$9A_qny2gCx9rihvulx1A7V7r8w(Call call, Call.Listener listener) {
        logger.d("Attempted to reject CallInvite that was previously accepted,rejected, or cancelled.");
        call.state = Call.State.DISCONNECTED;
        listener.onConnectFailure(call, CallException.CallCancelledException);
    }

    public static boolean isValid(Context context, Bundle bundle) {
        Preconditions.checkNotNull(context, "context must not be null");
        Preconditions.checkNotNull(bundle, "data must not be null");
        return isValid(context, Utils.bundleToMap(bundle));
    }

    public static boolean isValid(Context context, Map<String, String> map) {
        Preconditions.checkNotNull(context, "context must not be null");
        Preconditions.checkNotNull(map, "data must not be null");
        Pair<String[], String[]> pairMapToArrays = Utils.mapToArrays(map);
        Voice.loadLibrary(context);
        return nativeIsValid((String[]) pairMapToArrays.first, (String[]) pairMapToArrays.second);
    }

    public boolean equals(Object obj) {
        if (obj instanceof CallInvite) {
            CallInvite callInvite = (CallInvite) obj;
            if (getFrom().equals(callInvite.getFrom()) && getTo().equals(callInvite.getTo()) && getCallSid().equals(callInvite.getCallSid())) {
                return true;
            }
        }
        return false;
    }
}
