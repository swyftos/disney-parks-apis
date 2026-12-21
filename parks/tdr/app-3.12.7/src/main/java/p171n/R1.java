package p171n;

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
import p196p.q;
import p222r.h;
import p222r.i;
import p222r.s;
import p222r.u;
import p261u.O;
import p300x.k0;

/* JADX INFO: compiled from: SynchronizedCaptureSessionImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class R1 extends N1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ScheduledExecutorService f48289o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f48290p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<DeferrableSurface> f48291q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    f<List<Void>> f48292r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final i f48293s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final h f48294t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final s f48295u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final u f48296v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicBoolean f48297w;

    R1(k0 k0Var, k0 k0Var2, C4575e1 c4575e1, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(c4575e1, executor, scheduledExecutorService, handler);
        this.f48290p = new Object();
        this.f48297w = new AtomicBoolean(false);
        this.f48293s = new i(k0Var, k0Var2);
        this.f48295u = new s(k0Var.a(CaptureSessionStuckQuirk.class) || k0Var.a(IncorrectCaptureStateQuirk.class));
        this.f48294t = new h(k0Var2);
        this.f48296v = new u(k0Var2);
        this.f48289o = scheduledExecutorService;
    }

    public static /* synthetic */ f G(R1 r10, CameraDevice cameraDevice, q qVar, List list, List list2) {
        if (r10.f48296v.a()) {
            r10.I();
        }
        r10.J("start openCaptureSession");
        return super.i(cameraDevice, qVar, list);
    }

    public static /* synthetic */ void H(R1 r10) {
        r10.J("Session call super.close()");
        super.close();
    }

    private void I() {
        Iterator<H1> it = this.f48261b.d().iterator();
        while (it.hasNext()) {
            it.next().close();
        }
    }

    void J(String str) {
        O.a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    @Override // p171n.N1, p171n.H1
    public void c() {
        super.c();
        this.f48295u.g();
    }

    @Override // p171n.N1, p171n.H1
    public void close() {
        if (!this.f48297w.compareAndSet(false, true)) {
            J("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f48296v.a()) {
            try {
                J("Call abortCaptures() before closing session.");
                b();
            } catch (Exception e10) {
                J("Exception when calling abortCaptures()" + e10);
            }
        }
        J("Session call close()");
        this.f48295u.e().i(new Runnable() { // from class: n.P1
            @Override // java.lang.Runnable
            public final void run() {
                R1.H(this.f48282a);
            }
        }, l());
    }

    @Override // p171n.N1, p171n.H1
    public void e(int i10) {
        super.e(i10);
        if (i10 == 5) {
            synchronized (this.f48290p) {
                try {
                    if (D() && this.f48291q != null) {
                        J("Close DeferrableSurfaces for CameraDevice error.");
                        Iterator<DeferrableSurface> it = this.f48291q.iterator();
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

    @Override // p171n.N1, p171n.H1
    public int g(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return super.g(captureRequest, this.f48295u.d(captureCallback));
    }

    @Override // p171n.N1, n.H1.a
    public f<List<Surface>> h(List<DeferrableSurface> list, long j10) {
        f<List<Surface>> fVarH;
        synchronized (this.f48290p) {
            this.f48291q = list;
            fVarH = super.h(list, j10);
        }
        return fVarH;
    }

    @Override // p171n.N1, n.H1.a
    public f<Void> i(final CameraDevice cameraDevice, final q qVar, final List<DeferrableSurface> list) {
        f<Void> fVarS;
        synchronized (this.f48290p) {
            try {
                List<H1> listD = this.f48261b.d();
                ArrayList arrayList = new ArrayList();
                Iterator<H1> it = listD.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().n());
                }
                f<List<Void>> fVarW = n.w(arrayList);
                this.f48292r = fVarW;
                fVarS = n.s(d.a(fVarW).e(new a() { // from class: n.Q1
                    @Override // A.a
                    public final f apply(Object obj) {
                        return R1.G(this.f48284a, cameraDevice, qVar, list, (List) obj);
                    }
                }, l()));
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVarS;
    }

    @Override // p171n.N1, p171n.H1
    public int j(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return super.j(list, this.f48295u.d(captureCallback));
    }

    @Override // p171n.H1
    public f<Void> n() {
        return n.q(1500L, this.f48289o, this.f48295u.e());
    }

    @Override // p171n.N1, n.H1.c
    public void q(H1 h10) {
        synchronized (this.f48290p) {
            this.f48293s.a(this.f48291q);
        }
        J("onClosed()");
        super.q(h10);
    }

    @Override // p171n.N1, n.H1.c
    public void s(H1 h10) {
        J("Session onConfigured()");
        this.f48294t.c(h10, this.f48261b.e(), this.f48261b.d(), new h.a() { // from class: n.O1
            @Override // r.h.a
            public final void a(H1 h11) {
                super/*n.N1*/.s(h11);
            }
        });
    }

    @Override // p171n.N1, n.H1.a
    public boolean stop() {
        boolean zStop;
        synchronized (this.f48290p) {
            try {
                if (D()) {
                    this.f48293s.a(this.f48291q);
                } else {
                    f<List<Void>> fVar = this.f48292r;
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
