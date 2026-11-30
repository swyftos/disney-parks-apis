package co.ujet.android.data.constant;

/* JADX INFO: loaded from: classes2.dex */
public enum CallType {
    Incoming("IncomingCall"),
    Scheduled("ScheduledCall"),
    DirectCall("DirectCall"),
    IvrCall("IvrCall"),
    InAppIvrCall("InAppIvrCall"),
    NumberedIncomingCall("NumberedIncomingCall"),
    NumberedScheduledCall("NumberedScheduledCall"),
    InternalCall("InternalCall");

    public final String a;

    CallType(String str) {
        this.a = str;
    }

    public static CallType a(String str) {
        for (CallType callType : values()) {
            if (callType.a.equals(str)) {
                return callType;
            }
        }
        return null;
    }

    public final boolean a() {
        return this == IvrCall || this == InAppIvrCall || this == DirectCall || this == NumberedIncomingCall || this == NumberedScheduledCall || this == InternalCall;
    }
}
