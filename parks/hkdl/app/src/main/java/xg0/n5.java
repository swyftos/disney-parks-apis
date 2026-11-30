package xg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract /* synthetic */ class n5 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[gg0.a.values().length];
        a = iArr;
        try {
            iArr[gg0.a.ORIENTATION_LANDSCAPE_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[gg0.a.ORIENTATION_LANDSCAPE_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[gg0.a.ORIENTATION_PORTRAIT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[gg0.a.ORIENTATION_PORTRAIT_UPSIDE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
