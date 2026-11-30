package ko0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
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
