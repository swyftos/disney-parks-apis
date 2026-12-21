package p261u;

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
import p287w.C5436y;
import p287w.InterfaceC5435x;
import p287w.Z;
import p300x.InterfaceC5676y;
import p300x.InterfaceC5677z;
import p300x.S;
import p300x.q0;

/* JADX INFO: compiled from: ImageCapture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class G extends o0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final c f54589C = new c();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    static final E.b f54590D = new E.b();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private w.c f54591A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final InterfaceC5435x f54592B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final S.a f54593q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f54594r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AtomicReference<Integer> f54595s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f54596t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f54597u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Rational f54598v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private B.h f54599w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    w.b f54600x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C5436y f54601y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Z f54602z;

    /* JADX INFO: compiled from: ImageCapture.java */
    class a implements InterfaceC5435x {
        a() {
        }

        @Override // p287w.InterfaceC5435x
        public com.google.common.util.concurrent.f<Void> a(List<androidx.camera.core.impl.i> list) {
            return G.this.t0(list);
        }

        @Override // p287w.InterfaceC5435x
        public void b() {
            G.this.p0();
        }

        @Override // p287w.InterfaceC5435x
        public void c() {
            G.this.v0();
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class b implements D.a<G, o, b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f54604a;

        public b() {
            this(s.b0());
        }

        public static b d(k kVar) {
            return new b(s.c0(kVar));
        }

        @Override // p261u.InterfaceC5152y
        public r a() {
            return this.f54604a;
        }

        public G c() {
            Integer num = (Integer) a().g(o.f16859M, null);
            if (num != null) {
                a().r(p.f16870l, num);
            } else if (G.n0(a())) {
                a().r(p.f16870l, 4101);
                a().r(p.f16871m, C5151x.f54834c);
            } else {
                a().r(p.f16870l, 256);
            }
            o oVarB = b();
            q.w(oVarB);
            G g10 = new G(oVarB);
            Size size = (Size) a().g(q.f16876r, null);
            if (size != null) {
                g10.q0(new Rational(size.getWidth(), size.getHeight()));
            }
            p146l0.h.h((Executor) a().g(B.f.f412a, p326z.a.c()), "The IO executor can't be null");
            r rVarA = a();
            k.a<Integer> aVar = o.f16857K;
            if (rVarA.b(aVar)) {
                Integer num2 = (Integer) a().a(aVar);
                if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
                }
                if (num2.intValue() == 3 && a().g(o.f16866T, null) == null) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set to FLASH_MODE_SCREEN without setting ScreenFlash");
                }
            }
            return g10;
        }

        @Override // androidx.camera.core.impl.D.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public o b() {
            return new o(t.a0(this.f54604a));
        }

        public b f(E.b bVar) {
            a().r(D.f16745F, bVar);
            return this;
        }

        public b g(C5151x c5151x) {
            a().r(p.f16871m, c5151x);
            return this;
        }

        public b h(int i10) {
            a().r(o.f16860N, Integer.valueOf(i10));
            return this;
        }

        public b i(J.c cVar) {
            a().r(q.f16880v, cVar);
            return this;
        }

        public b j(int i10) {
            a().r(D.f16741B, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        public b k(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            a().r(q.f16872n, Integer.valueOf(i10));
            return this;
        }

        public b l(Class<G> cls) {
            a().r(B.k.f429c, cls);
            if (a().g(B.k.f428b, null) == null) {
                m(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public b m(String str) {
            a().r(B.k.f428b, str);
            return this;
        }

        private b(s sVar) {
            this.f54604a = sVar;
            Class cls = (Class) sVar.g(B.k.f429c, null);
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
        private static final J.c f54605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final o f54606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final C5151x f54607c;

        static {
            J.c cVarA = new J.c.a().d(J.a.f3074c).f(J.d.f3086c).a();
            f54605a = cVarA;
            C5151x c5151x = C5151x.f54835d;
            f54607c = c5151x;
            f54606b = new b().j(4).k(0).i(cVarA).h(0).g(c5151x).b();
        }

        public o a() {
            return f54606b;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class d {
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static abstract class e {
        public abstract void a(int i10);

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
        private final Uri f54608a;

        public h(Uri uri) {
            this.f54608a = uri;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface i {
        void a(long j10, j jVar);

        void clear();
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface j {
        void a();
    }

    G(o oVar) {
        super(oVar);
        this.f54593q = new S.a() { // from class: u.E
            @Override // x.S.a
            public final void a(S s10) {
                G.Z(s10);
            }
        };
        this.f54595s = new AtomicReference<>(null);
        this.f54597u = -1;
        this.f54598v = null;
        this.f54592B = new a();
        o oVar2 = (o) j();
        if (oVar2.b(o.f16856J)) {
            this.f54594r = oVar2.Z();
        } else {
            this.f54594r = 1;
        }
        this.f54596t = oVar2.b0(0);
        this.f54599w = B.h.g(oVar2.e0());
    }

    public static /* synthetic */ Void Y(List list) {
        return null;
    }

    public static /* synthetic */ void Z(S s10) {
        try {
            n nVarC = s10.c();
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
        } catch (IllegalStateException e10) {
            Log.e("ImageCapture", "Failed to acquire latest image.", e10);
        }
    }

    public static /* synthetic */ void a0(G g10, w wVar, w.g gVar) {
        if (g10.g() == null) {
            return;
        }
        g10.f54602z.h();
        g10.e0(true);
        w.b bVarF0 = g10.f0(g10.i(), (o) g10.j(), (x) p146l0.h.g(g10.e()));
        g10.f54600x = bVarF0;
        g10.V(List.of(bVarF0.o()));
        g10.G();
        g10.f54602z.i();
    }

    private void b0() {
        this.f54599w.f();
        Z z10 = this.f54602z;
        if (z10 != null) {
            z10.e();
        }
    }

    private void d0() {
        e0(false);
    }

    private void e0(boolean z10) {
        Z z11;
        Log.d("ImageCapture", "clearPipeline");
        p313y.p.a();
        w.c cVar = this.f54591A;
        if (cVar != null) {
            cVar.b();
            this.f54591A = null;
        }
        C5436y c5436y = this.f54601y;
        if (c5436y != null) {
            c5436y.a();
            this.f54601y = null;
        }
        if (z10 || (z11 = this.f54602z) == null) {
            return;
        }
        z11.e();
        this.f54602z = null;
    }

    private w.b f0(String str, o oVar, x xVar) {
        q0 q0VarK0;
        p313y.p.a();
        Log.d("ImageCapture", String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, xVar));
        Size sizeE = xVar.e();
        InterfaceC5677z interfaceC5677zG = g();
        Objects.requireNonNull(interfaceC5677zG);
        boolean z10 = !interfaceC5677zG.p();
        if (this.f54601y != null) {
            p146l0.h.i(z10);
            this.f54601y.a();
        }
        int i10 = 35;
        Size size = null;
        if (((Boolean) j().g(o.f16868V, Boolean.FALSE)).booleanValue() && (q0VarK0 = k0()) != null) {
            J.c cVar = (J.c) j().g(o.f16867U, null);
            Map<Integer, List<Size>> mapG = q0VarK0.g(sizeE);
            List<Size> list = mapG.get(35);
            if (list == null || list.isEmpty()) {
                i10 = 256;
                list = mapG.get(256);
            }
            List<Size> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                if (cVar != null) {
                    Collections.sort(list2, new p313y.d(true));
                    InterfaceC5677z interfaceC5677zG2 = g();
                    Rect rectD = interfaceC5677zG2.d().d();
                    InterfaceC5676y interfaceC5676yK = interfaceC5677zG2.k();
                    List<Size> listP = B.i.p(cVar, list2, null, l0(), new Rational(rectD.width(), rectD.height()), interfaceC5676yK.a(), interfaceC5676yK.d());
                    if (listP.isEmpty()) {
                        throw new IllegalArgumentException("The postview ResolutionSelector cannot select a valid size for the postview.");
                    }
                    size = listP.get(0);
                } else {
                    size = (Size) Collections.max(list2, new p313y.d());
                }
            }
        }
        this.f54601y = new C5436y(oVar, sizeE, l(), z10, size, i10);
        if (this.f54602z == null) {
            this.f54602z = new Z(this.f54592B);
        }
        this.f54602z.j(this.f54601y);
        w.b bVarF = this.f54601y.f(xVar.e());
        if (i0() == 2 && !xVar.f()) {
            h().a(bVarF);
        }
        if (xVar.d() != null) {
            bVarF.g(xVar.d());
        }
        w.c cVar2 = this.f54591A;
        if (cVar2 != null) {
            cVar2.b();
        }
        w.c cVar3 = new w.c(new w.d() { // from class: u.D
            @Override // androidx.camera.core.impl.w.d
            public final void a(w wVar, w.g gVar) {
                G.a0(this.f54588a, wVar, gVar);
            }
        });
        this.f54591A = cVar3;
        bVarF.q(cVar3);
        return bVarF;
    }

    private int h0() {
        InterfaceC5677z interfaceC5677zG = g();
        if (interfaceC5677zG != null) {
            return interfaceC5677zG.b().d();
        }
        return -1;
    }

    private q0 k0() {
        return g().e().A(null);
    }

    private static boolean m0(List<Pair<Integer, Size[]>> list, int i10) {
        if (list == null) {
            return false;
        }
        Iterator<Pair<Integer, Size[]>> it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) it.next().first).equals(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean n0(r rVar) {
        return Objects.equals(rVar.g(o.f16860N, null), 1);
    }

    private boolean o0() {
        return (g() == null || g().e().A(null) == null) ? false : true;
    }

    private void r0() {
        s0(this.f54599w);
    }

    private void s0(i iVar) {
        h().g(iVar);
    }

    private void u0() {
        synchronized (this.f54595s) {
            try {
                if (this.f54595s.get() != null) {
                    return;
                }
                h().e(j0());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p261u.o0
    public void I() {
        p146l0.h.h(g(), "Attached camera cannot be null");
        if (j0() == 3 && h0() != 0) {
            throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    @Override // p261u.o0
    public void J() {
        O.a("ImageCapture", "onCameraControlReady");
        u0();
        r0();
    }

    @Override // p261u.o0
    protected D<?> K(InterfaceC5676y interfaceC5676y, D.a<?, ?, ?> aVar) {
        if (interfaceC5676y.f().a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            r rVarA = aVar.a();
            k.a<Boolean> aVar2 = o.f16863Q;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(rVarA.g(aVar2, bool2))) {
                O.l("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                O.e("ImageCapture", "Requesting software JPEG due to device quirk.");
                aVar.a().r(aVar2, bool2);
            }
        }
        boolean zG0 = g0(aVar.a());
        Integer num = (Integer) aVar.a().g(o.f16859M, null);
        if (num != null) {
            p146l0.h.b(!o0() || num.intValue() == 256, "Cannot set non-JPEG buffer format with Extensions enabled.");
            aVar.a().r(p.f16870l, Integer.valueOf(zG0 ? 35 : num.intValue()));
        } else if (n0(aVar.a())) {
            aVar.a().r(p.f16870l, 4101);
            aVar.a().r(p.f16871m, C5151x.f54834c);
        } else if (zG0) {
            aVar.a().r(p.f16870l, 35);
        } else {
            List list = (List) aVar.a().g(q.f16879u, null);
            if (list == null || m0(list, 256)) {
                aVar.a().r(p.f16870l, 256);
            } else if (m0(list, 35)) {
                aVar.a().r(p.f16870l, 35);
            }
        }
        return aVar.b();
    }

    @Override // p261u.o0
    public void M() {
        b0();
    }

    @Override // p261u.o0
    protected x N(k kVar) {
        this.f54600x.g(kVar);
        V(List.of(this.f54600x.o()));
        return e().g().d(kVar).a();
    }

    @Override // p261u.o0
    protected x O(x xVar, x xVar2) {
        w.b bVarF0 = f0(i(), (o) j(), xVar);
        this.f54600x = bVarF0;
        V(List.of(bVarF0.o()));
        E();
        return xVar;
    }

    @Override // p261u.o0
    public void P() {
        b0();
        d0();
        s0(null);
    }

    boolean g0(r rVar) {
        boolean z10;
        Boolean bool = Boolean.TRUE;
        k.a<Boolean> aVar = o.f16863Q;
        Boolean bool2 = Boolean.FALSE;
        boolean z11 = false;
        if (bool.equals(rVar.g(aVar, bool2))) {
            if (o0()) {
                O.l("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z10 = false;
            } else {
                z10 = true;
            }
            Integer num = (Integer) rVar.g(o.f16859M, null);
            if (num == null || num.intValue() == 256) {
                z11 = z10;
            } else {
                O.l("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z11) {
                O.l("ImageCapture", "Unable to support software JPEG. Disabling.");
                rVar.r(aVar, bool2);
            }
        }
        return z11;
    }

    public int i0() {
        return this.f54594r;
    }

    public int j0() {
        int iA0;
        synchronized (this.f54595s) {
            iA0 = this.f54597u;
            if (iA0 == -1) {
                iA0 = ((o) j()).a0(2);
            }
        }
        return iA0;
    }

    @Override // p261u.o0
    public D<?> k(boolean z10, E e10) {
        c cVar = f54589C;
        k kVarA = e10.a(cVar.a().P(), i0());
        if (z10) {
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
        synchronized (this.f54595s) {
            try {
                if (this.f54595s.get() != null) {
                    return;
                }
                this.f54595s.set(Integer.valueOf(j0()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q0(Rational rational) {
        this.f54598v = rational;
    }

    com.google.common.util.concurrent.f<Void> t0(List<androidx.camera.core.impl.i> list) {
        p313y.p.a();
        return A.n.x(h().b(list, this.f54594r, this.f54596t), new p131k.a() { // from class: u.F
            @Override // p131k.a
            public final Object apply(Object obj) {
                return G.Y((List) obj);
            }
        }, p326z.a.a());
    }

    public String toString() {
        return "ImageCapture:" + o();
    }

    void v0() {
        synchronized (this.f54595s) {
            try {
                Integer andSet = this.f54595s.getAndSet(null);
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

    @Override // p261u.o0
    public Set<Integer> x() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // p261u.o0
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

        default void onCaptureProcessProgressed(int i10) {
        }
    }
}
