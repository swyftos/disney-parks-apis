package co.ujet.android.data.constant;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public enum CallStatus {
    Scheduled("scheduled", 0),
    Queued("queued", 1),
    Assigned("assigned", 2),
    VaAssigned("va_assigned", 3),
    Connecting("connecting", 4),
    Switching("switching", 5),
    Connected("connected", 6),
    VaConnected("va_connected", 7),
    Finished("finished", 8),
    Failed("failed", 9),
    /* JADX INFO: Fake field, exist only in values array */
    Recovered("recovered", 10),
    /* JADX INFO: Fake field, exist only in values array */
    Deflected("deflected", 11),
    /* JADX INFO: Fake field, exist only in values array */
    Selecting("selecting", 12),
    Voicemail("voicemail", 80),
    VoicemailReceived("voicemail_received", 81),
    VoicemailRead("voicemail_read", 82);

    public final String a;
    public final int b;

    CallStatus(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static CallStatus a(String str) {
        for (CallStatus callStatus : values()) {
            if (callStatus.a.equals(str)) {
                return callStatus;
            }
        }
        return null;
    }

    public final boolean b() {
        return this == Finished || this == Failed || this == VoicemailReceived || this == VoicemailRead;
    }

    public final boolean a() {
        return this == Connecting || this == VaAssigned || this == Switching;
    }
}
