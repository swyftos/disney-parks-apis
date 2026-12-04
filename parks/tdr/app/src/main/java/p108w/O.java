package p108w;

import G.A;
import G.B;
import G.C0363u;
import G.C0367y;
import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.n;
import java.util.Objects;
import java.util.concurrent.Executor;
import p062m0.h;
import p098u.G;
import p112x.k0;

/* JADX INFO: compiled from: ProcessingNode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f20446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C0367y f20447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f20448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private A<b, B<n>> f20449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private A<C1426w.a, B<byte[]>> f20450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private A<C1412h.b, B<byte[]>> f20451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private A<A.a, G.h> f20452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private A<B<byte[]>, B<Bitmap>> f20453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private A<B<n>, n> f20454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private A<B<byte[]>, B<n>> f20455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private A<B<n>, Bitmap> f20456k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private A<B<Bitmap>, B<Bitmap>> f20457l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final k0 f20458m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f20459n;

    /* JADX INFO: compiled from: ProcessingNode.java */
    static abstract class a {
        a() {
        }

        static a e(int i5, int i6) {
            return new C1409e(new C0363u(), new C0363u(), i5, i6);
        }

        abstract C0363u<b> a();

        abstract int b();

        abstract int c();

        abstract C0363u<b> d();
    }

    /* JADX INFO: compiled from: ProcessingNode.java */
    static abstract class b {
        b() {
        }

        static b c(P p5, n nVar) {
            return new C1410f(p5, nVar);
        }

        abstract n a();

        abstract P b();
    }

    O(Executor executor, C0367y c0367y) {
        this(executor, c0367y, androidx.camera.core.internal.compat.quirk.a.c());
    }

    public static /* synthetic */ void b(final O o5, final b bVar) {
        o5.getClass();
        if (bVar.b().j()) {
            bVar.a().close();
        } else {
            o5.f20446a.execute(new Runnable() { // from class: w.J
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20436a.k(bVar);
                }
            });
        }
    }

    public static /* synthetic */ void d(final O o5, final b bVar) {
        o5.getClass();
        if (!bVar.b().j()) {
            o5.f20446a.execute(new Runnable() { // from class: w.I
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20434a.m(bVar);
                }
            });
        } else {
            p098u.O.l("ProcessingNode", "The postview image is closed due to request aborted");
            bVar.a().close();
        }
    }

    private B<byte[]> i(B<byte[]> b5, int i5) throws ImageCaptureException {
        h.i(ImageUtil.h(b5.e()));
        B<Bitmap> bApply = this.f20453h.apply(b5);
        A<B<Bitmap>, B<Bitmap>> a5 = this.f20457l;
        if (a5 != null) {
            bApply = a5.apply(bApply);
        }
        return this.f20451f.apply(C1412h.b.c(bApply, i5));
    }

    private static void o(final P p5, final ImageCaptureException imageCaptureException) {
        p122z.a.d().execute(new Runnable() { // from class: w.N
            @Override // java.lang.Runnable
            public final void run() {
                p5.s(imageCaptureException);
            }
        });
    }

    n j(b bVar) throws ImageCaptureException {
        P pB = bVar.b();
        B<n> bApply = this.f20449d.apply(bVar);
        if ((bApply.e() == 35 || this.f20457l != null || this.f20459n) && this.f20448c.c() == 256) {
            B<byte[]> bApply2 = this.f20450e.apply(C1426w.a.c(bApply, pB.c()));
            if (this.f20457l != null) {
                bApply2 = i(bApply2, pB.c());
            }
            bApply = this.f20455j.apply(bApply2);
        }
        return this.f20454i.apply(bApply);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(b bVar) {
        final P pB = bVar.b();
        try {
            if (bVar.b().k()) {
                final n nVarJ = j(bVar);
                p122z.a.d().execute(new Runnable() { // from class: w.K
                    @Override // java.lang.Runnable
                    public final void run() {
                        pB.o(nVarJ);
                    }
                });
            } else {
                final G.h hVarL = l(bVar);
                p122z.a.d().execute(new Runnable() { // from class: w.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        pB.p(hVarL);
                    }
                });
            }
        } catch (ImageCaptureException e5) {
            o(pB, e5);
        } catch (OutOfMemoryError e6) {
            o(pB, new ImageCaptureException(0, "Processing failed due to low memory.", e6));
        } catch (RuntimeException e7) {
            o(pB, new ImageCaptureException(0, "Processing failed.", e7));
        }
    }

    G.h l(b bVar) throws ImageCaptureException {
        int iC = this.f20448c.c();
        h.b(ImageUtil.h(iC), String.format("On-disk capture only support JPEG and JPEG/R output formats. Output format: %s", Integer.valueOf(iC)));
        P pB = bVar.b();
        B<byte[]> bApply = this.f20450e.apply(C1426w.a.c(this.f20449d.apply(bVar), pB.c()));
        if (bApply.i() || this.f20457l != null) {
            bApply = i(bApply, pB.c());
        }
        A<A.a, G.h> a5 = this.f20452g;
        G.g gVarD = pB.d();
        Objects.requireNonNull(gVarD);
        return a5.apply(A.a.c(bApply, gVarD));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(b bVar) {
        int iC = this.f20448c.c();
        h.b(iC == 35 || iC == 256, String.format("Postview only support YUV and JPEG output formats. Output format: %s", Integer.valueOf(iC)));
        final P pB = bVar.b();
        try {
            final Bitmap bitmapApply = this.f20456k.apply(this.f20449d.apply(bVar));
            p122z.a.d().execute(new Runnable() { // from class: w.M
                @Override // java.lang.Runnable
                public final void run() {
                    pB.r(bitmapApply);
                }
            });
        } catch (Exception e5) {
            bVar.a().close();
            p098u.O.d("ProcessingNode", "process postview input packet failed.", e5);
        }
    }

    public Void p(a aVar) {
        this.f20448c = aVar;
        aVar.a().a(new p062m0.a() { // from class: w.G
            @Override // p062m0.a
            public final void accept(Object obj) {
                O.b(this.f20432a, (O.b) obj);
            }
        });
        aVar.d().a(new p062m0.a() { // from class: w.H
            @Override // p062m0.a
            public final void accept(Object obj) {
                O.d(this.f20433a, (O.b) obj);
            }
        });
        this.f20449d = new F();
        this.f20450e = new C1426w(this.f20458m);
        this.f20453h = new C1429z();
        this.f20451f = new C1412h();
        this.f20452g = new A();
        this.f20454i = new C();
        this.f20456k = new C1425v();
        if (aVar.b() == 35 || this.f20447b != null || this.f20459n) {
            this.f20455j = new B();
        }
        C0367y c0367y = this.f20447b;
        if (c0367y == null) {
            return null;
        }
        this.f20457l = new C1413i(c0367y);
        return null;
    }

    O(Executor executor, C0367y c0367y, k0 k0Var) {
        if (androidx.camera.core.internal.compat.quirk.a.b(LowMemoryQuirk.class) != null) {
            this.f20446a = p122z.a.f(executor);
        } else {
            this.f20446a = executor;
        }
        this.f20447b = c0367y;
        this.f20458m = k0Var;
        this.f20459n = k0Var.a(IncorrectJpegMetadataQuirk.class);
    }

    public void n() {
    }
}
