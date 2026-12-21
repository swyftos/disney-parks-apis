package co.ujet.android.data.constant;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public enum CallPushType {
    /* JADX INFO: Fake field, exist only in values array */
    ConnectCall("connect_call"),
    CallConnected("call_connected"),
    /* JADX INFO: Fake field, exist only in values array */
    CallAssigned("call_assigned"),
    /* JADX INFO: Fake field, exist only in values array */
    CallProviderSwitching("call_switching"),
    /* JADX INFO: Fake field, exist only in values array */
    CallFinished("call_finished"),
    /* JADX INFO: Fake field, exist only in values array */
    CallFailed("call_failed"),
    /* JADX INFO: Fake field, exist only in values array */
    ParticipantLeft("participant_left"),
    /* JADX INFO: Fake field, exist only in values array */
    Transferred("transferred"),
    /* JADX INFO: Fake field, exist only in values array */
    Barged("barge");

    public final String a;

    CallPushType(String str) {
        this.a = str;
    }

    public static CallPushType a(String str) {
        for (CallPushType callPushType : values()) {
            if (callPushType.a.equals(str)) {
                return callPushType;
            }
        }
        return null;
    }
}
