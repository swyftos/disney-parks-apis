package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class w0 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[l.values().length];
        b = iArr;
        try {
            iArr[l.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[l.DROP_FRAME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[q6.values().length];
        a = iArr2;
        try {
            iArr2[q6.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[q6.AUDIO.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[q6.UNDEFINED.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
