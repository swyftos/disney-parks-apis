package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.f;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import androidx.camera.core.n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import p261u.C5151x;
import p261u.o0;
import p300x.InterfaceC5676y;
import p300x.InterfaceC5677z;
import p300x.T;

/* JADX INFO: compiled from: ImageAnalysis.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f extends o0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d f16681w = new d();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Boolean f16682x = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final i f16683q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f16684r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f16685s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    w.b f16686t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private DeferrableSurface f16687u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private w.c f16688v;

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public interface a {
        default Size a() {
            return null;
        }

        void b(n nVar);
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public static final class c implements D.a<f, androidx.camera.core.impl.n, c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.core.impl.s f16689a;

        public c() {
            this(androidx.camera.core.impl.s.b0());
        }

        static c d(androidx.camera.core.impl.k kVar) {
            return new c(androidx.camera.core.impl.s.c0(kVar));
        }

        @Override // p261u.InterfaceC5152y
        public androidx.camera.core.impl.r a() {
            return this.f16689a;
        }

        public f c() {
            androidx.camera.core.impl.n nVarB = b();
            androidx.camera.core.impl.q.w(nVarB);
            return new f(nVarB);
        }

        @Override // androidx.camera.core.impl.D.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public androidx.camera.core.impl.n b() {
            return new androidx.camera.core.impl.n(t.a0(this.f16689a));
        }

        public c f(int i10) {
            a().r(androidx.camera.core.impl.n.f16849J, Integer.valueOf(i10));
            return this;
        }

        public c g(E.b bVar) {
            a().r(D.f16745F, bVar);
            return this;
        }

        public c h(Size size) {
            a().r(androidx.camera.core.impl.q.f16877s, size);
            return this;
        }

        public c i(C5151x c5151x) {
            if (!Objects.equals(C5151x.f54835d, c5151x)) {
                throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
            }
            a().r(androidx.camera.core.impl.p.f16871m, c5151x);
            return this;
        }

        public c j(int i10) {
            a().r(androidx.camera.core.impl.n.f16852M, Integer.valueOf(i10));
            return this;
        }

        public c k(J.c cVar) {
            a().r(androidx.camera.core.impl.q.f16880v, cVar);
            return this;
        }

        public c l(int i10) {
            a().r(D.f16741B, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        public c m(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            a().r(androidx.camera.core.impl.q.f16872n, Integer.valueOf(i10));
            return this;
        }

        public c n(Class<f> cls) {
            a().r(B.k.f429c, cls);
            if (a().g(B.k.f428b, null) == null) {
                o(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public c o(String str) {
            a().r(B.k.f428b, str);
            return this;
        }

        private c(androidx.camera.core.impl.s sVar) {
            this.f16689a = sVar;
            Class cls = (Class) sVar.g(B.k.f429c, null);
            if (cls == null || cls.equals(f.class)) {
                g(E.b.IMAGE_ANALYSIS);
                n(f.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Size f16690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final C5151x f16691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final J.c f16692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final androidx.camera.core.impl.n f16693d;

        static {
            Size size = new Size(640, 480);
            f16690a = size;
            C5151x c5151x = C5151x.f54835d;
            f16691b = c5151x;
            J.c cVarA = new J.c.a().d(J.a.f3074c).f(new J.d(F.c.f1969c, 1)).a();
            f16692c = cVarA;
            f16693d = new c().h(size).l(1).m(0).k(cVarA).i(c5151x).b();
        }

        public androidx.camera.core.impl.n a() {
            return f16693d;
        }
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    f(androidx.camera.core.impl.n nVar) {
        super(nVar);
        this.f16684r = new Object();
        if (((androidx.camera.core.impl.n) j()).Y(0) == 1) {
            this.f16683q = new j();
        } else {
            this.f16683q = new k(nVar.V(p326z.a.b()));
        }
        this.f16683q.r(h0());
        this.f16683q.s(j0());
    }

    public static /* synthetic */ void Y(f fVar, w wVar, w.g gVar) {
        if (fVar.g() == null) {
            return;
        }
        fVar.c0();
        fVar.f16683q.g();
        w.b bVarD0 = fVar.d0(fVar.i(), (androidx.camera.core.impl.n) fVar.j(), (x) p146l0.h.g(fVar.e()));
        fVar.f16686t = bVarD0;
        fVar.V(List.of(bVarD0.o()));
        fVar.G();
    }

    public static /* synthetic */ void Z(q qVar, q qVar2) {
        qVar.m();
        if (qVar2 != null) {
            qVar2.m();
        }
    }

    public static /* synthetic */ List b0(Size size, List list, int i10) {
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.contains(size)) {
            arrayList.remove(size);
            arrayList.add(0, size);
        }
        return arrayList;
    }

    private boolean i0(InterfaceC5677z interfaceC5677z) {
        return j0() && q(interfaceC5677z) % 180 != 0;
    }

    private void l0() {
        InterfaceC5677z interfaceC5677zG = g();
        if (interfaceC5677zG != null) {
            this.f16683q.u(q(interfaceC5677zG));
        }
    }

    @Override // p261u.o0
    public void I() {
        this.f16683q.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p261u.o0
    protected D<?> K(InterfaceC5676y interfaceC5676y, D.a<?, ?, ?> aVar) {
        final Size sizeA;
        Boolean boolG0 = g0();
        boolean zA = interfaceC5676y.f().a(OnePixelShiftQuirk.class);
        i iVar = this.f16683q;
        if (boolG0 != null) {
            zA = boolG0.booleanValue();
        }
        iVar.q(zA);
        synchronized (this.f16684r) {
            try {
                a aVar2 = this.f16685s;
                sizeA = aVar2 != null ? aVar2.a() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sizeA == null) {
            return aVar.b();
        }
        if (interfaceC5676y.k(((Integer) aVar.a().g(androidx.camera.core.impl.q.f16873o, 0)).intValue()) % 180 == 90) {
            sizeA = new Size(sizeA.getHeight(), sizeA.getWidth());
        }
        D dB = aVar.b();
        androidx.camera.core.impl.k.a<Size> aVar3 = androidx.camera.core.impl.q.f16876r;
        if (!dB.b(aVar3)) {
            aVar.a().r(aVar3, sizeA);
        }
        D dB2 = aVar.b();
        androidx.camera.core.impl.k.a aVar4 = androidx.camera.core.impl.q.f16880v;
        if (dB2.b(aVar4)) {
            J.c cVar = (J.c) c().g(aVar4, null);
            J.c.a aVar5 = cVar == null ? new J.c.a() : J.c.a.b(cVar);
            if (cVar == null || cVar.d() == null) {
                aVar5.f(new J.d(sizeA, 1));
            }
            if (cVar == null) {
                aVar5.e(new J.b() { // from class: u.C
                    @Override // J.b
                    public final List a(List list, int i10) {
                        return f.b0(sizeA, list, i10);
                    }
                });
            }
            aVar.a().r(aVar4, aVar5.a());
        }
        return aVar.b();
    }

    @Override // p261u.o0
    protected x N(androidx.camera.core.impl.k kVar) {
        this.f16686t.g(kVar);
        V(List.of(this.f16686t.o()));
        return e().g().d(kVar).a();
    }

    @Override // p261u.o0
    protected x O(x xVar, x xVar2) {
        w.b bVarD0 = d0(i(), (androidx.camera.core.impl.n) j(), xVar);
        this.f16686t = bVarD0;
        V(List.of(bVarD0.o()));
        return xVar;
    }

    @Override // p261u.o0
    public void P() {
        c0();
        this.f16683q.j();
    }

    @Override // p261u.o0
    public void S(Matrix matrix) {
        super.S(matrix);
        this.f16683q.v(matrix);
    }

    @Override // p261u.o0
    public void T(Rect rect) {
        super.T(rect);
        this.f16683q.w(rect);
    }

    void c0() {
        p313y.p.a();
        w.c cVar = this.f16688v;
        if (cVar != null) {
            cVar.b();
            this.f16688v = null;
        }
        DeferrableSurface deferrableSurface = this.f16687u;
        if (deferrableSurface != null) {
            deferrableSurface.d();
            this.f16687u = null;
        }
    }

    w.b d0(String str, androidx.camera.core.impl.n nVar, x xVar) {
        p313y.p.a();
        Size sizeE = xVar.e();
        Executor executor = (Executor) p146l0.h.g(nVar.V(p326z.a.b()));
        boolean z10 = true;
        int iF0 = e0() == 1 ? f0() : 4;
        final q qVar = nVar.a0() != null ? new q(nVar.a0().a(sizeE.getWidth(), sizeE.getHeight(), m(), iF0, 0L)) : new q(o.a(sizeE.getWidth(), sizeE.getHeight(), m(), iF0));
        boolean zI0 = g() != null ? i0(g()) : false;
        int height = zI0 ? sizeE.getHeight() : sizeE.getWidth();
        int width = zI0 ? sizeE.getWidth() : sizeE.getHeight();
        int i10 = h0() == 2 ? 1 : 35;
        boolean z11 = m() == 35 && h0() == 2;
        if (m() != 35 || ((g() == null || q(g()) == 0) && !Boolean.TRUE.equals(g0()))) {
            z10 = false;
        }
        final q qVar2 = (z11 || z10) ? new q(o.a(height, width, i10, qVar.h())) : null;
        if (qVar2 != null) {
            this.f16683q.t(qVar2);
        }
        l0();
        qVar.f(this.f16683q, executor);
        w.b bVarP = w.b.p(nVar, xVar.e());
        if (xVar.d() != null) {
            bVarP.g(xVar.d());
        }
        DeferrableSurface deferrableSurface = this.f16687u;
        if (deferrableSurface != null) {
            deferrableSurface.d();
        }
        T t10 = new T(qVar.a(), sizeE, m());
        this.f16687u = t10;
        t10.k().i(new Runnable() { // from class: u.z
            @Override // java.lang.Runnable
            public final void run() {
                f.Z(qVar, qVar2);
            }
        }, p326z.a.d());
        bVarP.r(xVar.c());
        bVarP.m(this.f16687u, xVar.b(), null, -1);
        w.c cVar = this.f16688v;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: u.A
            @Override // androidx.camera.core.impl.w.d
            public final void a(w wVar, w.g gVar) {
                f.Y(this.f54585a, wVar, gVar);
            }
        });
        this.f16688v = cVar2;
        bVarP.q(cVar2);
        return bVarP;
    }

    public int e0() {
        return ((androidx.camera.core.impl.n) j()).Y(0);
    }

    public int f0() {
        return ((androidx.camera.core.impl.n) j()).Z(6);
    }

    public Boolean g0() {
        return ((androidx.camera.core.impl.n) j()).b0(f16682x);
    }

    public int h0() {
        return ((androidx.camera.core.impl.n) j()).c0(1);
    }

    public boolean j0() {
        return ((androidx.camera.core.impl.n) j()).d0(Boolean.FALSE).booleanValue();
    }

    @Override // p261u.o0
    public D<?> k(boolean z10, E e10) {
        d dVar = f16681w;
        androidx.camera.core.impl.k kVarA = e10.a(dVar.a().P(), 1);
        if (z10) {
            kVarA = androidx.camera.core.impl.k.Q(kVarA, dVar.a());
        }
        if (kVarA == null) {
            return null;
        }
        return z(kVarA).b();
    }

    public void k0(Executor executor, final a aVar) {
        synchronized (this.f16684r) {
            try {
                this.f16683q.p(executor, new a() { // from class: u.B
                    @Override // androidx.camera.core.f.a
                    public final void b(n nVar) {
                        aVar.b(nVar);
                    }
                });
                if (this.f16685s == null) {
                    E();
                }
                this.f16685s = aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "ImageAnalysis:" + o();
    }

    @Override // p261u.o0
    public D.a<?, ?, ?> z(androidx.camera.core.impl.k kVar) {
        return c.d(kVar);
    }
}
