package co.ujet.android.data.constant;

/* JADX INFO: loaded from: classes2.dex */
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
