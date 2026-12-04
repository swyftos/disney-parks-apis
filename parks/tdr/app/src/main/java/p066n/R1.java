package p066n;

import A.a;
import A.d;
import A.n;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import com.google.common.util.concurrent.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p074p.q;
import p084r.h;
import p084r.i;
import p084r.s;
import p084r.u;
import p098u.O;
import p112x.k0;

/* JADX INFO: compiled from: SynchronizedCaptureSessionImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class R1 extends N1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ScheduledExecutorService f18541o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f18542p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<DeferrableSurface> f18543q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    f<List<Void>> f18544r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final i f18545s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final h f18546t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final s f18547u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final u f18548v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicBoolean f18549w;

    R1(k0 k0Var, k0 k0Var2, C1229e1 c1229e1, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(c1229e1, executor, scheduledExecutorService, handler);
        this.f18542p = new Object();
        this.f18549w = new AtomicBoolean(false);
        this.f18545s = new i(k0Var, k0Var2);
        this.f18547u = new s(k0Var.a(CaptureSessionStuckQuirk.class) || k0Var.a(IncorrectCaptureStateQuirk.class));
        this.f18546t = new h(k0Var2);
        this.f18548v = new u(k0Var2);
        this.f18541o = scheduledExecutorService;
    }

    public static /* synthetic */ f G(R1 r5, CameraDevice cameraDevice, q qVar, List list, List list2) {
        if (r5.f18548v.a()) {
            r5.I();
        }
        r5.J("start openCaptureSession");
        return super.i(cameraDevice, qVar, list);
    }

    public static /* synthetic */ void H(R1 r5) {
        r5.J("Session call super.close()");
        super.close();
    }

    private void I() {
        Iterator<H1> it = this.f18513b.d().iterator();
        while (it.hasNext()) {
            it.next().close();
        }
    }

    void J(String str) {
        O.a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    @Override // p066n.N1, p066n.H1
    public void c() {
        super.c();
        this.f18547u.g();
    }

    @Override // p066n.N1, p066n.H1
    public void close() {
        if (!this.f18549w.compareAndSet(false, true)) {
            J("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f18548v.a()) {
            try {
                J("Call abortCaptures() before closing session.");
                b();
            } catch (Exception e5) {
                J("Exception when calling abortCaptures()" + e5);
            }
        }
        J("Session call close()");
        this.f18547u.e().b(new Runnable() { // from class: n.P1
            @Override // java.lang.Runnable
            public final void run() {
                R1.H(this.f18534a);
            }
        }, l());
    }

    @Override // p066n.N1, p066n.H1
    public void e(int i5) {
        super.e(i5);
        if (i5 == 5) {
            synchronized (this.f18542p) {
                try {
                    if (D() && this.f18543q != null) {
                        J("Close DeferrableSurfaces for CameraDevice error.");
                        Iterator<DeferrableSurface> it = this.f18543q.iterator();
                        while (it.hasNext()) {
                            it.next().d();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p066n.N1, p066n.H1
    public int g(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return super.g(captureRequest, this.f18547u.d(captureCallback));
    }

    @Override // p066n.N1, n.H1.a
    public f<List<Surface>> h(List<DeferrableSurface> list, long j5) {
        f<List<Surface>> fVarH;
        synchronized (this.f18542p) {
            this.f18543q = list;
            fVarH = super.h(list, j5);
        }
        return fVarH;
    }

    @Override // p066n.N1, n.H1.a
    public f<Void> i(final CameraDevice cameraDevice, final q qVar, final List<DeferrableSurface> list) {
        f<Void> fVarS;
        synchronized (this.f18542p) {
            try {
                List<H1> listD = this.f18513b.d();
                ArrayList arrayList = new ArrayList();
                Iterator<H1> it = listD.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().n());
                }
                f<List<Void>> fVarW = n.w(arrayList);
                this.f18544r = fVarW;
                fVarS = n.s(d.a(fVarW).f(new a() { // from class: n.Q1
                    @Override // A.a
                    public final f apply(Object obj) {
                        return R1.G(this.f18536a, cameraDevice, qVar, list, (List) obj);
                    }
                }, l()));
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVarS;
    }

    @Override // p066n.N1, p066n.H1
    public int j(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return super.j(list, this.f18547u.d(captureCallback));
    }

    @Override // p066n.H1
    public f<Void> n() {
        return n.q(1500L, this.f18541o, this.f18547u.e());
    }

    @Override // p066n.N1, n.H1.c
    public void q(H1 h5) {
        synchronized (this.f18542p) {
            this.f18545s.a(this.f18543q);
        }
        J("onClosed()");
        super.q(h5);
    }

    @Override // p066n.N1, n.H1.c
    public void s(H1 h5) {
        J("Session onConfigured()");
        this.f18546t.c(h5, this.f18513b.e(), this.f18513b.d(), new h.a() { // from class: n.O1
            @Override // r.h.a
            public final void a(H1 h6) {
                super/*n.N1*/.s(h6);
            }
        });
    }

    @Override // p066n.N1, n.H1.a
    public boolean stop() {
        boolean zStop;
        synchronized (this.f18542p) {
            try {
                if (D()) {
                    this.f18545s.a(this.f18543q);
                } else {
                    f<List<Void>> fVar = this.f18544r;
                    if (fVar != null) {
                        fVar.cancel(true);
                    }
                }
                zStop = super.stop();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zStop;
    }
}
