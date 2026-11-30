package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.CameraControl;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.futures.Futures;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class TorchControl {
    static final int DEFAULT_TORCH_STATE = 0;
    private static final String TAG = "TorchControl";
    private final Camera2CameraControlImpl mCamera2CameraControlImpl;
    private final Camera2CameraControlImpl.CaptureResultListener mCaptureResultListener;
    androidx.concurrent.futures.c.a<Void> mEnableTorchCompleter;
    private final Executor mExecutor;
    private final boolean mHasFlashUnit;
    private boolean mIsActive;
    boolean mTargetTorchEnabled;
    private final androidx.p001lifecycle.r0<Integer> mTorchState;

    TorchControl(Camera2CameraControlImpl camera2CameraControlImpl, CameraCharacteristicsCompat cameraCharacteristicsCompat, Executor executor) {
        Camera2CameraControlImpl.CaptureResultListener captureResultListener = new Camera2CameraControlImpl.CaptureResultListener() { // from class: androidx.camera.camera2.internal.TorchControl.1
            @Override // androidx.camera.camera2.internal.Camera2CameraControlImpl.CaptureResultListener
            public boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
                if (TorchControl.this.mEnableTorchCompleter != null) {
                    Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    boolean z6 = num != null && num.intValue() == 2;
                    TorchControl torchControl = TorchControl.this;
                    if (z6 == torchControl.mTargetTorchEnabled) {
                        torchControl.mEnableTorchCompleter.c(null);
                        TorchControl.this.mEnableTorchCompleter = null;
                    }
                }
                return false;
            }
        };
        this.mCaptureResultListener = captureResultListener;
        this.mCamera2CameraControlImpl = camera2CameraControlImpl;
        this.mExecutor = executor;
        Boolean bool = (Boolean) cameraCharacteristicsCompat.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        this.mHasFlashUnit = bool != null && bool.booleanValue();
        this.mTorchState = new androidx.p001lifecycle.r0<>(0);
        camera2CameraControlImpl.addCaptureResultListener(captureResultListener);
    }

    public static /* synthetic */ Object b(final TorchControl torchControl, final boolean z6, final androidx.concurrent.futures.c.a aVar) {
        torchControl.mExecutor.execute(new Runnable() { // from class: androidx.camera.camera2.internal.k1
            @Override // java.lang.Runnable
            public final void run() {
                this.f2023a.enableTorchInternal(aVar, z6);
            }
        });
        return "enableTorch: " + z6;
    }

    private <T> void setLiveDataValue(androidx.p001lifecycle.r0<T> r0Var, T t6) {
        if (Threads.isMainThread()) {
            r0Var.setValue(t6);
        } else {
            r0Var.postValue(t6);
        }
    }

    com.google.common.util.concurrent.p<Void> enableTorch(final boolean z6) {
        if (this.mHasFlashUnit) {
            setLiveDataValue(this.mTorchState, Integer.valueOf(z6 ? 1 : 0));
            return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0086c() { // from class: androidx.camera.camera2.internal.l1
                @Override // androidx.concurrent.futures.c.InterfaceC0086c
                public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                    return TorchControl.b(this.f2028a, z6, aVar);
                }
            });
        }
        Logger.d(TAG, "Unable to enableTorch due to there is no flash unit.");
        return Futures.immediateFailedFuture(new IllegalStateException("No flash unit"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void enableTorchInternal(androidx.concurrent.futures.c.a<Void> aVar, boolean z6) {
        if (!this.mIsActive) {
            setLiveDataValue(this.mTorchState, 0);
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            return;
        }
        this.mTargetTorchEnabled = z6;
        this.mCamera2CameraControlImpl.enableTorchInternal(z6);
        setLiveDataValue(this.mTorchState, Integer.valueOf(z6 ? 1 : 0));
        androidx.concurrent.futures.c.a<Void> aVar2 = this.mEnableTorchCompleter;
        if (aVar2 != null) {
            aVar2.f(new CameraControl.OperationCanceledException("There is a new enableTorch being set"));
        }
        this.mEnableTorchCompleter = aVar;
    }

    androidx.p001lifecycle.m0<Integer> getTorchState() {
        return this.mTorchState;
    }

    void setActive(boolean z6) {
        if (this.mIsActive == z6) {
            return;
        }
        this.mIsActive = z6;
        if (z6) {
            return;
        }
        if (this.mTargetTorchEnabled) {
            this.mTargetTorchEnabled = false;
            this.mCamera2CameraControlImpl.enableTorchInternal(false);
            setLiveDataValue(this.mTorchState, 0);
        }
        androidx.concurrent.futures.c.a<Void> aVar = this.mEnableTorchCompleter;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.mEnableTorchCompleter = null;
        }
    }
}
