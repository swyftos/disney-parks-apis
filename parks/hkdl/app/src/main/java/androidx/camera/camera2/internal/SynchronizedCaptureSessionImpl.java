package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class SynchronizedCaptureSessionImpl extends SynchronizedCaptureSessionBaseImpl {
    private static final String TAG = "SyncCaptureSessionImpl";
    private final CameraCaptureSession.CaptureCallback mCaptureCallback;
    androidx.concurrent.futures.c.a<Void> mClosingDeferrableSurfaceCompleter;
    private final com.google.common.util.concurrent.p<Void> mClosingDeferrableSurfaceFuture;
    private List<DeferrableSurface> mDeferrableSurfaces;
    private final Set<String> mEnabledFeature;
    private boolean mHasSubmittedRepeating;
    private final Object mObjectLock;
    com.google.common.util.concurrent.p<Void> mOpeningCaptureSession;
    androidx.concurrent.futures.c.a<Void> mStartStreamingCompleter;
    private final com.google.common.util.concurrent.p<Void> mStartStreamingFuture;
    com.google.common.util.concurrent.p<List<Surface>> mStartingSurface;

    SynchronizedCaptureSessionImpl(Set<String> set, CaptureSessionRepository captureSessionRepository, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(captureSessionRepository, executor, scheduledExecutorService, handler);
        this.mObjectLock = new Object();
        this.mCaptureCallback = new CameraCaptureSession.CaptureCallback() { // from class: androidx.camera.camera2.internal.SynchronizedCaptureSessionImpl.1
            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i6) {
                androidx.concurrent.futures.c.a<Void> aVar = SynchronizedCaptureSessionImpl.this.mStartStreamingCompleter;
                if (aVar != null) {
                    aVar.d();
                    SynchronizedCaptureSessionImpl.this.mStartStreamingCompleter = null;
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j6, long j7) {
                androidx.concurrent.futures.c.a<Void> aVar = SynchronizedCaptureSessionImpl.this.mStartStreamingCompleter;
                if (aVar != null) {
                    aVar.c(null);
                    SynchronizedCaptureSessionImpl.this.mStartStreamingCompleter = null;
                }
            }
        };
        this.mEnabledFeature = set;
        if (set.contains("wait_for_request")) {
            this.mStartStreamingFuture = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0086c() { // from class: androidx.camera.camera2.internal.g1
                @Override // androidx.concurrent.futures.c.InterfaceC0086c
                public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                    return SynchronizedCaptureSessionImpl.h(this.f2008a, aVar);
                }
            });
        } else {
            this.mStartStreamingFuture = Futures.immediateFuture(null);
        }
        if (set.contains("deferrableSurface_close")) {
            this.mClosingDeferrableSurfaceFuture = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0086c() { // from class: androidx.camera.camera2.internal.h1
                @Override // androidx.concurrent.futures.c.InterfaceC0086c
                public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                    return SynchronizedCaptureSessionImpl.d(this.f2011a, aVar);
                }
            });
        } else {
            this.mClosingDeferrableSurfaceFuture = Futures.immediateFuture(null);
        }
    }

    public static /* synthetic */ Object d(SynchronizedCaptureSessionImpl synchronizedCaptureSessionImpl, androidx.concurrent.futures.c.a aVar) {
        synchronizedCaptureSessionImpl.mClosingDeferrableSurfaceCompleter = aVar;
        return "ClosingDeferrableSurfaceFuture[session=" + synchronizedCaptureSessionImpl + "]";
    }

    public static /* synthetic */ void f(SynchronizedCaptureSessionImpl synchronizedCaptureSessionImpl) {
        synchronizedCaptureSessionImpl.debugLog("Session call super.close()");
        super.close();
    }

    static void forceOnClosed(Set<SynchronizedCaptureSession> set) {
        for (SynchronizedCaptureSession synchronizedCaptureSession : set) {
            synchronizedCaptureSession.getStateCallback().onClosed(synchronizedCaptureSession);
        }
    }

    private void forceOnConfigureFailed(Set<SynchronizedCaptureSession> set) {
        for (SynchronizedCaptureSession synchronizedCaptureSession : set) {
            synchronizedCaptureSession.getStateCallback().onConfigureFailed(synchronizedCaptureSession);
        }
    }

    private List<com.google.common.util.concurrent.p<Void>> getBlockerFuture(String str, List<SynchronizedCaptureSession> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<SynchronizedCaptureSession> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getSynchronizedBlocker(str));
        }
        return arrayList;
    }

    public static /* synthetic */ Object h(SynchronizedCaptureSessionImpl synchronizedCaptureSessionImpl, androidx.concurrent.futures.c.a aVar) {
        synchronizedCaptureSessionImpl.mStartStreamingCompleter = aVar;
        return "StartStreamingFuture[session=" + synchronizedCaptureSessionImpl + "]";
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSession
    public void close() {
        debugLog("Session call close()");
        if (this.mEnabledFeature.contains("wait_for_request")) {
            synchronized (this.mObjectLock) {
                try {
                    if (!this.mHasSubmittedRepeating) {
                        this.mStartStreamingFuture.cancel(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.mStartStreamingFuture.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.j1
            @Override // java.lang.Runnable
            public final void run() {
                SynchronizedCaptureSessionImpl.f(this.f2019a);
            }
        }, getExecutor());
    }

    void closeConfiguredDeferrableSurfaces() {
        synchronized (this.mObjectLock) {
            try {
                if (this.mDeferrableSurfaces == null) {
                    debugLog("deferrableSurface == null, maybe forceClose, skip close");
                    return;
                }
                if (this.mEnabledFeature.contains("deferrableSurface_close")) {
                    Iterator<DeferrableSurface> it = this.mDeferrableSurfaces.iterator();
                    while (it.hasNext()) {
                        it.next().close();
                    }
                    debugLog("deferrableSurface closed");
                    stopDeferrableSurface();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void debugLog(String str) {
        Logger.d(TAG, "[" + this + "] " + str);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSession
    public com.google.common.util.concurrent.p<Void> getSynchronizedBlocker(String str) {
        str.getClass();
        if (str.equals("wait_for_request")) {
            return Futures.nonCancellationPropagating(this.mStartStreamingFuture);
        }
        return !str.equals("deferrableSurface_close") ? super.getSynchronizedBlocker(str) : Futures.nonCancellationPropagating(this.mClosingDeferrableSurfaceFuture);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public void onClosed(SynchronizedCaptureSession synchronizedCaptureSession) {
        closeConfiguredDeferrableSurfaces();
        debugLog("onClosed()");
        super.onClosed(synchronizedCaptureSession);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public void onConfigured(SynchronizedCaptureSession synchronizedCaptureSession) {
        SynchronizedCaptureSession next;
        SynchronizedCaptureSession next2;
        debugLog("Session onConfigured()");
        if (this.mEnabledFeature.contains("force_close")) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<SynchronizedCaptureSession> it = this.mCaptureSessionRepository.getCreatingCaptureSessions().iterator();
            while (it.hasNext() && (next2 = it.next()) != synchronizedCaptureSession) {
                linkedHashSet.add(next2);
            }
            forceOnConfigureFailed(linkedHashSet);
        }
        super.onConfigured(synchronizedCaptureSession);
        if (this.mEnabledFeature.contains("force_close")) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<SynchronizedCaptureSession> it2 = this.mCaptureSessionRepository.getCaptureSessions().iterator();
            while (it2.hasNext() && (next = it2.next()) != synchronizedCaptureSession) {
                linkedHashSet2.add(next);
            }
            forceOnClosed(linkedHashSet2);
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener.OpenerImpl
    public com.google.common.util.concurrent.p<Void> openCaptureSession(final CameraDevice cameraDevice, final SessionConfigurationCompat sessionConfigurationCompat) {
        com.google.common.util.concurrent.p<Void> pVarNonCancellationPropagating;
        synchronized (this.mObjectLock) {
            FutureChain futureChainTransformAsync = FutureChain.from(Futures.successfulAsList(getBlockerFuture("wait_for_request", this.mCaptureSessionRepository.getClosingCaptureSession()))).transformAsync(new AsyncFunction() { // from class: androidx.camera.camera2.internal.f1
                @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
                public final com.google.common.util.concurrent.p apply(Object obj) {
                    return super/*androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl*/.openCaptureSession(cameraDevice, sessionConfigurationCompat);
                }
            }, CameraXExecutors.directExecutor());
            this.mOpeningCaptureSession = futureChainTransformAsync;
            pVarNonCancellationPropagating = Futures.nonCancellationPropagating(futureChainTransformAsync);
        }
        return pVarNonCancellationPropagating;
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSession
    public int setSingleRepeatingRequest(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        int singleRepeatingRequest;
        if (!this.mEnabledFeature.contains("wait_for_request")) {
            return super.setSingleRepeatingRequest(captureRequest, captureCallback);
        }
        synchronized (this.mObjectLock) {
            this.mHasSubmittedRepeating = true;
            singleRepeatingRequest = super.setSingleRepeatingRequest(captureRequest, Camera2CaptureCallbacks.createComboCallback(this.mCaptureCallback, captureCallback));
        }
        return singleRepeatingRequest;
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener.OpenerImpl
    public com.google.common.util.concurrent.p<List<Surface>> startWithDeferrableSurface(final List<DeferrableSurface> list, final long j6) {
        com.google.common.util.concurrent.p<List<Surface>> pVarNonCancellationPropagating;
        synchronized (this.mObjectLock) {
            try {
                this.mDeferrableSurfaces = list;
                List<com.google.common.util.concurrent.p<Void>> blockerFuture = Collections.EMPTY_LIST;
                if (this.mEnabledFeature.contains("force_close")) {
                    Map<SynchronizedCaptureSession, List<DeferrableSurface>> mapRegisterDeferrableSurface = this.mCaptureSessionRepository.registerDeferrableSurface(this, list);
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<SynchronizedCaptureSession, List<DeferrableSurface>> entry : mapRegisterDeferrableSurface.entrySet()) {
                        if (entry.getKey() != this && !Collections.disjoint(entry.getValue(), this.mDeferrableSurfaces)) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    blockerFuture = getBlockerFuture("deferrableSurface_close", arrayList);
                }
                FutureChain futureChainTransformAsync = FutureChain.from(Futures.successfulAsList(blockerFuture)).transformAsync(new AsyncFunction() { // from class: androidx.camera.camera2.internal.i1
                    @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
                    public final com.google.common.util.concurrent.p apply(Object obj) {
                        return super/*androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl*/.startWithDeferrableSurface(list, j6);
                    }
                }, getExecutor());
                this.mStartingSurface = futureChainTransformAsync;
                pVarNonCancellationPropagating = Futures.nonCancellationPropagating(futureChainTransformAsync);
            } catch (Throwable th) {
                throw th;
            }
        }
        return pVarNonCancellationPropagating;
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener.OpenerImpl
    public boolean stop() {
        boolean zStop;
        synchronized (this.mObjectLock) {
            try {
                if (isCameraCaptureSessionOpen()) {
                    closeConfiguredDeferrableSurfaces();
                } else {
                    com.google.common.util.concurrent.p<Void> pVar = this.mOpeningCaptureSession;
                    if (pVar != null) {
                        pVar.cancel(true);
                    }
                    com.google.common.util.concurrent.p<List<Surface>> pVar2 = this.mStartingSurface;
                    if (pVar2 != null) {
                        pVar2.cancel(true);
                    }
                    stopDeferrableSurface();
                }
                zStop = super.stop();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zStop;
    }

    void stopDeferrableSurface() {
        if (this.mEnabledFeature.contains("deferrableSurface_close")) {
            this.mCaptureSessionRepository.unregisterDeferrableSurface(this);
            androidx.concurrent.futures.c.a<Void> aVar = this.mClosingDeferrableSurfaceCompleter;
            if (aVar != null) {
                aVar.c(null);
            }
        }
    }
}
