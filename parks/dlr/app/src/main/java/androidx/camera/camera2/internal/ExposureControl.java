package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.CameraControl;
import androidx.camera.core.ExposureState;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.utils.futures.Futures;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class ExposureControl {
    private static final int DEFAULT_EXPOSURE_COMPENSATION = 0;
    private final Camera2CameraControlImpl mCameraControl;
    private final Executor mExecutor;
    private final ExposureStateImpl mExposureStateImpl;
    private boolean mIsActive = false;
    private Camera2CameraControlImpl.CaptureResultListener mRunningCaptureResultListener;
    private androidx.concurrent.futures.c.a<Integer> mRunningCompleter;

    ExposureControl(Camera2CameraControlImpl camera2CameraControlImpl, CameraCharacteristicsCompat cameraCharacteristicsCompat, Executor executor) {
        this.mCameraControl = camera2CameraControlImpl;
        this.mExposureStateImpl = new ExposureStateImpl(cameraCharacteristicsCompat, 0);
        this.mExecutor = executor;
    }

    public static /* synthetic */ void a(ExposureControl exposureControl, final androidx.concurrent.futures.c.a aVar, final int i6) {
        if (!exposureControl.mIsActive) {
            exposureControl.mExposureStateImpl.setExposureCompensationIndex(0);
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            return;
        }
        exposureControl.clearRunningTask();
        x4.j.m(exposureControl.mRunningCompleter == null, "mRunningCompleter should be null when starting set a new exposure compensation value");
        x4.j.m(exposureControl.mRunningCaptureResultListener == null, "mRunningCaptureResultListener should be null when starting set a new exposure compensation value");
        Camera2CameraControlImpl.CaptureResultListener captureResultListener = new Camera2CameraControlImpl.CaptureResultListener() { // from class: androidx.camera.camera2.internal.h2
            @Override // androidx.camera.camera2.internal.Camera2CameraControlImpl.CaptureResultListener
            public final boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
                return ExposureControl.c(i6, aVar, totalCaptureResult);
            }
        };
        exposureControl.mRunningCaptureResultListener = captureResultListener;
        exposureControl.mRunningCompleter = aVar;
        exposureControl.mCameraControl.addCaptureResultListener(captureResultListener);
        exposureControl.mCameraControl.updateSessionConfigSynchronous();
    }

    public static /* synthetic */ Object b(final ExposureControl exposureControl, final int i6, final androidx.concurrent.futures.c.a aVar) {
        exposureControl.mExecutor.execute(new Runnable() { // from class: androidx.camera.camera2.internal.i2
            @Override // java.lang.Runnable
            public final void run() {
                ExposureControl.a(this.f2037a, aVar, i6);
            }
        });
        return "setExposureCompensationIndex[" + i6 + "]";
    }

    public static /* synthetic */ boolean c(int i6, androidx.concurrent.futures.c.a aVar, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION);
        if (num == null || num2 == null) {
            if (num2 == null || num2.intValue() != i6) {
                return false;
            }
            aVar.c(Integer.valueOf(i6));
            return true;
        }
        int iIntValue = num.intValue();
        if ((iIntValue != 2 && iIntValue != 3 && iIntValue != 4) || num2.intValue() != i6) {
            return false;
        }
        aVar.c(Integer.valueOf(i6));
        return true;
    }

    private void clearRunningTask() {
        androidx.concurrent.futures.c.a<Integer> aVar = this.mRunningCompleter;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Cancelled by another setExposureCompensationIndex()"));
            this.mRunningCompleter = null;
        }
        Camera2CameraControlImpl.CaptureResultListener captureResultListener = this.mRunningCaptureResultListener;
        if (captureResultListener != null) {
            this.mCameraControl.removeCaptureResultListener(captureResultListener);
            this.mRunningCaptureResultListener = null;
        }
    }

    static ExposureState getDefaultExposureState(CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        return new ExposureStateImpl(cameraCharacteristicsCompat, 0);
    }

    ExposureState getExposureState() {
        return this.mExposureStateImpl;
    }

    void setActive(boolean z5) {
        if (z5 == this.mIsActive) {
            return;
        }
        this.mIsActive = z5;
        if (z5) {
            return;
        }
        this.mExposureStateImpl.setExposureCompensationIndex(0);
        clearRunningTask();
    }

    void setCaptureRequestOption(Camera2ImplConfig.Builder builder) {
        builder.setCaptureRequestOptionWithPriority(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.mExposureStateImpl.getExposureCompensationIndex()), Config.OptionPriority.REQUIRED);
    }

    com.google.common.util.concurrent.p<Integer> setExposureCompensationIndex(final int i6) {
        if (!this.mExposureStateImpl.isExposureCompensationSupported()) {
            return Futures.immediateFailedFuture(new IllegalArgumentException("ExposureCompensation is not supported"));
        }
        Range<Integer> exposureCompensationRange = this.mExposureStateImpl.getExposureCompensationRange();
        if (exposureCompensationRange.contains(Integer.valueOf(i6))) {
            this.mExposureStateImpl.setExposureCompensationIndex(i6);
            return Futures.nonCancellationPropagating(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c() { // from class: androidx.camera.camera2.internal.j2
                @Override // androidx.concurrent.futures.c.InterfaceC0082c
                public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                    return ExposureControl.b(this.f2045a, i6, aVar);
                }
            }));
        }
        return Futures.immediateFailedFuture(new IllegalArgumentException("Requested ExposureCompensation " + i6 + " is not within valid range [" + exposureCompensationRange.getUpper() + ".." + exposureCompensationRange.getLower() + "]"));
    }
}
