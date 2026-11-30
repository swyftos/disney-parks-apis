package tg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public enum b {
    UNSUCCESSFUL,
    PARTIAL,
    SUCCESSFUL,
    STAGE_SUCCESSFUL;

    public static b fromNativeRecognitionState(int i) {
        return values()[i];
    }
}
