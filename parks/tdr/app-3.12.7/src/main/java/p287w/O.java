package p287w;

import G.A;
import G.B;
import G.C0817u;
import G.C0821y;
import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.n;
import java.util.Objects;
import java.util.concurrent.Executor;
import p146l0.h;
import p261u.G;
import p300x.k0;

/* JADX INFO: compiled from: ProcessingNode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f57761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C0821y f57762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f57763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private A<b, B<n>> f57764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private A<C5434w.a, B<byte[]>> f57765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private A<C5420h.b, B<byte[]>> f57766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private A<A.a, G.h> f57767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private A<B<byte[]>, B<Bitmap>> f57768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private A<B<n>, n> f57769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private A<B<byte[]>, B<n>> f57770j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private A<B<n>, Bitmap> f57771k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private A<B<Bitmap>, B<Bitmap>> f57772l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final k0 f57773m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f57774n;

    /* JADX INFO: compiled from: ProcessingNode.java */
    static abstract class a {
        a() {
        }

        static a e(int i10, int i11) {
            return new C5417e(new C0817u(), new C0817u(), i10, i11);
        }

        abstract C0817u<b> a();

        abstract int b();

        abstract int c();

        abstract C0817u<b> d();
    }

    /* JADX INFO: compiled from: ProcessingNode.java */
    static abstract class b {
        b() {
        }

        static b c(P p10, n nVar) {
            return new C5418f(p10, nVar);
        }

        abstract n a();

        abstract P b();
    }

    O(Executor executor, C0821y c0821y) {
        this(executor, c0821y, androidx.camera.core.internal.compat.quirk.a.c());
    }

    public static /* synthetic */ void b(final O o10, final b bVar) {
        o10.getClass();
        if (bVar.b().j()) {
            bVar.a().close();
        } else {
            o10.f57761a.execute(new Runnable() { // from class: w.J
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57751a.k(bVar);
                }
            });
        }
    }

    public static /* synthetic */ void d(final O o10, final b bVar) {
        o10.getClass();
        if (!bVar.b().j()) {
            o10.f57761a.execute(new Runnable() { // from class: w.I
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57749a.m(bVar);
                }
            });
        } else {
            p261u.O.l("ProcessingNode", "The postview image is closed due to request aborted");
            bVar.a().close();
        }
    }

    private B<byte[]> i(B<byte[]> b10, int i10) throws ImageCaptureException {
        h.i(ImageUtil.h(b10.e()));
        B<Bitmap> bApply = this.f57768h.apply(b10);
        A<B<Bitmap>, B<Bitmap>> a10 = this.f57772l;
        if (a10 != null) {
            bApply = a10.apply(bApply);
        }
        return this.f57766f.apply(C5420h.b.c(bApply, i10));
    }

    private static void o(final P p10, final ImageCaptureException imageCaptureException) {
        p326z.a.d().execute(new Runnable() { // from class: w.N
            @Override // java.lang.Runnable
            public final void run() {
                p10.s(imageCaptureException);
            }
        });
    }

    n j(b bVar) throws ImageCaptureException {
        P pB = bVar.b();
        B<n> bApply = this.f57764d.apply(bVar);
        if ((bApply.e() == 35 || this.f57772l != null || this.f57774n) && this.f57763c.c() == 256) {
            B<byte[]> bApply2 = this.f57765e.apply(C5434w.a.c(bApply, pB.c()));
            if (this.f57772l != null) {
                bApply2 = i(bApply2, pB.c());
            }
            bApply = this.f57770j.apply(bApply2);
        }
        return this.f57769i.apply(bApply);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(b bVar) {
        final P pB = bVar.b();
        try {
            if (bVar.b().k()) {
                final n nVarJ = j(bVar);
                p326z.a.d().execute(new Runnable() { // from class: w.K
                    @Override // java.lang.Runnable
                    public final void run() {
                        pB.o(nVarJ);
                    }
                });
            } else {
                final G.h hVarL = l(bVar);
                p326z.a.d().execute(new Runnable() { // from class: w.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        pB.p(hVarL);
                    }
                });
            }
        } catch (ImageCaptureException e10) {
            o(pB, e10);
        } catch (OutOfMemoryError e11) {
            o(pB, new ImageCaptureException(0, "Processing failed due to low memory.", e11));
        } catch (RuntimeException e12) {
            o(pB, new ImageCaptureException(0, "Processing failed.", e12));
        }
    }

    G.h l(b bVar) throws ImageCaptureException {
        int iC = this.f57763c.c();
        h.b(ImageUtil.h(iC), String.format("On-disk capture only support JPEG and JPEG/R output formats. Output format: %s", Integer.valueOf(iC)));
        P pB = bVar.b();
        B<byte[]> bApply = this.f57765e.apply(C5434w.a.c(this.f57764d.apply(bVar), pB.c()));
        if (bApply.i() || this.f57772l != null) {
            bApply = i(bApply, pB.c());
        }
        A<A.a, G.h> a10 = this.f57767g;
        G.g gVarD = pB.d();
        Objects.requireNonNull(gVarD);
        return a10.apply(A.a.c(bApply, gVarD));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(b bVar) {
        int iC = this.f57763c.c();
        h.b(iC == 35 || iC == 256, String.format("Postview only support YUV and JPEG output formats. Output format: %s", Integer.valueOf(iC)));
        final P pB = bVar.b();
        try {
            final Bitmap bitmapApply = this.f57771k.apply(this.f57764d.apply(bVar));
            p326z.a.d().execute(new Runnable() { // from class: w.M
                @Override // java.lang.Runnable
                public final void run() {
                    pB.r(bitmapApply);
                }
            });
        } catch (Exception e10) {
            bVar.a().close();
            p261u.O.d("ProcessingNode", "process postview input packet failed.", e10);
        }
    }

    public Void p(a aVar) {
        this.f57763c = aVar;
        aVar.a().a(new p146l0.a() { // from class: w.G
            @Override // p146l0.a
            public final void accept(Object obj) {
                O.b(this.f57747a, (O.b) obj);
            }
        });
        aVar.d().a(new p146l0.a() { // from class: w.H
            @Override // p146l0.a
            public final void accept(Object obj) {
                O.d(this.f57748a, (O.b) obj);
            }
        });
        this.f57764d = new F();
        this.f57765e = new C5434w(this.f57773m);
        this.f57768h = new C5437z();
        this.f57766f = new C5420h();
        this.f57767g = new A();
        this.f57769i = new C();
        this.f57771k = new C5433v();
        if (aVar.b() == 35 || this.f57762b != null || this.f57774n) {
            this.f57770j = new B();
        }
        C0821y c0821y = this.f57762b;
        if (c0821y == null) {
            return null;
        }
        this.f57772l = new C5421i(c0821y);
        return null;
    }

    O(Executor executor, C0821y c0821y, k0 k0Var) {
        if (androidx.camera.core.internal.compat.quirk.a.b(LowMemoryQuirk.class) != null) {
            this.f57761a = p326z.a.f(executor);
        } else {
            this.f57761a = executor;
        }
        this.f57762b = c0821y;
        this.f57773m = k0Var;
        this.f57774n = k0Var.a(IncorrectJpegMetadataQuirk.class);
    }

    public void n() {
    }
}
