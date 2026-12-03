package p066n;

import A.n;
import K.e;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.l;
import androidx.camera.core.impl.w;
import com.google.common.util.concurrent.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p062m0.h;
import p074p.g;
import p094t.j;
import p098u.G;
import p098u.O;
import p098u.X;
import p112x.AbstractC1447h;
import p112x.C1449j;
import p112x.e0;
import p112x.f0;
import p112x.q0;
import p112x.r;
import p112x.r0;

/* JADX INFO: compiled from: ProcessingCaptureSession.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1 implements InterfaceC1220b1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static List<DeferrableSurface> f18311p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f18312q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f18313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final S f18314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Executor f18315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f18316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1217a1 f18317e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private w f18319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private H0 f18320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private w f18321i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f18322j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d f18324l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f18327o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<DeferrableSurface> f18318f = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile List<i> f18323k = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private j f18325m = new j.a().d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private j f18326n = new j.a().d();

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    private static class b implements q0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<AbstractC1447h> f18329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private r f18331c;

        /* synthetic */ b(int i5, List list, a aVar) {
            this(i5, list);
        }

        @Override // x.q0.a
        public void a(int i5) {
            r aVar = this.f18331c;
            if (aVar == null) {
                aVar = new r.a();
            }
            Iterator<AbstractC1447h> it = this.f18329a.iterator();
            while (it.hasNext()) {
                it.next().b(this.f18330b, aVar);
            }
        }

        @Override // x.q0.a
        public void b(int i5) {
            Iterator<AbstractC1447h> it = this.f18329a.iterator();
            while (it.hasNext()) {
                it.next().c(this.f18330b, new C1449j(C1449j.a.ERROR));
            }
        }

        @Override // x.q0.a
        public void c(int i5, long j5) {
            Iterator<AbstractC1447h> it = this.f18329a.iterator();
            while (it.hasNext()) {
                it.next().e(this.f18330b);
            }
        }

        @Override // x.q0.a
        public void d(long j5, int i5, r rVar) {
            this.f18331c = rVar;
        }

        @Override // x.q0.a
        public void onCaptureProcessProgressed(int i5) {
            Iterator<AbstractC1447h> it = this.f18329a.iterator();
            while (it.hasNext()) {
                it.next().d(this.f18330b, i5);
            }
        }

        private b(int i5, List<AbstractC1447h> list) {
            this.f18331c = null;
            this.f18330b = i5;
            this.f18329a = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    enum c {
        UNINITIALIZED,
        SESSION_INITIALIZED,
        ON_CAPTURE_SESSION_STARTED,
        ON_CAPTURE_SESSION_ENDED,
        DE_INITIALIZED
    }

    C1(q0 q0Var, S s5, g gVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f18327o = 0;
        this.f18317e = new C1217a1(gVar, androidx.camera.camera2.internal.compat.quirk.b.b(CaptureSessionShouldUseMrirQuirk.class) != null);
        this.f18313a = q0Var;
        this.f18314b = s5;
        this.f18315c = executor;
        this.f18316d = scheduledExecutorService;
        this.f18322j = c.UNINITIALIZED;
        this.f18324l = new d();
        int i5 = f18312q;
        f18312q = i5 + 1;
        this.f18327o = i5;
        O.a("ProcessingCaptureSession", "New ProcessingCaptureSession (id=" + this.f18327o + ")");
    }

    public static /* synthetic */ Void j(C1 c5, Void r5) {
        c5.y(c5.f18317e);
        return null;
    }

    public static /* synthetic */ void l(C1 c5, DeferrableSurface deferrableSurface) {
        l.c(c5.f18318f);
        if (deferrableSurface != null) {
            deferrableSurface.e();
        }
    }

    public static /* synthetic */ f m(final C1 c5, w wVar, CameraDevice cameraDevice, H1.a aVar, List list) {
        e0 e0VarA;
        c5.getClass();
        O.a("ProcessingCaptureSession", "-- getSurfaces done, start init (id=" + c5.f18327o + ")");
        if (c5.f18322j == c.DE_INITIALIZED) {
            return n.n(new IllegalStateException("SessionProcessorCaptureSession is closed."));
        }
        final DeferrableSurface deferrableSurfaceF = null;
        if (list.contains(null)) {
            return n.n(new DeferrableSurface.SurfaceClosedException("Surface closed", wVar.o().get(list.indexOf(null))));
        }
        e0 e0VarA2 = null;
        e0 e0VarA3 = null;
        e0 e0VarA4 = null;
        for (int i5 = 0; i5 < wVar.o().size(); i5++) {
            DeferrableSurface deferrableSurface = wVar.o().get(i5);
            if (t(deferrableSurface) || u(deferrableSurface)) {
                e0VarA2 = e0.a((Surface) deferrableSurface.j().get(), deferrableSurface.h(), deferrableSurface.i());
            } else if (s(deferrableSurface)) {
                e0VarA3 = e0.a((Surface) deferrableSurface.j().get(), deferrableSurface.h(), deferrableSurface.i());
            } else if (r(deferrableSurface)) {
                e0VarA4 = e0.a((Surface) deferrableSurface.j().get(), deferrableSurface.h(), deferrableSurface.i());
            }
        }
        if (wVar.i() != null) {
            deferrableSurfaceF = wVar.i().f();
            e0VarA = e0.a((Surface) deferrableSurfaceF.j().get(), deferrableSurfaceF.h(), deferrableSurfaceF.i());
        } else {
            e0VarA = null;
        }
        c5.f18322j = c.SESSION_INITIALIZED;
        try {
            ArrayList arrayList = new ArrayList(c5.f18318f);
            if (deferrableSurfaceF != null) {
                arrayList.add(deferrableSurfaceF);
            }
            l.d(arrayList);
            O.l("ProcessingCaptureSession", "== initSession (id=" + c5.f18327o + ")");
            try {
                w wVarH = c5.f18313a.h(c5.f18314b, f0.a(e0VarA2, e0VarA3, e0VarA4, e0VarA));
                c5.f18321i = wVarH;
                wVarH.o().get(0).k().b(new Runnable() { // from class: n.A1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1.l(this.f18305a, deferrableSurfaceF);
                    }
                }, p122z.a.a());
                for (final DeferrableSurface deferrableSurface2 : c5.f18321i.o()) {
                    f18311p.add(deferrableSurface2);
                    deferrableSurface2.k().b(new Runnable() { // from class: n.B1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1.f18311p.remove(deferrableSurface2);
                        }
                    }, c5.f18315c);
                }
                w.h hVar = new w.h();
                hVar.b(wVar);
                hVar.d();
                hVar.b(c5.f18321i);
                h.b(hVar.f(), "Cannot transform the SessionConfig");
                f<Void> fVarI = c5.f18317e.i(hVar.c(), (CameraDevice) h.g(cameraDevice), aVar);
                n.j(fVarI, c5.new a(), c5.f18315c);
                return fVarI;
            } catch (Throwable th) {
                O.d("ProcessingCaptureSession", "initSession failed", th);
                l.c(c5.f18318f);
                if (deferrableSurfaceF != null) {
                    deferrableSurfaceF.e();
                }
                throw th;
            }
        } catch (DeferrableSurface.SurfaceClosedException e5) {
            return n.n(e5);
        }
    }

    public static /* synthetic */ void n(C1 c5) {
        c5.getClass();
        O.a("ProcessingCaptureSession", "== deInitSession (id=" + c5.f18327o + ")");
        c5.f18313a.c();
    }

    private static void o(List<i> list) {
        for (i iVar : list) {
            Iterator<AbstractC1447h> it = iVar.c().iterator();
            while (it.hasNext()) {
                it.next().a(iVar.f());
            }
        }
    }

    private static List<r0> p(List<DeferrableSurface> list) {
        ArrayList arrayList = new ArrayList();
        for (DeferrableSurface deferrableSurface : list) {
            h.b(deferrableSurface instanceof r0, "Surface must be SessionProcessorSurface");
            arrayList.add((r0) deferrableSurface);
        }
        return arrayList;
    }

    private static boolean q(i iVar) {
        for (DeferrableSurface deferrableSurface : iVar.i()) {
            if (t(deferrableSurface) || u(deferrableSurface)) {
                return true;
            }
        }
        return false;
    }

    private static boolean r(DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), androidx.camera.core.f.class);
    }

    private static boolean s(DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), G.class);
    }

    private static boolean t(DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), X.class);
    }

    private static boolean u(DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), e.class);
    }

    private boolean v(int i5) {
        return i5 == 2 || i5 == 4;
    }

    private void z(j jVar, j jVar2) {
        p061m.a.C0191a c0191a = new p061m.a.C0191a();
        c0191a.d(jVar);
        c0191a.d(jVar2);
        this.f18313a.j(c0191a.c());
    }

    @Override // p066n.InterfaceC1220b1
    public void a(List<i> list) {
        if (list.isEmpty()) {
            return;
        }
        O.a("ProcessingCaptureSession", "issueCaptureRequests (id=" + this.f18327o + ") + state =" + this.f18322j);
        int iOrdinal = this.f18322j.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            if (this.f18323k == null) {
                this.f18323k = list;
                return;
            } else {
                o(list);
                O.a("ProcessingCaptureSession", "cancel the request because are pending un-submitted request");
                return;
            }
        }
        if (iOrdinal == 2) {
            for (i iVar : list) {
                if (v(iVar.k())) {
                    w(iVar);
                } else {
                    x(iVar);
                }
            }
            return;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            O.a("ProcessingCaptureSession", "Run issueCaptureRequests in wrong state, state = " + this.f18322j);
            o(list);
        }
    }

    @Override // p066n.InterfaceC1220b1
    public boolean b() {
        return this.f18317e.b();
    }

    @Override // p066n.InterfaceC1220b1
    public void c() {
        O.a("ProcessingCaptureSession", "cancelIssuedCaptureRequests (id=" + this.f18327o + ")");
        if (this.f18323k != null) {
            for (i iVar : this.f18323k) {
                Iterator<AbstractC1447h> it = iVar.c().iterator();
                while (it.hasNext()) {
                    it.next().a(iVar.f());
                }
            }
            this.f18323k = null;
        }
    }

    @Override // p066n.InterfaceC1220b1
    public void close() {
        O.a("ProcessingCaptureSession", "close (id=" + this.f18327o + ") state=" + this.f18322j);
        if (this.f18322j == c.ON_CAPTURE_SESSION_STARTED) {
            O.a("ProcessingCaptureSession", "== onCaptureSessionEnd (id = " + this.f18327o + ")");
            this.f18313a.b();
            H0 h5 = this.f18320h;
            if (h5 != null) {
                h5.g();
            }
            this.f18322j = c.ON_CAPTURE_SESSION_ENDED;
        }
        this.f18317e.close();
    }

    @Override // p066n.InterfaceC1220b1
    public f<Void> d(boolean z4) {
        O.a("ProcessingCaptureSession", "release (id=" + this.f18327o + ") mProcessorState=" + this.f18322j);
        f<Void> fVarD = this.f18317e.d(z4);
        int iOrdinal = this.f18322j.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            fVarD.b(new Runnable() { // from class: n.x1
                @Override // java.lang.Runnable
                public final void run() {
                    C1.n(this.f18906a);
                }
            }, p122z.a.a());
        }
        this.f18322j = c.DE_INITIALIZED;
        return fVarD;
    }

    @Override // p066n.InterfaceC1220b1
    public List<i> e() {
        return this.f18323k != null ? this.f18323k : Collections.EMPTY_LIST;
    }

    @Override // p066n.InterfaceC1220b1
    public w f() {
        return this.f18319g;
    }

    @Override // p066n.InterfaceC1220b1
    public void g(w wVar) {
        O.a("ProcessingCaptureSession", "setSessionConfig (id=" + this.f18327o + ")");
        this.f18319g = wVar;
        if (wVar == null) {
            return;
        }
        H0 h5 = this.f18320h;
        if (h5 != null) {
            h5.k(wVar);
        }
        if (this.f18322j == c.ON_CAPTURE_SESSION_STARTED) {
            j jVarD = j.a.e(wVar.f()).d();
            this.f18325m = jVarD;
            z(jVarD, this.f18326n);
            if (q(wVar.k())) {
                this.f18313a.e(wVar.k().j(), this.f18324l);
            } else {
                this.f18313a.a();
            }
        }
    }

    @Override // p066n.InterfaceC1220b1
    public f<Void> i(final w wVar, final CameraDevice cameraDevice, final H1.a aVar) {
        h.b(this.f18322j == c.UNINITIALIZED, "Invalid state state:" + this.f18322j);
        h.b(wVar.o().isEmpty() ^ true, "SessionConfig contains no surfaces");
        O.a("ProcessingCaptureSession", "open (id=" + this.f18327o + ")");
        List<DeferrableSurface> listO = wVar.o();
        this.f18318f = listO;
        return A.d.a(l.e(listO, false, 5000L, this.f18315c, this.f18316d)).f(new A.a() { // from class: n.y1
            @Override // A.a
            public final f apply(Object obj) {
                return C1.m(this.f18914a, wVar, cameraDevice, aVar, (List) obj);
            }
        }, this.f18315c).e(new p051k.a() { // from class: n.z1
            @Override // p051k.a
            public final Object apply(Object obj) {
                return C1.j(this.f18921a, (Void) obj);
            }
        }, this.f18315c);
    }

    void w(i iVar) {
        j.a aVarE = j.a.e(iVar.g());
        k kVarG = iVar.g();
        k.a<Integer> aVar = i.f7469i;
        if (kVarG.b(aVar)) {
            aVarE.f(CaptureRequest.JPEG_ORIENTATION, (Integer) iVar.g().a(aVar));
        }
        k kVarG2 = iVar.g();
        k.a<Integer> aVar2 = i.f7470j;
        if (kVarG2.b(aVar2)) {
            aVarE.f(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) iVar.g().a(aVar2)).byteValue()));
        }
        j jVarD = aVarE.d();
        this.f18326n = jVarD;
        z(this.f18325m, jVarD);
        this.f18313a.i(iVar.m(), iVar.j(), new b(iVar.f(), iVar.c(), null));
    }

    void x(i iVar) {
        O.a("ProcessingCaptureSession", "issueTriggerRequest");
        j jVarD = j.a.e(iVar.g()).d();
        Iterator<k.a<?>> it = jVarD.e().iterator();
        while (it.hasNext()) {
            CaptureRequest.Key key = (CaptureRequest.Key) it.next().d();
            if (key.equals(CaptureRequest.CONTROL_AF_TRIGGER) || key.equals(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER)) {
                this.f18313a.k(jVarD, iVar.j(), new b(iVar.f(), iVar.c(), null));
                return;
            }
        }
        o(Arrays.asList(iVar));
    }

    void y(C1217a1 c1217a1) {
        if (this.f18322j != c.SESSION_INITIALIZED) {
            return;
        }
        this.f18320h = new H0(c1217a1, p(this.f18321i.o()));
        O.a("ProcessingCaptureSession", "== onCaptureSessinStarted (id = " + this.f18327o + ")");
        this.f18313a.f(this.f18320h);
        this.f18322j = c.ON_CAPTURE_SESSION_STARTED;
        w wVar = this.f18319g;
        if (wVar != null) {
            g(wVar);
        }
        if (this.f18323k != null) {
            a(this.f18323k);
            this.f18323k = null;
        }
    }

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    class a implements A.c<Void> {
        a() {
        }

        @Override // A.c
        public void a(Throwable th) {
            O.d("ProcessingCaptureSession", "open session failed ", th);
            C1.this.close();
            C1.this.d(false);
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
        }
    }

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    private static class d implements q0.a {
        d() {
        }

        @Override // x.q0.a
        public void a(int i5) {
        }

        @Override // x.q0.a
        public void b(int i5) {
        }

        @Override // x.q0.a
        public void e(int i5) {
        }

        @Override // x.q0.a
        public void onCaptureSequenceAborted(int i5) {
        }

        @Override // x.q0.a
        public void c(int i5, long j5) {
        }

        @Override // x.q0.a
        public void d(long j5, int i5, r rVar) {
        }
    }

    @Override // p066n.InterfaceC1220b1
    public void h(Map<DeferrableSurface, Long> map) {
    }
}
