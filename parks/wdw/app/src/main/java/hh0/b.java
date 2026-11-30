package hh0;

/* JADX INFO: loaded from: classes3.dex */
public enum b {
    UNSUCCESSFUL,
    PARTIAL,
    SUCCESSFUL,
    STAGE_SUCCESSFUL;

    public static b fromNativeRecognitionState(int i) {
        return values()[i];
    }
}
