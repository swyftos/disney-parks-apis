package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class t5 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[u4.values().length];
        try {
            iArr[u4.EARLY_SETUP_AND_START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[u4.EARLY_SETUP_CODEC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[u4.NOT_EARLY_SETUP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
