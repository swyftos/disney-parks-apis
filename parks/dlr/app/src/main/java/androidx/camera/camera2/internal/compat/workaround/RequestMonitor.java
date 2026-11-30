package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.Camera2CaptureCallbacks;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class RequestMonitor {
    private static final String TAG = "RequestMonitor";
    private final boolean mQuirkEnabled;
    private final List<p<Void>> mRequestTasks = Collections.synchronizedList(new ArrayList());

    static class RequestCompleteListener extends CameraCaptureSession.CaptureCallback {
        androidx.concurrent.futures.c.a<Void> mStartRequestCompleter;
        final p<Void> mStartRequestFuture = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0082c() { // from class: androidx.camera.camera2.internal.compat.workaround.c
            @Override // androidx.concurrent.futures.c.InterfaceC0082c
            public final Object attachCompleter(androidx.concurrent.futures.c.a aVar) {
                return RequestMonitor.RequestCompleteListener.a(this.f1997a, aVar);
            }
        });

        RequestCompleteListener() {
        }

        public static /* synthetic */ Object a(RequestCompleteListener requestCompleteListener, androidx.concurrent.futures.c.a aVar) {
            requestCompleteListener.mStartRequestCompleter = aVar;
            return "RequestCompleteListener[" + requestCompleteListener + "]";
        }

        private void completeFuture() {
            androidx.concurrent.futures.c.a<Void> aVar = this.mStartRequestCompleter;
            if (aVar != null) {
                aVar.c(null);
                this.mStartRequestCompleter = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            completeFuture();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            completeFuture();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i6) {
            completeFuture();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i6, long j6) {
            completeFuture();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j6, long j7) {
            completeFuture();
        }
    }

    public RequestMonitor(boolean z5) {
        this.mQuirkEnabled = z5;
    }

    public static /* synthetic */ void a(RequestMonitor requestMonitor, RequestCompleteListener requestCompleteListener, p pVar) {
        requestMonitor.getClass();
        Objects.toString(requestCompleteListener);
        requestMonitor.toString();
        requestMonitor.mRequestTasks.remove(pVar);
    }

    public static /* synthetic */ Void b(List list) {
        return null;
    }

    public CameraCaptureSession.CaptureCallback createMonitorListener(CameraCaptureSession.CaptureCallback captureCallback) {
        return shouldMonitorRequest() ? Camera2CaptureCallbacks.createComboCallback(createMonitorListener(), captureCallback) : captureCallback;
    }

    public p<Void> getRequestsProcessedFuture() {
        return this.mRequestTasks.isEmpty() ? Futures.immediateFuture(null) : Futures.nonCancellationPropagating(Futures.transform(Futures.successfulAsList(new ArrayList(this.mRequestTasks)), new q.a() { // from class: androidx.camera.camera2.internal.compat.workaround.b
            @Override // q.a
            public final Object apply(Object obj) {
                return RequestMonitor.b((List) obj);
            }
        }, CameraXExecutors.directExecutor()));
    }

    public boolean shouldMonitorRequest() {
        return this.mQuirkEnabled;
    }

    public void stop() {
        LinkedList linkedList = new LinkedList(this.mRequestTasks);
        while (!linkedList.isEmpty()) {
            p pVar = (p) linkedList.poll();
            Objects.requireNonNull(pVar);
            pVar.cancel(true);
        }
    }

    private CameraCaptureSession.CaptureCallback createMonitorListener() {
        final RequestCompleteListener requestCompleteListener = new RequestCompleteListener();
        final p<Void> pVar = requestCompleteListener.mStartRequestFuture;
        this.mRequestTasks.add(pVar);
        toString();
        pVar.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.compat.workaround.a
            @Override // java.lang.Runnable
            public final void run() {
                RequestMonitor.a(this.f1994a, requestCompleteListener, pVar);
            }
        }, CameraXExecutors.directExecutor());
        return requestCompleteListener;
    }
}
