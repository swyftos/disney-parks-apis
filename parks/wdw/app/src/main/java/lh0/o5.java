package lh0;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class o5 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ug0.a.values().length];
        a = iArr;
        try {
            iArr[ug0.a.ORIENTATION_LANDSCAPE_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[ug0.a.ORIENTATION_LANDSCAPE_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[ug0.a.ORIENTATION_PORTRAIT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[ug0.a.ORIENTATION_PORTRAIT_UPSIDE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
