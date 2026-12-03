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
import p098u.C1402x;
import p098u.o0;
import p112x.InterfaceC1463y;
import p112x.InterfaceC1464z;
import p112x.T;

/* JADX INFO: compiled from: ImageAnalysis.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f extends o0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d f7329w = new d();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Boolean f7330x = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final i f7331q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f7332r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f7333s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    w.b f7334t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private DeferrableSurface f7335u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private w.c f7336v;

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
        private final androidx.camera.core.impl.s f7337a;

        public c() {
            this(androidx.camera.core.impl.s.b0());
        }

        static c d(androidx.camera.core.impl.k kVar) {
            return new c(androidx.camera.core.impl.s.c0(kVar));
        }

        @Override // p098u.InterfaceC1403y
        public androidx.camera.core.impl.r a() {
            return this.f7337a;
        }

        public f c() {
            androidx.camera.core.impl.n nVarB = b();
            androidx.camera.core.impl.q.w(nVarB);
            return new f(nVarB);
        }

        @Override // androidx.camera.core.impl.D.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public androidx.camera.core.impl.n b() {
            return new androidx.camera.core.impl.n(t.a0(this.f7337a));
        }

        public c f(int i5) {
            a().r(androidx.camera.core.impl.n.f7497J, Integer.valueOf(i5));
            return this;
        }

        public c g(E.b bVar) {
            a().r(D.f7393F, bVar);
            return this;
        }

        public c h(Size size) {
            a().r(androidx.camera.core.impl.q.f7525s, size);
            return this;
        }

        public c i(C1402x c1402x) {
            if (!Objects.equals(C1402x.f20154d, c1402x)) {
                throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
            }
            a().r(androidx.camera.core.impl.p.f7519m, c1402x);
            return this;
        }

        public c j(int i5) {
            a().r(androidx.camera.core.impl.n.f7500M, Integer.valueOf(i5));
            return this;
        }

        public c k(J.c cVar) {
            a().r(androidx.camera.core.impl.q.f7528v, cVar);
            return this;
        }

        public c l(int i5) {
            a().r(D.f7389B, Integer.valueOf(i5));
            return this;
        }

        @Deprecated
        public c m(int i5) {
            if (i5 == -1) {
                i5 = 0;
            }
            a().r(androidx.camera.core.impl.q.f7520n, Integer.valueOf(i5));
            return this;
        }

        public c n(Class<f> cls) {
            a().r(B.k.f155c, cls);
            if (a().g(B.k.f154b, null) == null) {
                o(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public c o(String str) {
            a().r(B.k.f154b, str);
            return this;
        }

        private c(androidx.camera.core.impl.s sVar) {
            this.f7337a = sVar;
            Class cls = (Class) sVar.g(B.k.f155c, null);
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
        private static final Size f7338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final C1402x f7339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final J.c f7340c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final androidx.camera.core.impl.n f7341d;

        static {
            Size size = new Size(640, 480);
            f7338a = size;
            C1402x c1402x = C1402x.f20154d;
            f7339b = c1402x;
            J.c cVarA = new J.c.a().d(J.a.f1346c).f(new J.d(F.c.f868c, 1)).a();
            f7340c = cVarA;
            f7341d = new c().h(size).l(1).m(0).k(cVarA).i(c1402x).b();
        }

        public androidx.camera.core.impl.n a() {
            return f7341d;
        }
    }

    /* JADX INFO: compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    f(androidx.camera.core.impl.n nVar) {
        super(nVar);
        this.f7332r = new Object();
        if (((androidx.camera.core.impl.n) j()).Y(0) == 1) {
            this.f7331q = new j();
        } else {
            this.f7331q = new k(nVar.V(p122z.a.b()));
        }
        this.f7331q.r(h0());
        this.f7331q.s(j0());
    }

    public static /* synthetic */ void Y(f fVar, w wVar, w.g gVar) {
        if (fVar.g() == null) {
            return;
        }
        fVar.c0();
        fVar.f7331q.g();
        w.b bVarD0 = fVar.d0(fVar.i(), (androidx.camera.core.impl.n) fVar.j(), (x) p062m0.h.g(fVar.e()));
        fVar.f7334t = bVarD0;
        fVar.V(List.of(bVarD0.o()));
        fVar.G();
    }

    public static /* synthetic */ void Z(q qVar, q qVar2) {
        qVar.m();
        if (qVar2 != null) {
            qVar2.m();
        }
    }

    public static /* synthetic */ List b0(Size size, List list, int i5) {
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.contains(size)) {
            arrayList.remove(size);
            arrayList.add(0, size);
        }
        return arrayList;
    }

    private boolean i0(InterfaceC1464z interfaceC1464z) {
        return j0() && q(interfaceC1464z) % 180 != 0;
    }

    private void l0() {
        InterfaceC1464z interfaceC1464zG = g();
        if (interfaceC1464zG != null) {
            this.f7331q.u(q(interfaceC1464zG));
        }
    }

    @Override // p098u.o0
    public void I() {
        this.f7331q.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p098u.o0
    protected D<?> K(InterfaceC1463y interfaceC1463y, D.a<?, ?, ?> aVar) {
        final Size sizeA;
        Boolean boolG0 = g0();
        boolean zA = interfaceC1463y.f().a(OnePixelShiftQuirk.class);
        i iVar = this.f7331q;
        if (boolG0 != null) {
            zA = boolG0.booleanValue();
        }
        iVar.q(zA);
        synchronized (this.f7332r) {
            try {
                a aVar2 = this.f7333s;
                sizeA = aVar2 != null ? aVar2.a() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sizeA == null) {
            return aVar.b();
        }
        if (interfaceC1463y.k(((Integer) aVar.a().g(androidx.camera.core.impl.q.f7521o, 0)).intValue()) % 180 == 90) {
            sizeA = new Size(sizeA.getHeight(), sizeA.getWidth());
        }
        D dB = aVar.b();
        androidx.camera.core.impl.k.a<Size> aVar3 = androidx.camera.core.impl.q.f7524r;
        if (!dB.b(aVar3)) {
            aVar.a().r(aVar3, sizeA);
        }
        D dB2 = aVar.b();
        androidx.camera.core.impl.k.a aVar4 = androidx.camera.core.impl.q.f7528v;
        if (dB2.b(aVar4)) {
            J.c cVar = (J.c) c().g(aVar4, null);
            J.c.a aVar5 = cVar == null ? new J.c.a() : J.c.a.b(cVar);
            if (cVar == null || cVar.d() == null) {
                aVar5.f(new J.d(sizeA, 1));
            }
            if (cVar == null) {
                aVar5.e(new J.b() { // from class: u.C
                    @Override // J.b
                    public final List a(List list, int i5) {
                        return f.b0(sizeA, list, i5);
                    }
                });
            }
            aVar.a().r(aVar4, aVar5.a());
        }
        return aVar.b();
    }

    @Override // p098u.o0
    protected x N(androidx.camera.core.impl.k kVar) {
        this.f7334t.g(kVar);
        V(List.of(this.f7334t.o()));
        return e().g().d(kVar).a();
    }

    @Override // p098u.o0
    protected x O(x xVar, x xVar2) {
        w.b bVarD0 = d0(i(), (androidx.camera.core.impl.n) j(), xVar);
        this.f7334t = bVarD0;
        V(List.of(bVarD0.o()));
        return xVar;
    }

    @Override // p098u.o0
    public void P() {
        c0();
        this.f7331q.j();
    }

    @Override // p098u.o0
    public void S(Matrix matrix) {
        super.S(matrix);
        this.f7331q.v(matrix);
    }

    @Override // p098u.o0
    public void T(Rect rect) {
        super.T(rect);
        this.f7331q.w(rect);
    }

    void c0() {
        p117y.p.a();
        w.c cVar = this.f7336v;
        if (cVar != null) {
            cVar.b();
            this.f7336v = null;
        }
        DeferrableSurface deferrableSurface = this.f7335u;
        if (deferrableSurface != null) {
            deferrableSurface.d();
            this.f7335u = null;
        }
    }

    w.b d0(String str, androidx.camera.core.impl.n nVar, x xVar) {
        p117y.p.a();
        Size sizeE = xVar.e();
        Executor executor = (Executor) p062m0.h.g(nVar.V(p122z.a.b()));
        boolean z4 = true;
        int iF0 = e0() == 1 ? f0() : 4;
        final q qVar = nVar.a0() != null ? new q(nVar.a0().a(sizeE.getWidth(), sizeE.getHeight(), m(), iF0, 0L)) : new q(o.a(sizeE.getWidth(), sizeE.getHeight(), m(), iF0));
        boolean zI0 = g() != null ? i0(g()) : false;
        int height = zI0 ? sizeE.getHeight() : sizeE.getWidth();
        int width = zI0 ? sizeE.getWidth() : sizeE.getHeight();
        int i5 = h0() == 2 ? 1 : 35;
        boolean z5 = m() == 35 && h0() == 2;
        if (m() != 35 || ((g() == null || q(g()) == 0) && !Boolean.TRUE.equals(g0()))) {
            z4 = false;
        }
        final q qVar2 = (z5 || z4) ? new q(o.a(height, width, i5, qVar.h())) : null;
        if (qVar2 != null) {
            this.f7331q.t(qVar2);
        }
        l0();
        qVar.f(this.f7331q, executor);
        w.b bVarP = w.b.p(nVar, xVar.e());
        if (xVar.d() != null) {
            bVarP.g(xVar.d());
        }
        DeferrableSurface deferrableSurface = this.f7335u;
        if (deferrableSurface != null) {
            deferrableSurface.d();
        }
        T t5 = new T(qVar.a(), sizeE, m());
        this.f7335u = t5;
        t5.k().b(new Runnable() { // from class: u.z
            @Override // java.lang.Runnable
            public final void run() {
                f.Z(qVar, qVar2);
            }
        }, p122z.a.d());
        bVarP.r(xVar.c());
        bVarP.m(this.f7335u, xVar.b(), null, -1);
        w.c cVar = this.f7336v;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: u.A
            @Override // androidx.camera.core.impl.w.d
            public final void a(w wVar, w.g gVar) {
                f.Y(this.f19904a, wVar, gVar);
            }
        });
        this.f7336v = cVar2;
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
        return ((androidx.camera.core.impl.n) j()).b0(f7330x);
    }

    public int h0() {
        return ((androidx.camera.core.impl.n) j()).c0(1);
    }

    public boolean j0() {
        return ((androidx.camera.core.impl.n) j()).d0(Boolean.FALSE).booleanValue();
    }

    @Override // p098u.o0
    public D<?> k(boolean z4, E e5) {
        d dVar = f7329w;
        androidx.camera.core.impl.k kVarA = e5.a(dVar.a().P(), 1);
        if (z4) {
            kVarA = androidx.camera.core.impl.k.Q(kVarA, dVar.a());
        }
        if (kVarA == null) {
            return null;
        }
        return z(kVarA).b();
    }

    public void k0(Executor executor, final a aVar) {
        synchronized (this.f7332r) {
            try {
                this.f7331q.p(executor, new a() { // from class: u.B
                    @Override // androidx.camera.core.f.a
                    public final void b(n nVar) {
                        aVar.b(nVar);
                    }
                });
                if (this.f7333s == null) {
                    E();
                }
                this.f7333s = aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "ImageAnalysis:" + o();
    }

    @Override // p098u.o0
    public D.a<?, ?, ?> z(androidx.camera.core.impl.k kVar) {
        return c.d(kVar);
    }
}
