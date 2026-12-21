package p171n;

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
import p261u.O;
import p261u.o0;
import p300x.T;

/* JADX INFO: renamed from: n.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MeteringRepeatingSession.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C4628w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeferrableSurface f48638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private w f48639b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f48641d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f48643f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p222r.w f48642e = new p222r.w();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private w.c f48644g = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f48640c = new b();

    /* JADX INFO: renamed from: n.w1$a */
    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    class a implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Surface f48645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f48646b;

        a(Surface surface, SurfaceTexture surfaceTexture) {
            this.f48645a = surface;
            this.f48646b = surfaceTexture;
        }

        @Override // A.c
        public void a(Throwable th) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f48645a.release();
            this.f48646b.release();
        }
    }

    /* JADX INFO: renamed from: n.w1$b */
    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    private static class b implements D<o0> {

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private final k f48648I;

        b() {
            s sVarB0 = s.b0();
            sVarB0.r(D.f16750z, new I0());
            sVarB0.r(p.f16870l, 34);
            Y(sVarB0);
            this.f48648I = sVarB0;
        }

        private void Y(s sVar) {
            sVar.r(B.k.f429c, C4628w1.class);
            sVar.r(B.k.f428b, C4628w1.class.getCanonicalName() + "-" + UUID.randomUUID());
        }

        @Override // androidx.camera.core.impl.D
        public E.b P() {
            return E.b.METERING_REPEATING;
        }

        @Override // androidx.camera.core.impl.v
        public k m() {
            return this.f48648I;
        }
    }

    /* JADX INFO: renamed from: n.w1$c */
    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    interface c {
        void a();
    }

    C4628w1(p183o.k kVar, C4581g1 c4581g1, c cVar) {
        this.f48643f = cVar;
        Size sizeG = g(kVar, c4581g1);
        this.f48641d = sizeG;
        O.a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + sizeG);
        this.f48639b = d();
    }

    public static /* synthetic */ void a(C4628w1 c4628w1, w wVar, w.g gVar) {
        c4628w1.f48639b = c4628w1.d();
        c cVar = c4628w1.f48643f;
        if (cVar != null) {
            cVar.a();
        }
    }

    private Size g(p183o.k kVar, C4581g1 c4581g1) {
        Size[] sizeArrC = kVar.b().c(34);
        if (sizeArrC == null) {
            O.c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] sizeArrA = this.f48642e.a(sizeArrC);
        List listAsList = Arrays.asList(sizeArrA);
        Collections.sort(listAsList, new Comparator() { // from class: n.v1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
            }
        });
        Size sizeF = c4581g1.f();
        long jMin = Math.min(((long) sizeF.getWidth()) * ((long) sizeF.getHeight()), 307200L);
        int length = sizeArrA.length;
        Size size = null;
        int i10 = 0;
        while (i10 < length) {
            Size size2 = sizeArrA[i10];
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
            i10++;
            size = size2;
        }
        return (Size) listAsList.get(0);
    }

    void c() {
        O.a("MeteringRepeating", "MeteringRepeating clear!");
        DeferrableSurface deferrableSurface = this.f48638a;
        if (deferrableSurface != null) {
            deferrableSurface.d();
        }
        this.f48638a = null;
    }

    w d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.f48641d.getWidth(), this.f48641d.getHeight());
        Surface surface = new Surface(surfaceTexture);
        w.b bVarP = w.b.p(this.f48640c, this.f48641d);
        bVarP.w(1);
        T t10 = new T(surface);
        this.f48638a = t10;
        n.j(t10.k(), new a(surface, surfaceTexture), p326z.a.a());
        bVarP.l(this.f48638a);
        w.c cVar = this.f48644g;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: n.u1
            @Override // androidx.camera.core.impl.w.d
            public final void a(w wVar, w.g gVar) {
                C4628w1.a(this.f48626a, wVar, gVar);
            }
        });
        this.f48644g = cVar2;
        bVarP.q(cVar2);
        return bVarP.o();
    }

    Size e() {
        return this.f48641d;
    }

    String f() {
        return "MeteringRepeating";
    }

    w h() {
        return this.f48639b;
    }

    D<?> i() {
        return this.f48640c;
    }
}
