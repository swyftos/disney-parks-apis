package androidx.camera.core;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class FocusMeteringResult {
    private boolean mIsFocusSuccessful;

    private FocusMeteringResult(boolean z6) {
        this.mIsFocusSuccessful = z6;
    }

    public static FocusMeteringResult create(boolean z6) {
        return new FocusMeteringResult(z6);
    }

    public static FocusMeteringResult emptyInstance() {
        return new FocusMeteringResult(false);
    }

    public boolean isFocusSuccessful() {
        return this.mIsFocusSuccessful;
    }
}
