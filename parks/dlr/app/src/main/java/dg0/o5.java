package dg0;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class o5 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[mf0.a.values().length];
        a = iArr;
        try {
            iArr[mf0.a.ORIENTATION_LANDSCAPE_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[mf0.a.ORIENTATION_LANDSCAPE_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[mf0.a.ORIENTATION_PORTRAIT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[mf0.a.ORIENTATION_PORTRAIT_UPSIDE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
