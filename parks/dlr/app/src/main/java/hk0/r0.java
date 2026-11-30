package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class r0 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[p2.values().length];
        try {
            iArr[p2.INTEGER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[p2.FLOAT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[p2.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[p2.LONG.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[p2.BYTE_BUFFER.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
