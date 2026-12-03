package p066n;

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
import p070o.e;
import p074p.k;
import p074p.q;
import p112x.k0;

/* JADX INFO: compiled from: SynchronizedCaptureSession.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface H1 {

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public interface a {
        q d(int i5, List<k> list, c cVar);

        f<List<Surface>> h(List<DeferrableSurface> list, long j5);

        f<Void> i(CameraDevice cameraDevice, q qVar, List<DeferrableSurface> list);

        Executor l();

        boolean stop();
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f18398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScheduledExecutorService f18399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f18400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C1229e1 f18401d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final k0 f18402e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final k0 f18403f;

        b(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, C1229e1 c1229e1, k0 k0Var, k0 k0Var2) {
            this.f18398a = executor;
            this.f18399b = scheduledExecutorService;
            this.f18400c = handler;
            this.f18401d = c1229e1;
            this.f18402e = k0Var;
            this.f18403f = k0Var2;
        }

        a a() {
            return new R1(this.f18402e, this.f18403f, this.f18401d, this.f18398a, this.f18399b, this.f18400c);
        }
    }

    void a() throws CameraAccessException;

    void b() throws CameraAccessException;

    void c();

    void close();

    void e(int i5);

    CameraDevice f();

    int g(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int j(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    e k();

    c m();

    f<Void> n();

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public static abstract class c {
        void o(H1 h5) {
        }

        void p(H1 h5) {
        }

        public void q(H1 h5) {
        }

        public void r(H1 h5) {
        }

        void s(H1 h5) {
        }

        void t(H1 h5) {
        }

        void u(H1 h5) {
        }

        void v(H1 h5, Surface surface) {
        }
    }
}
