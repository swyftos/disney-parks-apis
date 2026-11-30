package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.camera2.internal.compat.workaround.FlashAvailabilityChecker;
import androidx.camera.core.CameraControl;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.futures.Futures;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class TorchControl {
    static final int DEFAULT_TORCH_STATE = 0;
    private static final String TAG = "TorchControl";
    private final Camera2CameraControlImpl mCamera2CameraControlImpl;
    androidx.concurrent.futures.c.a<Void> mEnableTorchCompleter;
    private final Executor mExecutor;
    private final boolean mHasFlashUnit;
    private boolean mIsActive;
    boolean mTargetTorchEnabled;
    private final androidx.lifecycle.r0<Integer> mTorchState;

    TorchControl(Camera2CameraControlImpl camera2CameraControlImpl, CameraCharacteristicsCompat cameraCharacteristicsCompat, Executor executor) {
        this.mCamera2CameraControlImpl = camera2CameraControlImpl;
        this.mExecutor = executor;
        Objects.requireNonNull(cameraCharacteristicsCompat);
        this.mHasFlashUnit = FlashAvailabilityChecker.isFlashAvailable(new r0(cameraCharacteristicsCompat));
        this.mTorchState = new androidx.lifecycle.r0<>(0);
        camera2CameraControlImpl.addCaptureResultListener(new Camera2CameraControlImpl.CaptureResultListener() { // from class: androidx.camera.camera2.internal.r3
            @Override // androidx.camera.camera2.internal.Camera2CameraControlImpl.CaptureResultListener
            public final boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
                return TorchControl.b(this.f2129a, totalCaptureResult);
            }
        });
    }

    public static /* synthetic */ Object a(final TorchControl torchControl, final boolean z5, final androidx.concurrent.futures.c.a aVar) {
        torchControl.mExecutor.execute(new Runnable() { // from class: androidx.camera.camera2.internal.s3
            @Override // java.lang.Runnable
            public final void run() {
                this.f2137a.enableTorchInternal(aVar, z5);
            }
        });
        return "enableTorch: " + z5;
    }

    public static /* synthetic */ boolean b(TorchControl torchControl, TotalCaptureResult totalCaptureResult) {
        if (torchControl.mEnableTorchCompleter != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num != null && num.intValue() == 2) == torchControl.mTargetTorchEnabled) {
                torchControl.mEnableTorchCompleter.c(null);
                torchControl.mEnableTorchCompleter = null;
            }
        }
        return false;
    }

    private <T> void setLiveDataValue(androidx.lifecycle.r0<T> r0Var, T t5) {
        if (Threads.isMainThread()) {
            r0Var.setValue(t5);
        } else {
            r0Var.postValue(t5);
        }
    }

    com.google.common.util.concurrent.p<Void> enableTorch(final boolean z5) {
        if (this.mHasFlashUnit) {
            setLiveDataValue(this.mTorchState, Integer.valueOf(z5 ? 1 : 0));
            return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c() { // from class: androidx.camera.camera2.internal.q3
                @Override // androidx.concurrent.futures.c.InterfaceC0082c
                public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                    return TorchControl.a(this.f2118a, z5, aVar);
                }
            });
        }
        Logger.d(TAG, "Unable to enableTorch due to there is no flash unit.");
        return Futures.immediateFailedFuture(new IllegalStateException("No flash unit"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void enableTorchInternal(androidx.concurrent.futures.c.a<Void> aVar, boolean z5) {
        if (!this.mHasFlashUnit) {
            if (aVar != null) {
                aVar.f(new IllegalStateException("No flash unit"));
            }
        } else {
            if (!this.mIsActive) {
                setLiveDataValue(this.mTorchState, 0);
                if (aVar != null) {
                    aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                    return;
                }
                return;
            }
            this.mTargetTorchEnabled = z5;
            this.mCamera2CameraControlImpl.enableTorchInternal(z5);
            setLiveDataValue(this.mTorchState, Integer.valueOf(z5 ? 1 : 0));
            androidx.concurrent.futures.c.a<Void> aVar2 = this.mEnableTorchCompleter;
            if (aVar2 != null) {
                aVar2.f(new CameraControl.OperationCanceledException("There is a new enableTorch being set"));
            }
            this.mEnableTorchCompleter = aVar;
        }
    }

    androidx.lifecycle.m0<Integer> getTorchState() {
        return this.mTorchState;
    }

    void setActive(boolean z5) {
        if (this.mIsActive == z5) {
            return;
        }
        this.mIsActive = z5;
        if (z5) {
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
