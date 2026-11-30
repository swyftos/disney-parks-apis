package androidx.camera.core;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class FocusMeteringResult {
    private boolean mIsFocusSuccessful;

    private FocusMeteringResult(boolean z5) {
        this.mIsFocusSuccessful = z5;
    }

    public static FocusMeteringResult create(boolean z5) {
        return new FocusMeteringResult(z5);
    }

    public static FocusMeteringResult emptyInstance() {
        return new FocusMeteringResult(false);
    }

    public boolean isFocusSuccessful() {
        return this.mIsFocusSuccessful;
    }
}
