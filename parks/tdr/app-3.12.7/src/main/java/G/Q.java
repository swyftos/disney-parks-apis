package G;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import p261u.c0;
import p300x.InterfaceC5677z;

/* JADX INFO: compiled from: SurfaceOutputImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class Q implements c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Surface f2120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f2123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c0.a f2124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c0.a f2125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f2126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f2127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f2128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float[] f2129k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p146l0.a<c0.b> f2130l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Executor f2131m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f2134p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private androidx.concurrent.futures.c.a<Void> f2135q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Matrix f2136r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f2119a = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2132n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2133o = false;

    Q(Surface surface, int i10, int i11, Size size, c0.a aVar, c0.a aVar2, Matrix matrix) {
        float[] fArr = new float[16];
        this.f2126h = fArr;
        float[] fArr2 = new float[16];
        this.f2127i = fArr2;
        float[] fArr3 = new float[16];
        this.f2128j = fArr3;
        float[] fArr4 = new float[16];
        this.f2129k = fArr4;
        this.f2120b = surface;
        this.f2121c = i10;
        this.f2122d = i11;
        this.f2123e = size;
        this.f2124f = aVar;
        this.f2125g = aVar2;
        this.f2136r = matrix;
        h(fArr, fArr3, aVar);
        h(fArr2, fArr4, aVar2);
        this.f2134p = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: G.O
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(androidx.concurrent.futures.c.a aVar3) {
                return Q.a(this.f2116a, aVar3);
            }
        });
    }

    public static /* synthetic */ Object a(Q q10, androidx.concurrent.futures.c.a aVar) {
        q10.f2135q = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    public static /* synthetic */ void c(Q q10, AtomicReference atomicReference) {
        q10.getClass();
        ((p146l0.a) atomicReference.get()).accept(c0.b.c(0, q10));
    }

    private static void h(float[] fArr, float[] fArr2, c0.a aVar) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (aVar == null) {
            return;
        }
        p313y.m.d(fArr, 0.5f);
        p313y.m.c(fArr, aVar.e(), 0.5f, 0.5f);
        if (aVar.d()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeO = p313y.q.o(aVar.c(), aVar.e());
        Matrix matrixE = p313y.q.e(p313y.q.r(aVar.c()), p313y.q.r(sizeO), aVar.e(), aVar.d());
        RectF rectF = new RectF(aVar.b());
        matrixE.mapRect(rectF);
        float width = rectF.left / sizeO.getWidth();
        float height = ((sizeO.getHeight() - rectF.height()) - rectF.top) / sizeO.getHeight();
        float fWidth = rectF.width() / sizeO.getWidth();
        float fHeight = rectF.height() / sizeO.getHeight();
        android.opengl.Matrix.translateM(fArr, 0, width, height, 0.0f);
        android.opengl.Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        i(fArr2, aVar.a());
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    private static void i(float[] fArr, InterfaceC5677z interfaceC5677z) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        p313y.m.d(fArr, 0.5f);
        if (interfaceC5677z != null) {
            p146l0.h.j(interfaceC5677z.p(), "Camera has no transform.");
            p313y.m.c(fArr, interfaceC5677z.b().a(), 0.5f, 0.5f);
            if (interfaceC5677z.l()) {
                android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
                android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    public void D() {
        Executor executor;
        p146l0.a<c0.b> aVar;
        final AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f2119a) {
            try {
                if (this.f2131m == null || (aVar = this.f2130l) == null) {
                    this.f2132n = true;
                } else if (!this.f2133o) {
                    atomicReference.set(aVar);
                    executor = this.f2131m;
                    this.f2132n = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new Runnable() { // from class: G.P
                    @Override // java.lang.Runnable
                    public final void run() {
                        Q.c(this.f2117a, atomicReference);
                    }
                });
            } catch (RejectedExecutionException e10) {
                p261u.O.b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e10);
            }
        }
    }

    @Override // p261u.c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f2119a) {
            try {
                if (!this.f2133o) {
                    this.f2133o = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f2135q.c(null);
    }

    @Override // p261u.c0
    public Size d() {
        return this.f2123e;
    }

    @Override // p261u.c0
    public int e() {
        return this.f2122d;
    }

    public com.google.common.util.concurrent.f<Void> k() {
        return this.f2134p;
    }

    @Override // p261u.c0
    public Surface m(Executor executor, p146l0.a<c0.b> aVar) {
        boolean z10;
        synchronized (this.f2119a) {
            this.f2131m = executor;
            this.f2130l = aVar;
            z10 = this.f2132n;
        }
        if (z10) {
            D();
        }
        return this.f2120b;
    }

    @Override // p261u.c0
    public void o0(float[] fArr, float[] fArr2) {
        s(fArr, fArr2, true);
    }

    @Override // p261u.c0
    public void s(float[] fArr, float[] fArr2, boolean z10) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, z10 ? this.f2126h : this.f2127i, 0);
    }
}
