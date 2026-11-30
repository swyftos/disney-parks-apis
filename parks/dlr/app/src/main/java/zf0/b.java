package zf0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public enum b {
    UNSUCCESSFUL,
    PARTIAL,
    SUCCESSFUL,
    STAGE_SUCCESSFUL;

    public static b fromNativeRecognitionState(int i) {
        return values()[i];
    }
}
