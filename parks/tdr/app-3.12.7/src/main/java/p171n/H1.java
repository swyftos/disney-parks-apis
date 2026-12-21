package p171n;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import com.google.common.util.concurrent.f;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p183o.e;
import p196p.k;
import p196p.q;
import p300x.k0;

/* JADX INFO: compiled from: SynchronizedCaptureSession.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface H1 {

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public interface a {
        q d(int i10, List<k> list, c cVar);

        f<List<Surface>> h(List<DeferrableSurface> list, long j10);

        f<Void> i(CameraDevice cameraDevice, q qVar, List<DeferrableSurface> list);

        Executor l();

        boolean stop();
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f48146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScheduledExecutorService f48147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f48148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C4575e1 f48149d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final k0 f48150e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final k0 f48151f;

        b(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, C4575e1 c4575e1, k0 k0Var, k0 k0Var2) {
            this.f48146a = executor;
            this.f48147b = scheduledExecutorService;
            this.f48148c = handler;
            this.f48149d = c4575e1;
            this.f48150e = k0Var;
            this.f48151f = k0Var2;
        }

        a a() {
            return new R1(this.f48150e, this.f48151f, this.f48149d, this.f48146a, this.f48147b, this.f48148c);
        }
    }

    void a() throws CameraAccessException;

    void b() throws CameraAccessException;

    void c();

    void close();

    void e(int i10);

    CameraDevice f();

    int g(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int j(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    e k();

    c m();

    f<Void> n();

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public static abstract class c {
        void o(H1 h10) {
        }

        void p(H1 h10) {
        }

        public void q(H1 h10) {
        }

        public void r(H1 h10) {
        }

        void s(H1 h10) {
        }

        void t(H1 h10) {
        }

        void u(H1 h10) {
        }

        void v(H1 h10, Surface surface) {
        }
    }
}
