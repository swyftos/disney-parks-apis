package co.ujet.android.data.constant;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
