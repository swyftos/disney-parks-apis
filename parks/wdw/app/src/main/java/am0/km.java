package am0;

/* JADX INFO: loaded from: classes31.dex */
public abstract /* synthetic */ class km {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[dd.values().length];
        try {
            iArr[dd.ENCODER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[dd.DECODER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
