package p066n;

import A.n;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.w;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p098u.O;
import p098u.o0;
import p112x.T;

/* JADX INFO: renamed from: n.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MeteringRepeatingSession.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C1282w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeferrableSurface f18890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private w f18891b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f18893d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f18895f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p084r.w f18894e = new p084r.w();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private w.c f18896g = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f18892c = new b();

    /* JADX INFO: renamed from: n.w1$a */
    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    class a implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Surface f18897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f18898b;

        a(Surface surface, SurfaceTexture surfaceTexture) {
            this.f18897a = surface;
            this.f18898b = surfaceTexture;
        }

        @Override // A.c
        public void a(Throwable th) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
            this.f18897a.release();
            this.f18898b.release();
        }
    }

    /* JADX INFO: renamed from: n.w1$b */
    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    private static class b implements D<o0> {

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private final k f18900I;

        b() {
            s sVarB0 = s.b0();
            sVarB0.r(D.f7398z, new I0());
            sVarB0.r(p.f7518l, 34);
            Y(sVarB0);
            this.f18900I = sVarB0;
        }

        private void Y(s sVar) {
            sVar.r(B.k.f155c, C1282w1.class);
            sVar.r(B.k.f154b, C1282w1.class.getCanonicalName() + "-" + UUID.randomUUID());
        }

        @Override // androidx.camera.core.impl.D
        public E.b P() {
            return E.b.METERING_REPEATING;
        }

        @Override // androidx.camera.core.impl.v
        public k m() {
            return this.f18900I;
        }
    }

    /* JADX INFO: renamed from: n.w1$c */
    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    interface c {
        void a();
    }

    C1282w1(p070o.k kVar, C1235g1 c1235g1, c cVar) {
        this.f18895f = cVar;
        Size sizeG = g(kVar, c1235g1);
        this.f18893d = sizeG;
        O.a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + sizeG);
        this.f18891b = d();
    }

    public static /* synthetic */ void a(C1282w1 c1282w1, w wVar, w.g gVar) {
        c1282w1.f18891b = c1282w1.d();
        c cVar = c1282w1.f18895f;
        if (cVar != null) {
            cVar.a();
        }
    }

    private Size g(p070o.k kVar, C1235g1 c1235g1) {
        Size[] sizeArrC = kVar.b().c(34);
        if (sizeArrC == null) {
            O.c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] sizeArrA = this.f18894e.a(sizeArrC);
        List listAsList = Arrays.asList(sizeArrA);
        Collections.sort(listAsList, new Comparator() { // from class: n.v1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
            }
        });
        Size sizeF = c1235g1.f();
        long jMin = Math.min(((long) sizeF.getWidth()) * ((long) sizeF.getHeight()), 307200L);
        int length = sizeArrA.length;
        Size size = null;
        int i5 = 0;
        while (i5 < length) {
            Size size2 = sizeArrA[i5];
            long width = ((long) size2.getWidth()) * ((long) size2.getHeight());
            if (width == jMin) {
                return size2;
            }
            if (width > jMin) {
                if (size == null) {
                    break;
                }
                return size;
            }
            i5++;
            size = size2;
        }
        return (Size) listAsList.get(0);
    }

    void c() {
        O.a("MeteringRepeating", "MeteringRepeating clear!");
        DeferrableSurface deferrableSurface = this.f18890a;
        if (deferrableSurface != null) {
            deferrableSurface.d();
        }
        this.f18890a = null;
    }

    w d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.f18893d.getWidth(), this.f18893d.getHeight());
        Surface surface = new Surface(surfaceTexture);
        w.b bVarP = w.b.p(this.f18892c, this.f18893d);
        bVarP.w(1);
        T t5 = new T(surface);
        this.f18890a = t5;
        n.j(t5.k(), new a(surface, surfaceTexture), p122z.a.a());
        bVarP.l(this.f18890a);
        w.c cVar = this.f18896g;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: n.u1
            @Override // androidx.camera.core.impl.w.d
            public final void a(w wVar, w.g gVar) {
                C1282w1.a(this.f18878a, wVar, gVar);
            }
        });
        this.f18896g = cVar2;
        bVarP.q(cVar2);
        return bVarP.o();
    }

    Size e() {
        return this.f18893d;
    }

    String f() {
        return "MeteringRepeating";
    }

    w h() {
        return this.f18891b;
    }

    D<?> i() {
        return this.f18892c;
    }
}
