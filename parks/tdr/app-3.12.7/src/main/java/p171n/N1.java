package p171n;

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
import java.util.concurrent.ScheduledExecutorService;
import p146l0.h;
import p183o.e;
import p183o.l;
import p196p.k;
import p196p.q;
import p261u.O;

/* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class N1 extends H1.c implements H1, H1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C4575e1 f48261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Handler f48262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Executor f48263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ScheduledExecutorService f48264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    H1.c f48265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    e f48266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    f<Void> f48267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    c.a<Void> f48268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f<List<Surface>> f48269j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f48260a = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<DeferrableSurface> f48270k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f48271l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f48272m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f48273n = false;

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
            N1 n10 = N1.this;
            n10.o(n10);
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
            N1 n10 = N1.this;
            n10.p(n10);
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
            N1 n10 = N1.this;
            n10.q(n10);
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
                N1 n10 = N1.this;
                n10.r(n10);
                synchronized (N1.this.f48260a) {
                    h.h(N1.this.f48268i, "OpenCaptureSession completer should not null");
                    N1 n11 = N1.this;
                    aVar = n11.f48268i;
                    n11.f48268i = null;
                }
            } finally {
                synchronized (N1.this.f48260a) {
                    h.h(N1.this.f48268i, "OpenCaptureSession completer should not null");
                    N1 n12 = N1.this;
                    aVar = n12.f48268i;
                    n12.f48268i = null;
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
                N1 n10 = N1.this;
                n10.s(n10);
                synchronized (N1.this.f48260a) {
                    h.h(N1.this.f48268i, "OpenCaptureSession completer should not null");
                    N1 n11 = N1.this;
                    aVar = n11.f48268i;
                    n11.f48268i = null;
                }
            } finally {
                synchronized (N1.this.f48260a) {
                    h.h(N1.this.f48268i, "OpenCaptureSession completer should not null");
                    N1 n12 = N1.this;
                    aVar = n12.f48268i;
                    n12.f48268i = null;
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
            N1 n10 = N1.this;
            n10.t(n10);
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
            N1 n10 = N1.this;
            n10.v(n10, surface);
        }
    }

    N1(C4575e1 c4575e1, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.f48261b = c4575e1;
        this.f48262c = handler;
        this.f48263d = executor;
        this.f48264e = scheduledExecutorService;
    }

    public static /* synthetic */ void w(N1 n10, H1 h10) {
        n10.f48261b.g(n10);
        n10.A(h10);
        if (n10.f48266g != null) {
            Objects.requireNonNull(n10.f48265f);
            n10.f48265f.q(h10);
            return;
        }
        O.l("SyncCaptureSessionBase", "[" + n10 + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
    }

    public static /* synthetic */ Object x(N1 n10, List list, l lVar, q qVar, c.a aVar) {
        String str;
        synchronized (n10.f48260a) {
            n10.C(list);
            h.j(n10.f48268i == null, "The openCaptureSessionCompleter can only set once!");
            n10.f48268i = aVar;
            lVar.a(qVar);
            str = "openCaptureSession[session=" + n10 + "]";
        }
        return str;
    }

    public static /* synthetic */ void y(N1 n10, H1 h10) {
        Objects.requireNonNull(n10.f48265f);
        n10.f48265f.A(h10);
    }

    public static /* synthetic */ f z(N1 n10, List list, List list2) {
        n10.getClass();
        O.a("SyncCaptureSessionBase", "[" + n10 + "] getSurface done with results: " + list2);
        if (list2.isEmpty()) {
            return n.n(new IllegalArgumentException("Unable to open capture session without surfaces"));
        }
        return list2.contains(null) ? n.n(new DeferrableSurface.SurfaceClosedException("Surface closed", (DeferrableSurface) list.get(list2.indexOf(null)))) : n.p(list2);
    }

    void B(CameraCaptureSession cameraCaptureSession) {
        if (this.f48266g == null) {
            this.f48266g = e.d(cameraCaptureSession, this.f48262c);
        }
    }

    void C(List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        synchronized (this.f48260a) {
            E();
            androidx.camera.core.impl.l.d(list);
            this.f48270k = list;
        }
    }

    boolean D() {
        boolean z10;
        synchronized (this.f48260a) {
            z10 = this.f48267h != null;
        }
        return z10;
    }

    void E() {
        synchronized (this.f48260a) {
            try {
                List<DeferrableSurface> list = this.f48270k;
                if (list != null) {
                    androidx.camera.core.impl.l.c(list);
                    this.f48270k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p171n.H1
    public void a() throws CameraAccessException {
        h.h(this.f48266g, "Need to call openCaptureSession before using this API.");
        this.f48266g.c().stopRepeating();
    }

    @Override // p171n.H1
    public void b() throws CameraAccessException {
        h.h(this.f48266g, "Need to call openCaptureSession before using this API.");
        this.f48266g.c().abortCaptures();
    }

    @Override // p171n.H1
    public void c() {
        E();
    }

    @Override // p171n.H1
    public void close() {
        h.h(this.f48266g, "Need to call openCaptureSession before using this API.");
        this.f48261b.h(this);
        this.f48266g.c().close();
        l().execute(new Runnable() { // from class: n.L1
            @Override // java.lang.Runnable
            public final void run() {
                N1 n10 = this.f48252a;
                n10.A(n10);
            }
        });
    }

    @Override // n.H1.a
    public q d(int i10, List<k> list, H1.c cVar) {
        this.f48265f = cVar;
        return new q(i10, list, l(), new b());
    }

    @Override // p171n.H1
    public CameraDevice f() {
        h.g(this.f48266g);
        return this.f48266g.c().getDevice();
    }

    @Override // p171n.H1
    public int g(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        h.h(this.f48266g, "Need to call openCaptureSession before using this API.");
        return this.f48266g.b(captureRequest, l(), captureCallback);
    }

    @Override // n.H1.a
    public f<List<Surface>> h(final List<DeferrableSurface> list, long j10) {
        synchronized (this.f48260a) {
            try {
                if (this.f48272m) {
                    return n.n(new CancellationException("Opener is disabled"));
                }
                d dVarE = d.a(androidx.camera.core.impl.l.e(list, false, j10, l(), this.f48264e)).e(new A.a() { // from class: n.J1
                    @Override // A.a
                    public final f apply(Object obj) {
                        return N1.z(this.f48164a, list, (List) obj);
                    }
                }, l());
                this.f48269j = dVarE;
                return n.s(dVarE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // n.H1.a
    public f<Void> i(CameraDevice cameraDevice, final q qVar, final List<DeferrableSurface> list) {
        synchronized (this.f48260a) {
            try {
                if (this.f48272m) {
                    return n.n(new CancellationException("Opener is disabled"));
                }
                this.f48261b.k(this);
                final l lVarB = l.b(cameraDevice, this.f48262c);
                f<Void> fVarA = c.a(new c.InterfaceC0199c() { // from class: n.M1
                    @Override // androidx.concurrent.futures.c.InterfaceC0199c
                    public final Object a(c.a aVar) {
                        return N1.x(this.f48255a, list, lVarB, qVar, aVar);
                    }
                });
                this.f48267h = fVarA;
                n.j(fVarA, new a(), p326z.a.a());
                return n.s(this.f48267h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p171n.H1
    public int j(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        h.h(this.f48266g, "Need to call openCaptureSession before using this API.");
        return this.f48266g.a(list, l(), captureCallback);
    }

    @Override // p171n.H1
    public e k() {
        h.g(this.f48266g);
        return this.f48266g;
    }

    @Override // n.H1.a
    public Executor l() {
        return this.f48263d;
    }

    @Override // n.H1.c
    public void o(H1 h10) {
        Objects.requireNonNull(this.f48265f);
        this.f48265f.o(h10);
    }

    @Override // n.H1.c
    public void p(H1 h10) {
        Objects.requireNonNull(this.f48265f);
        this.f48265f.p(h10);
    }

    @Override // n.H1.c
    public void q(final H1 h10) {
        f<Void> fVar;
        synchronized (this.f48260a) {
            try {
                if (this.f48271l) {
                    fVar = null;
                } else {
                    this.f48271l = true;
                    h.h(this.f48267h, "Need to call openCaptureSession before using this API.");
                    fVar = this.f48267h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c();
        if (fVar != null) {
            fVar.i(new Runnable() { // from class: n.I1
                @Override // java.lang.Runnable
                public final void run() {
                    N1.w(this.f48155a, h10);
                }
            }, p326z.a.a());
        }
    }

    @Override // n.H1.c
    public void r(H1 h10) {
        Objects.requireNonNull(this.f48265f);
        c();
        this.f48261b.i(this);
        this.f48265f.r(h10);
    }

    @Override // n.H1.c
    public void s(H1 h10) {
        Objects.requireNonNull(this.f48265f);
        this.f48261b.j(this);
        this.f48265f.s(h10);
    }

    @Override // n.H1.a
    public boolean stop() {
        boolean z10;
        f<List<Surface>> fVar = null;
        try {
            synchronized (this.f48260a) {
                try {
                    if (!this.f48272m) {
                        f<List<Surface>> fVar2 = this.f48269j;
                        fVar = fVar2 != null ? fVar2 : null;
                        this.f48272m = true;
                    }
                    z10 = !D();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (fVar != null) {
                fVar.cancel(true);
            }
            return z10;
        } catch (Throwable th2) {
            if (fVar != null) {
                fVar.cancel(true);
            }
            throw th2;
        }
    }

    @Override // n.H1.c
    public void t(H1 h10) {
        Objects.requireNonNull(this.f48265f);
        this.f48265f.t(h10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // n.H1.c
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void A(final H1 h10) {
        f<Void> fVar;
        synchronized (this.f48260a) {
            try {
                if (this.f48273n) {
                    fVar = null;
                } else {
                    this.f48273n = true;
                    h.h(this.f48267h, "Need to call openCaptureSession before using this API.");
                    fVar = this.f48267h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (fVar != null) {
            fVar.i(new Runnable() { // from class: n.K1
                @Override // java.lang.Runnable
                public final void run() {
                    N1.y(this.f48170a, h10);
                }
            }, p326z.a.a());
        }
    }

    @Override // n.H1.c
    public void v(H1 h10, Surface surface) {
        Objects.requireNonNull(this.f48265f);
        this.f48265f.v(h10, surface);
    }

    @Override // p171n.H1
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
            N1 n10 = N1.this;
            n10.f48261b.i(n10);
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }

    @Override // p171n.H1
    public void e(int i10) {
    }
}
