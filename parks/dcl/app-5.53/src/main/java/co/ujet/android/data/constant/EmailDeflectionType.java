package co.ujet.android.data.constant;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public enum EmailDeflectionType {
    /* JADX INFO: Fake field, exist only in values array */
    OVER_CAPACITY("over_capacity"),
    /* JADX INFO: Fake field, exist only in values array */
    AFTER_HOURS("after_hours");

    public final String a;

    EmailDeflectionType(String str) {
        this.a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return name().toLowerCase();
    }
}
