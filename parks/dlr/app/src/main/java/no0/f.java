package no0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public enum f {
    UNSET(0),
    TRUE(1),
    FALSE(2);

    private final int mValue;

    f(int i) {
        this.mValue = i;
    }

    public static f fromBoolean(Boolean bool) {
        if (bool == null) {
            return UNSET;
        }
        return bool.booleanValue() ? TRUE : FALSE;
    }

    public int getValue() {
        return this.mValue;
    }
}
