package androidx.camera.core.impl;

import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.Futures;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class CameraRepository {
    private static final String TAG = "CameraRepository";
    private androidx.concurrent.futures.c.a<Void> mDeinitCompleter;
    private com.google.common.util.concurrent.p<Void> mDeinitFuture;
    private final Object mCamerasLock = new Object();
    private final Map<String, CameraInternal> mCameras = new LinkedHashMap();
    private final Set<CameraInternal> mReleasingCameras = new HashSet();

    public static /* synthetic */ void a(CameraRepository cameraRepository, CameraInternal cameraInternal) {
        synchronized (cameraRepository.mCamerasLock) {
            try {
                cameraRepository.mReleasingCameras.remove(cameraInternal);
                if (cameraRepository.mReleasingCameras.isEmpty()) {
                    x4.j.j(cameraRepository.mDeinitCompleter);
                    cameraRepository.mDeinitCompleter.c(null);
                    cameraRepository.mDeinitCompleter = null;
                    cameraRepository.mDeinitFuture = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ Object b(CameraRepository cameraRepository, androidx.concurrent.futures.c.a aVar) {
        synchronized (cameraRepository.mCamerasLock) {
            cameraRepository.mDeinitCompleter = aVar;
        }
        return "CameraRepository-deinit";
    }

    public com.google.common.util.concurrent.p<Void> deinit() {
        synchronized (this.mCamerasLock) {
            try {
                if (this.mCameras.isEmpty()) {
                    com.google.common.util.concurrent.p<Void> pVarImmediateFuture = this.mDeinitFuture;
                    if (pVarImmediateFuture == null) {
                        pVarImmediateFuture = Futures.immediateFuture(null);
                    }
                    return pVarImmediateFuture;
                }
                com.google.common.util.concurrent.p<Void> pVarA = this.mDeinitFuture;
                if (pVarA == null) {
                    pVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c() { // from class: androidx.camera.core.impl.e
                        @Override // androidx.concurrent.futures.c.InterfaceC0082c
                        public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                            return CameraRepository.b(this.f2287a, aVar);
                        }
                    });
                    this.mDeinitFuture = pVarA;
                }
                this.mReleasingCameras.addAll(this.mCameras.values());
                for (final CameraInternal cameraInternal : this.mCameras.values()) {
                    cameraInternal.release().addListener(new Runnable() { // from class: androidx.camera.core.impl.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            CameraRepository.a(this.f2288a, cameraInternal);
                        }
                    }, CameraXExecutors.directExecutor());
                }
                this.mCameras.clear();
                return pVarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public CameraInternal getCamera(String str) {
        CameraInternal cameraInternal;
        synchronized (this.mCamerasLock) {
            try {
                cameraInternal = this.mCameras.get(str);
                if (cameraInternal == null) {
                    throw new IllegalArgumentException("Invalid camera: " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cameraInternal;
    }

    Set<String> getCameraIds() {
        LinkedHashSet linkedHashSet;
        synchronized (this.mCamerasLock) {
            linkedHashSet = new LinkedHashSet(this.mCameras.keySet());
        }
        return linkedHashSet;
    }

    public LinkedHashSet<CameraInternal> getCameras() {
        LinkedHashSet<CameraInternal> linkedHashSet;
        synchronized (this.mCamerasLock) {
            linkedHashSet = new LinkedHashSet<>(this.mCameras.values());
        }
        return linkedHashSet;
    }

    public void init(CameraFactory cameraFactory) throws InitializationException {
        synchronized (this.mCamerasLock) {
            try {
                for (String str : cameraFactory.getAvailableCameraIds()) {
                    Logger.d(TAG, "Added camera: " + str);
                    this.mCameras.put(str, cameraFactory.getCamera(str));
                }
            } catch (CameraUnavailableException e6) {
                throw new InitializationException(e6);
            }
        }
    }
}
