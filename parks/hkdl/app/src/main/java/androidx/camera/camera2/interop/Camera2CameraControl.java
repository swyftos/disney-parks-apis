package androidx.camera.camera2.interop;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.TagBundle;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.p;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@ExperimentalCamera2Interop
public final class Camera2CameraControl {
    public static final String TAG_KEY = "Camera2CameraControl";
    private final Camera2CameraControlImpl mCamera2CameraControlImpl;
    androidx.concurrent.futures.c.a<Void> mCompleter;
    final Executor mExecutor;
    private boolean mIsActive = false;
    private boolean mPendingUpdate = false;
    final Object mLock = new Object();
    private Camera2ImplConfig.Builder mBuilder = new Camera2ImplConfig.Builder();
    private final Camera2CameraControlImpl.CaptureResultListener mCaptureResultListener = new Camera2CameraControlImpl.CaptureResultListener() { // from class: androidx.camera.camera2.interop.f
        @Override // androidx.camera.camera2.internal.Camera2CameraControlImpl.CaptureResultListener
        public final boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
            return Camera2CameraControl.e(this.f2104a, totalCaptureResult);
        }
    };

    public Camera2CameraControl(Camera2CameraControlImpl camera2CameraControlImpl, Executor executor) {
        this.mCamera2CameraControlImpl = camera2CameraControlImpl;
        this.mExecutor = executor;
    }

    private void addCaptureRequestOptionsInternal(CaptureRequestOptions captureRequestOptions) {
        synchronized (this.mLock) {
            try {
                for (Config.Option<?> option : captureRequestOptions.listOptions()) {
                    this.mBuilder.getMutableConfig().insertOption(option, captureRequestOptions.retrieveOption(option));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ Object c(final Camera2CameraControl camera2CameraControl, final androidx.concurrent.futures.c.a aVar) {
        camera2CameraControl.mExecutor.execute(new Runnable() { // from class: androidx.camera.camera2.interop.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f2097a.updateConfig(aVar);
            }
        });
        return "addCaptureRequestOptions";
    }

    private void clearCaptureRequestOptionsInternal() {
        synchronized (this.mLock) {
            this.mBuilder = new Camera2ImplConfig.Builder();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    public static /* synthetic */ boolean e(Camera2CameraControl camera2CameraControl, TotalCaptureResult totalCaptureResult) {
        androidx.concurrent.futures.c.a<Void> aVar;
        Integer tag;
        if (camera2CameraControl.mCompleter != null) {
            Object tag2 = totalCaptureResult.getRequest().getTag();
            if ((tag2 instanceof TagBundle) && (tag = ((TagBundle) tag2).getTag(TAG_KEY)) != null && tag.equals(Integer.valueOf(camera2CameraControl.mCompleter.hashCode()))) {
                aVar = camera2CameraControl.mCompleter;
                camera2CameraControl.mCompleter = null;
            } else {
                aVar = null;
            }
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return false;
        }
        aVar.c(null);
        return false;
    }

    public static /* synthetic */ Object f(final Camera2CameraControl camera2CameraControl, final androidx.concurrent.futures.c.a aVar) {
        camera2CameraControl.mExecutor.execute(new Runnable() { // from class: androidx.camera.camera2.interop.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f2101a.updateConfig(aVar);
            }
        });
        return "setCaptureRequestOptions";
    }

    public static Camera2CameraControl from(CameraControl cameraControl) {
        t4.j.b(cameraControl instanceof Camera2CameraControlImpl, "CameraControl doesn't contain Camera2 implementation.");
        return ((Camera2CameraControlImpl) cameraControl).getCamera2CameraControl();
    }

    public static /* synthetic */ Object h(final Camera2CameraControl camera2CameraControl, final androidx.concurrent.futures.c.a aVar) {
        camera2CameraControl.mExecutor.execute(new Runnable() { // from class: androidx.camera.camera2.interop.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f2106a.updateConfig(aVar);
            }
        });
        return "clearCaptureRequestOptions";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActiveInternal(boolean z6) {
        if (this.mIsActive == z6) {
            return;
        }
        this.mIsActive = z6;
        if (z6) {
            if (this.mPendingUpdate) {
                updateSession();
            }
        } else {
            clearCaptureRequestOptionsInternal();
            androidx.concurrent.futures.c.a<Void> aVar = this.mCompleter;
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("The camera control has became inactive."));
                this.mCompleter = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateConfig(androidx.concurrent.futures.c.a<Void> aVar) {
        this.mPendingUpdate = true;
        androidx.concurrent.futures.c.a<Void> aVar2 = this.mCompleter;
        if (aVar2 == null) {
            aVar2 = null;
        }
        this.mCompleter = aVar;
        if (this.mIsActive) {
            updateSession();
        }
        if (aVar2 != null) {
            aVar2.f(new CameraControl.OperationCanceledException("Camera2CameraControl was updated with new options."));
        }
    }

    private void updateSession() {
        this.mCamera2CameraControlImpl.updateSessionConfig();
        this.mPendingUpdate = false;
    }

    public p<Void> addCaptureRequestOptions(CaptureRequestOptions captureRequestOptions) {
        addCaptureRequestOptionsInternal(captureRequestOptions);
        return Futures.nonCancellationPropagating(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0086c() { // from class: androidx.camera.camera2.interop.a
            @Override // androidx.concurrent.futures.c.InterfaceC0086c
            public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                return Camera2CameraControl.c(this.f2096a, aVar);
            }
        }));
    }

    public p<Void> clearCaptureRequestOptions() {
        clearCaptureRequestOptionsInternal();
        return Futures.nonCancellationPropagating(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0086c() { // from class: androidx.camera.camera2.interop.g
            @Override // androidx.concurrent.futures.c.InterfaceC0086c
            public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                return Camera2CameraControl.h(this.f2105a, aVar);
            }
        }));
    }

    public Camera2ImplConfig getCamera2ImplConfig() {
        Camera2ImplConfig camera2ImplConfigBuild;
        synchronized (this.mLock) {
            try {
                if (this.mCompleter != null) {
                    this.mBuilder.getMutableConfig().insertOption(Camera2ImplConfig.CAPTURE_REQUEST_TAG_OPTION, Integer.valueOf(this.mCompleter.hashCode()));
                }
                camera2ImplConfigBuild = this.mBuilder.build();
            } catch (Throwable th) {
                throw th;
            }
        }
        return camera2ImplConfigBuild;
    }

    public Camera2CameraControlImpl.CaptureResultListener getCaptureRequestListener() {
        return this.mCaptureResultListener;
    }

    public CaptureRequestOptions getCaptureRequestOptions() {
        CaptureRequestOptions captureRequestOptionsBuild;
        synchronized (this.mLock) {
            captureRequestOptionsBuild = CaptureRequestOptions.Builder.from(this.mBuilder.build()).build();
        }
        return captureRequestOptionsBuild;
    }

    public void setActive(final boolean z6) {
        this.mExecutor.execute(new Runnable() { // from class: androidx.camera.camera2.interop.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f2099a.setActiveInternal(z6);
            }
        });
    }

    public p<Void> setCaptureRequestOptions(CaptureRequestOptions captureRequestOptions) {
        clearCaptureRequestOptionsInternal();
        addCaptureRequestOptionsInternal(captureRequestOptions);
        return Futures.nonCancellationPropagating(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0086c() { // from class: androidx.camera.camera2.interop.e
            @Override // androidx.concurrent.futures.c.InterfaceC0086c
            public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                return Camera2CameraControl.f(this.f2103a, aVar);
            }
        }));
    }
}
