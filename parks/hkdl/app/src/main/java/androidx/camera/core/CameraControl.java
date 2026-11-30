package androidx.camera.core;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface CameraControl {

    public static final class OperationCanceledException extends Exception {
        public OperationCanceledException(String str) {
            super(str);
        }

        public OperationCanceledException(String str, Throwable th) {
            super(str, th);
        }
    }

    com.google.common.util.concurrent.p<Void> cancelFocusAndMetering();

    com.google.common.util.concurrent.p<Void> enableTorch(boolean z6);

    @ExperimentalExposureCompensation
    com.google.common.util.concurrent.p<Integer> setExposureCompensationIndex(int i6);

    com.google.common.util.concurrent.p<Void> setLinearZoom(float f6);

    com.google.common.util.concurrent.p<Void> setZoomRatio(float f6);

    com.google.common.util.concurrent.p<FocusMeteringResult> startFocusAndMetering(FocusMeteringAction focusMeteringAction);
}
