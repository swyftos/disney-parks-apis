package p098u;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import androidx.camera.core.n;
import java.io.File;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p108w.C1428y;
import p108w.InterfaceC1427x;
import p108w.Z;
import p112x.InterfaceC1463y;
import p112x.InterfaceC1464z;
import p112x.S;
import p112x.q0;

/* JADX INFO: compiled from: ImageCapture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class G extends o0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final c f19908C = new c();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    static final E.b f19909D = new E.b();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private w.c f19910A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final InterfaceC1427x f19911B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final S.a f19912q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f19913r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AtomicReference<Integer> f19914s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f19915t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f19916u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Rational f19917v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private B.h f19918w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    w.b f19919x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C1428y f19920y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Z f19921z;

    /* JADX INFO: compiled from: ImageCapture.java */
    class a implements InterfaceC1427x {
        a() {
        }

        @Override // p108w.InterfaceC1427x
        public com.google.common.util.concurrent.f<Void> a(List<androidx.camera.core.impl.i> list) {
            return G.this.t0(list);
        }

        @Override // p108w.InterfaceC1427x
        public void b() {
            G.this.p0();
        }

        @Override // p108w.InterfaceC1427x
        public void c() {
            G.this.v0();
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class b implements D.a<G, o, b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f19923a;

        public b() {
            this(s.b0());
        }

        public static b d(k kVar) {
            return new b(s.c0(kVar));
        }

        @Override // p098u.InterfaceC1403y
        public r a() {
            return this.f19923a;
        }

        public G c() {
            Integer num = (Integer) a().g(o.f7507M, null);
            if (num != null) {
                a().r(p.f7518l, num);
            } else if (G.n0(a())) {
                a().r(p.f7518l, 4101);
                a().r(p.f7519m, C1402x.f20153c);
            } else {
                a().r(p.f7518l, 256);
            }
            o oVarB = b();
            q.w(oVarB);
            G g5 = new G(oVarB);
            Size size = (Size) a().g(q.f7524r, null);
            if (size != null) {
                g5.q0(new Rational(size.getWidth(), size.getHeight()));
            }
            p062m0.h.h((Executor) a().g(B.f.f138a, p122z.a.c()), "The IO executor can't be null");
            r rVarA = a();
            k.a<Integer> aVar = o.f7505K;
            if (rVarA.b(aVar)) {
                Integer num2 = (Integer) a().a(aVar);
                if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
                }
                if (num2.intValue() == 3 && a().g(o.f7514T, null) == null) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set to FLASH_MODE_SCREEN without setting ScreenFlash");
                }
            }
            return g5;
        }

        @Override // androidx.camera.core.impl.D.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public o b() {
            return new o(t.a0(this.f19923a));
        }

        public b f(E.b bVar) {
            a().r(D.f7393F, bVar);
            return this;
        }

        public b g(C1402x c1402x) {
            a().r(p.f7519m, c1402x);
            return this;
        }

        public b h(int i5) {
            a().r(o.f7508N, Integer.valueOf(i5));
            return this;
        }

        public b i(J.c cVar) {
            a().r(q.f7528v, cVar);
            return this;
        }

        public b j(int i5) {
            a().r(D.f7389B, Integer.valueOf(i5));
            return this;
        }

        @Deprecated
        public b k(int i5) {
            if (i5 == -1) {
                i5 = 0;
            }
            a().r(q.f7520n, Integer.valueOf(i5));
            return this;
        }

        public b l(Class<G> cls) {
            a().r(B.k.f155c, cls);
            if (a().g(B.k.f154b, null) == null) {
                m(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public b m(String str) {
            a().r(B.k.f154b, str);
            return this;
        }

        private b(s sVar) {
            this.f19923a = sVar;
            Class cls = (Class) sVar.g(B.k.f155c, null);
            if (cls == null || cls.equals(G.class)) {
                f(E.b.IMAGE_CAPTURE);
                l(G.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final J.c f19924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final o f19925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final C1402x f19926c;

        static {
            J.c cVarA = new J.c.a().d(J.a.f1346c).f(J.d.f1358c).a();
            f19924a = cVarA;
            C1402x c1402x = C1402x.f20154d;
            f19926c = c1402x;
            f19925b = new b().j(4).k(0).i(cVarA).h(0).g(c1402x).b();
        }

        public o a() {
            return f19925b;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class d {
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static abstract class e {
        public abstract void a(int i5);

        public abstract void b();

        public abstract void c(n nVar);

        public abstract void d(ImageCaptureException imageCaptureException);

        public abstract void e(Bitmap bitmap);
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class g {
        public ContentResolver a() {
            throw null;
        }

        public ContentValues b() {
            throw null;
        }

        public File c() {
            throw null;
        }

        public d d() {
            throw null;
        }

        public OutputStream e() {
            throw null;
        }

        public Uri f() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f19927a;

        public h(Uri uri) {
            this.f19927a = uri;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface i {
        void a(long j5, j jVar);

        void clear();
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface j {
        void a();
    }

    G(o oVar) {
        super(oVar);
        this.f19912q = new S.a() { // from class: u.E
            @Override // x.S.a
            public final void a(S s5) {
                G.Z(s5);
            }
        };
        this.f19914s = new AtomicReference<>(null);
        this.f19916u = -1;
        this.f19917v = null;
        this.f19911B = new a();
        o oVar2 = (o) j();
        if (oVar2.b(o.f7504J)) {
            this.f19913r = oVar2.Z();
        } else {
            this.f19913r = 1;
        }
        this.f19915t = oVar2.b0(0);
        this.f19918w = B.h.g(oVar2.e0());
    }

    public static /* synthetic */ Void Y(List list) {
        return null;
    }

    public static /* synthetic */ void Z(S s5) {
        try {
            n nVarC = s5.c();
            try {
                Log.d("ImageCapture", "Discarding ImageProxy which was inadvertently acquired: " + nVarC);
                if (nVarC != null) {
                    nVarC.close();
                }
            } catch (Throwable th) {
                if (nVarC != null) {
                    try {
                        nVarC.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IllegalStateException e5) {
            Log.e("ImageCapture", "Failed to acquire latest image.", e5);
        }
    }

    public static /* synthetic */ void a0(G g5, w wVar, w.g gVar) {
        if (g5.g() == null) {
            return;
        }
        g5.f19921z.h();
        g5.e0(true);
        w.b bVarF0 = g5.f0(g5.i(), (o) g5.j(), (x) p062m0.h.g(g5.e()));
        g5.f19919x = bVarF0;
        g5.V(List.of(bVarF0.o()));
        g5.G();
        g5.f19921z.i();
    }

    private void b0() {
        this.f19918w.f();
        Z z4 = this.f19921z;
        if (z4 != null) {
            z4.e();
        }
    }

    private void d0() {
        e0(false);
    }

    private void e0(boolean z4) {
        Z z5;
        Log.d("ImageCapture", "clearPipeline");
        p117y.p.a();
        w.c cVar = this.f19910A;
        if (cVar != null) {
            cVar.b();
            this.f19910A = null;
        }
        C1428y c1428y = this.f19920y;
        if (c1428y != null) {
            c1428y.a();
            this.f19920y = null;
        }
        if (z4 || (z5 = this.f19921z) == null) {
            return;
        }
        z5.e();
        this.f19921z = null;
    }

    private w.b f0(String str, o oVar, x xVar) {
        q0 q0VarK0;
        p117y.p.a();
        Log.d("ImageCapture", String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, xVar));
        Size sizeE = xVar.e();
        InterfaceC1464z interfaceC1464zG = g();
        Objects.requireNonNull(interfaceC1464zG);
        boolean z4 = !interfaceC1464zG.p();
        if (this.f19920y != null) {
            p062m0.h.i(z4);
            this.f19920y.a();
        }
        int i5 = 35;
        Size size = null;
        if (((Boolean) j().g(o.f7516V, Boolean.FALSE)).booleanValue() && (q0VarK0 = k0()) != null) {
            J.c cVar = (J.c) j().g(o.f7515U, null);
            Map<Integer, List<Size>> mapG = q0VarK0.g(sizeE);
            List<Size> list = mapG.get(35);
            if (list == null || list.isEmpty()) {
                i5 = 256;
                list = mapG.get(256);
            }
            List<Size> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                if (cVar != null) {
                    Collections.sort(list2, new p117y.d(true));
                    InterfaceC1464z interfaceC1464zG2 = g();
                    Rect rectD = interfaceC1464zG2.d().d();
                    InterfaceC1463y interfaceC1463yK = interfaceC1464zG2.k();
                    List<Size> listP = B.i.p(cVar, list2, null, l0(), new Rational(rectD.width(), rectD.height()), interfaceC1463yK.a(), interfaceC1463yK.d());
                    if (listP.isEmpty()) {
                        throw new IllegalArgumentException("The postview ResolutionSelector cannot select a valid size for the postview.");
                    }
                    size = listP.get(0);
                } else {
                    size = (Size) Collections.max(list2, new p117y.d());
                }
            }
        }
        this.f19920y = new C1428y(oVar, sizeE, l(), z4, size, i5);
        if (this.f19921z == null) {
            this.f19921z = new Z(this.f19911B);
        }
        this.f19921z.j(this.f19920y);
        w.b bVarF = this.f19920y.f(xVar.e());
        if (i0() == 2 && !xVar.f()) {
            h().a(bVarF);
        }
        if (xVar.d() != null) {
            bVarF.g(xVar.d());
        }
        w.c cVar2 = this.f19910A;
        if (cVar2 != null) {
            cVar2.b();
        }
        w.c cVar3 = new w.c(new w.d() { // from class: u.D
            @Override // androidx.camera.core.impl.w.d
            public final void a(w wVar, w.g gVar) {
                G.a0(this.f19907a, wVar, gVar);
            }
        });
        this.f19910A = cVar3;
        bVarF.q(cVar3);
        return bVarF;
    }

    private int h0() {
        InterfaceC1464z interfaceC1464zG = g();
        if (interfaceC1464zG != null) {
            return interfaceC1464zG.b().d();
        }
        return -1;
    }

    private q0 k0() {
        return g().e().A(null);
    }

    private static boolean m0(List<Pair<Integer, Size[]>> list, int i5) {
        if (list == null) {
            return false;
        }
        Iterator<Pair<Integer, Size[]>> it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) it.next().first).equals(Integer.valueOf(i5))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean n0(r rVar) {
        return Objects.equals(rVar.g(o.f7508N, null), 1);
    }

    private boolean o0() {
        return (g() == null || g().e().A(null) == null) ? false : true;
    }

    private void r0() {
        s0(this.f19918w);
    }

    private void s0(i iVar) {
        h().g(iVar);
    }

    private void u0() {
        synchronized (this.f19914s) {
            try {
                if (this.f19914s.get() != null) {
                    return;
                }
                h().e(j0());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p098u.o0
    public void I() {
        p062m0.h.h(g(), "Attached camera cannot be null");
        if (j0() == 3 && h0() != 0) {
            throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    @Override // p098u.o0
    public void J() {
        O.a("ImageCapture", "onCameraControlReady");
        u0();
        r0();
    }

    @Override // p098u.o0
    protected D<?> K(InterfaceC1463y interfaceC1463y, D.a<?, ?, ?> aVar) {
        if (interfaceC1463y.f().a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            r rVarA = aVar.a();
            k.a<Boolean> aVar2 = o.f7511Q;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(rVarA.g(aVar2, bool2))) {
                O.l("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                O.e("ImageCapture", "Requesting software JPEG due to device quirk.");
                aVar.a().r(aVar2, bool2);
            }
        }
        boolean zG0 = g0(aVar.a());
        Integer num = (Integer) aVar.a().g(o.f7507M, null);
        if (num != null) {
            p062m0.h.b(!o0() || num.intValue() == 256, "Cannot set non-JPEG buffer format with Extensions enabled.");
            aVar.a().r(p.f7518l, Integer.valueOf(zG0 ? 35 : num.intValue()));
        } else if (n0(aVar.a())) {
            aVar.a().r(p.f7518l, 4101);
            aVar.a().r(p.f7519m, C1402x.f20153c);
        } else if (zG0) {
            aVar.a().r(p.f7518l, 35);
        } else {
            List list = (List) aVar.a().g(q.f7527u, null);
            if (list == null || m0(list, 256)) {
                aVar.a().r(p.f7518l, 256);
            } else if (m0(list, 35)) {
                aVar.a().r(p.f7518l, 35);
            }
        }
        return aVar.b();
    }

    @Override // p098u.o0
    public void M() {
        b0();
    }

    @Override // p098u.o0
    protected x N(k kVar) {
        this.f19919x.g(kVar);
        V(List.of(this.f19919x.o()));
        return e().g().d(kVar).a();
    }

    @Override // p098u.o0
    protected x O(x xVar, x xVar2) {
        w.b bVarF0 = f0(i(), (o) j(), xVar);
        this.f19919x = bVarF0;
        V(List.of(bVarF0.o()));
        E();
        return xVar;
    }

    @Override // p098u.o0
    public void P() {
        b0();
        d0();
        s0(null);
    }

    boolean g0(r rVar) {
        boolean z4;
        Boolean bool = Boolean.TRUE;
        k.a<Boolean> aVar = o.f7511Q;
        Boolean bool2 = Boolean.FALSE;
        boolean z5 = false;
        if (bool.equals(rVar.g(aVar, bool2))) {
            if (o0()) {
                O.l("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z4 = false;
            } else {
                z4 = true;
            }
            Integer num = (Integer) rVar.g(o.f7507M, null);
            if (num == null || num.intValue() == 256) {
                z5 = z4;
            } else {
                O.l("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z5) {
                O.l("ImageCapture", "Unable to support software JPEG. Disabling.");
                rVar.r(aVar, bool2);
            }
        }
        return z5;
    }

    public int i0() {
        return this.f19913r;
    }

    public int j0() {
        int iA0;
        synchronized (this.f19914s) {
            iA0 = this.f19916u;
            if (iA0 == -1) {
                iA0 = ((o) j()).a0(2);
            }
        }
        return iA0;
    }

    @Override // p098u.o0
    public D<?> k(boolean z4, E e5) {
        c cVar = f19908C;
        k kVarA = e5.a(cVar.a().P(), i0());
        if (z4) {
            kVarA = k.Q(kVarA, cVar.a());
        }
        if (kVarA == null) {
            return null;
        }
        return z(kVarA).b();
    }

    public int l0() {
        return y();
    }

    void p0() {
        synchronized (this.f19914s) {
            try {
                if (this.f19914s.get() != null) {
                    return;
                }
                this.f19914s.set(Integer.valueOf(j0()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q0(Rational rational) {
        this.f19917v = rational;
    }

    com.google.common.util.concurrent.f<Void> t0(List<androidx.camera.core.impl.i> list) {
        p117y.p.a();
        return A.n.x(h().b(list, this.f19913r, this.f19915t), new p051k.a() { // from class: u.F
            @Override // p051k.a
            public final Object apply(Object obj) {
                return G.Y((List) obj);
            }
        }, p122z.a.a());
    }

    public String toString() {
        return "ImageCapture:" + o();
    }

    void v0() {
        synchronized (this.f19914s) {
            try {
                Integer andSet = this.f19914s.getAndSet(null);
                if (andSet == null) {
                    return;
                }
                if (andSet.intValue() != j0()) {
                    u0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p098u.o0
    public Set<Integer> x() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // p098u.o0
    public D.a<?, ?, ?> z(k kVar) {
        return b.d(kVar);
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface f {
        void c(ImageCaptureException imageCaptureException);

        void d(h hVar);

        default void b() {
        }

        default void a(Bitmap bitmap) {
        }

        default void onCaptureProcessProgressed(int i5) {
        }
    }
}
