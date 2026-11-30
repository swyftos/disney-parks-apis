package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class xj {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[jj.values().length];
        try {
            iArr[jj.RECORD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[jj.TRANSCODE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[jj.PLAYBACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[jj.THUMBNAIL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
