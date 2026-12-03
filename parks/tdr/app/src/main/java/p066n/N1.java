package p066n;

import A.d;
import A.n;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import p062m0.h;
import p070o.e;
import p070o.l;
import p074p.k;
import p074p.q;
import p098u.O;

/* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class N1 extends H1.c implements H1, H1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C1229e1 f18513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Handler f18514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Executor f18515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ScheduledExecutorService f18516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    H1.c f18517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    e f18518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    f<Void> f18519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    c.a<Void> f18520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f<List<Surface>> f18521j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f18512a = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<DeferrableSurface> f18522k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f18523l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f18524m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18525n = false;

    /* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
    class b extends CameraCaptureSession.StateCallback {
        b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
            N1.this.B(cameraCaptureSession);
            N1 n5 = N1.this;
            n5.o(n5);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
            N1.this.B(cameraCaptureSession);
            N1 n5 = N1.this;
            n5.p(n5);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            N1.this.B(cameraCaptureSession);
            N1 n5 = N1.this;
            n5.q(n5);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            c.a<Void> aVar;
            try {
                N1.this.B(cameraCaptureSession);
                N1 n5 = N1.this;
                n5.r(n5);
                synchronized (N1.this.f18512a) {
                    h.h(N1.this.f18520i, "OpenCaptureSession completer should not null");
                    N1 n6 = N1.this;
                    aVar = n6.f18520i;
                    n6.f18520i = null;
                }
            } finally {
                synchronized (N1.this.f18512a) {
                    h.h(N1.this.f18520i, "OpenCaptureSession completer should not null");
                    N1 n7 = N1.this;
                    aVar = n7.f18520i;
                    n7.f18520i = null;
                    aVar.f(new IllegalStateException("onConfigureFailed"));
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            c.a<Void> aVar;
            try {
                N1.this.B(cameraCaptureSession);
                N1 n5 = N1.this;
                n5.s(n5);
                synchronized (N1.this.f18512a) {
                    h.h(N1.this.f18520i, "OpenCaptureSession completer should not null");
                    N1 n6 = N1.this;
                    aVar = n6.f18520i;
                    n6.f18520i = null;
                }
            } finally {
                synchronized (N1.this.f18512a) {
                    h.h(N1.this.f18520i, "OpenCaptureSession completer should not null");
                    N1 n7 = N1.this;
                    aVar = n7.f18520i;
                    n7.f18520i = null;
                    aVar.c(null);
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            N1.this.B(cameraCaptureSession);
            N1 n5 = N1.this;
            n5.t(n5);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
            N1.this.B(cameraCaptureSession);
            N1 n5 = N1.this;
            n5.v(n5, surface);
        }
    }

    N1(C1229e1 c1229e1, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.f18513b = c1229e1;
        this.f18514c = handler;
        this.f18515d = executor;
        this.f18516e = scheduledExecutorService;
    }

    public static /* synthetic */ void w(N1 n5, H1 h5) {
        n5.f18513b.g(n5);
        n5.A(h5);
        if (n5.f18518g != null) {
            Objects.requireNonNull(n5.f18517f);
            n5.f18517f.q(h5);
            return;
        }
        O.l("SyncCaptureSessionBase", "[" + n5 + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
    }

    public static /* synthetic */ Object x(N1 n5, List list, l lVar, q qVar, c.a aVar) {
        String str;
        synchronized (n5.f18512a) {
            n5.C(list);
            h.j(n5.f18520i == null, "The openCaptureSessionCompleter can only set once!");
            n5.f18520i = aVar;
            lVar.a(qVar);
            str = "openCaptureSession[session=" + n5 + "]";
        }
        return str;
    }

    public static /* synthetic */ void y(N1 n5, H1 h5) {
        Objects.requireNonNull(n5.f18517f);
        n5.f18517f.A(h5);
    }

    public static /* synthetic */ f z(N1 n5, List list, List list2) {
        n5.getClass();
        O.a("SyncCaptureSessionBase", "[" + n5 + "] getSurface done with results: " + list2);
        if (list2.isEmpty()) {
            return n.n(new IllegalArgumentException("Unable to open capture session without surfaces"));
        }
        return list2.contains(null) ? n.n(new DeferrableSurface.SurfaceClosedException("Surface closed", (DeferrableSurface) list.get(list2.indexOf(null)))) : n.p(list2);
    }

    void B(CameraCaptureSession cameraCaptureSession) {
        if (this.f18518g == null) {
            this.f18518g = e.d(cameraCaptureSession, this.f18514c);
        }
    }

    void C(List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        synchronized (this.f18512a) {
            E();
            androidx.camera.core.impl.l.d(list);
            this.f18522k = list;
        }
    }

    boolean D() {
        boolean z4;
        synchronized (this.f18512a) {
            z4 = this.f18519h != null;
        }
        return z4;
    }

    void E() {
        synchronized (this.f18512a) {
            try {
                List<DeferrableSurface> list = this.f18522k;
                if (list != null) {
                    androidx.camera.core.impl.l.c(list);
                    this.f18522k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p066n.H1
    public void a() throws CameraAccessException {
        h.h(this.f18518g, "Need to call openCaptureSession before using this API.");
        this.f18518g.c().stopRepeating();
    }

    @Override // p066n.H1
    public void b() throws CameraAccessException {
        h.h(this.f18518g, "Need to call openCaptureSession before using this API.");
        this.f18518g.c().abortCaptures();
    }

    @Override // p066n.H1
    public void c() {
        E();
    }

    @Override // p066n.H1
    public void close() {
        h.h(this.f18518g, "Need to call openCaptureSession before using this API.");
        this.f18513b.h(this);
        this.f18518g.c().close();
        l().execute(new Runnable() { // from class: n.L1
            @Override // java.lang.Runnable
            public final void run() {
                N1 n5 = this.f18504a;
                n5.A(n5);
            }
        });
    }

    @Override // n.H1.a
    public q d(int i5, List<k> list, H1.c cVar) {
        this.f18517f = cVar;
        return new q(i5, list, l(), new b());
    }

    @Override // p066n.H1
    public CameraDevice f() {
        h.g(this.f18518g);
        return this.f18518g.c().getDevice();
    }

    @Override // p066n.H1
    public int g(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        h.h(this.f18518g, "Need to call openCaptureSession before using this API.");
        return this.f18518g.b(captureRequest, l(), captureCallback);
    }

    @Override // n.H1.a
    public f<List<Surface>> h(final List<DeferrableSurface> list, long j5) {
        synchronized (this.f18512a) {
            try {
                if (this.f18524m) {
                    return n.n(new CancellationException("Opener is disabled"));
                }
                d dVarF = d.a(androidx.camera.core.impl.l.e(list, false, j5, l(), this.f18516e)).f(new A.a() { // from class: n.J1
                    @Override // A.a
                    public final f apply(Object obj) {
                        return N1.z(this.f18416a, list, (List) obj);
                    }
                }, l());
                this.f18521j = dVarF;
                return n.s(dVarF);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // n.H1.a
    public f<Void> i(CameraDevice cameraDevice, final q qVar, final List<DeferrableSurface> list) {
        synchronized (this.f18512a) {
            try {
                if (this.f18524m) {
                    return n.n(new CancellationException("Opener is disabled"));
                }
                this.f18513b.k(this);
                final l lVarB = l.b(cameraDevice, this.f18514c);
                f<Void> fVarA = c.a(new c.InterfaceC0083c() { // from class: n.M1
                    @Override // androidx.concurrent.futures.c.InterfaceC0083c
                    public final Object a(c.a aVar) {
                        return N1.x(this.f18507a, list, lVarB, qVar, aVar);
                    }
                });
                this.f18519h = fVarA;
                n.j(fVarA, new a(), p122z.a.a());
                return n.s(this.f18519h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p066n.H1
    public int j(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        h.h(this.f18518g, "Need to call openCaptureSession before using this API.");
        return this.f18518g.a(list, l(), captureCallback);
    }

    @Override // p066n.H1
    public e k() {
        h.g(this.f18518g);
        return this.f18518g;
    }

    @Override // n.H1.a
    public Executor l() {
        return this.f18515d;
    }

    @Override // n.H1.c
    public void o(H1 h5) {
        Objects.requireNonNull(this.f18517f);
        this.f18517f.o(h5);
    }

    @Override // n.H1.c
    public void p(H1 h5) {
        Objects.requireNonNull(this.f18517f);
        this.f18517f.p(h5);
    }

    @Override // n.H1.c
    public void q(final H1 h5) {
        f<Void> fVar;
        synchronized (this.f18512a) {
            try {
                if (this.f18523l) {
                    fVar = null;
                } else {
                    this.f18523l = true;
                    h.h(this.f18519h, "Need to call openCaptureSession before using this API.");
                    fVar = this.f18519h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c();
        if (fVar != null) {
            fVar.b(new Runnable() { // from class: n.I1
                @Override // java.lang.Runnable
                public final void run() {
                    N1.w(this.f18407a, h5);
                }
            }, p122z.a.a());
        }
    }

    @Override // n.H1.c
    public void r(H1 h5) {
        Objects.requireNonNull(this.f18517f);
        c();
        this.f18513b.i(this);
        this.f18517f.r(h5);
    }

    @Override // n.H1.c
    public void s(H1 h5) {
        Objects.requireNonNull(this.f18517f);
        this.f18513b.j(this);
        this.f18517f.s(h5);
    }

    @Override // n.H1.a
    public boolean stop() {
        boolean z4;
        Future future = null;
        try {
            synchronized (this.f18512a) {
                try {
                    if (!this.f18524m) {
                        Future future2 = this.f18521j;
                        future = future2 != null ? future2 : null;
                        this.f18524m = true;
                    }
                    z4 = !D();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (future != null) {
                future.cancel(true);
            }
            return z4;
        } catch (Throwable th2) {
            if (future != null) {
                future.cancel(true);
            }
            throw th2;
        }
    }

    @Override // n.H1.c
    public void t(H1 h5) {
        Objects.requireNonNull(this.f18517f);
        this.f18517f.t(h5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // n.H1.c
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void A(final H1 h5) {
        f<Void> fVar;
        synchronized (this.f18512a) {
            try {
                if (this.f18525n) {
                    fVar = null;
                } else {
                    this.f18525n = true;
                    h.h(this.f18519h, "Need to call openCaptureSession before using this API.");
                    fVar = this.f18519h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (fVar != null) {
            fVar.b(new Runnable() { // from class: n.K1
                @Override // java.lang.Runnable
                public final void run() {
                    N1.y(this.f18422a, h5);
                }
            }, p122z.a.a());
        }
    }

    @Override // n.H1.c
    public void v(H1 h5, Surface surface) {
        Objects.requireNonNull(this.f18517f);
        this.f18517f.v(h5, surface);
    }

    @Override // p066n.H1
    public H1.c m() {
        return this;
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
    class a implements A.c<Void> {
        a() {
        }

        @Override // A.c
        public void a(Throwable th) {
            N1.this.c();
            N1 n5 = N1.this;
            n5.f18513b.i(n5);
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
        }
    }

    @Override // p066n.H1
    public void e(int i5) {
    }
}
