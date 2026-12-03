package G;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import p098u.c0;
import p112x.InterfaceC1464z;

/* JADX INFO: compiled from: SurfaceOutputImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class Q implements c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Surface f979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c0.a f983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c0.a f984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float[] f988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p062m0.a<c0.b> f989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Executor f990m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f993p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private androidx.concurrent.futures.c.a<Void> f994q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Matrix f995r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f978a = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f991n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f992o = false;

    Q(Surface surface, int i5, int i6, Size size, c0.a aVar, c0.a aVar2, Matrix matrix) {
        float[] fArr = new float[16];
        this.f985h = fArr;
        float[] fArr2 = new float[16];
        this.f986i = fArr2;
        float[] fArr3 = new float[16];
        this.f987j = fArr3;
        float[] fArr4 = new float[16];
        this.f988k = fArr4;
        this.f979b = surface;
        this.f980c = i5;
        this.f981d = i6;
        this.f982e = size;
        this.f983f = aVar;
        this.f984g = aVar2;
        this.f995r = matrix;
        h(fArr, fArr3, aVar);
        h(fArr2, fArr4, aVar2);
        this.f993p = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: G.O
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(androidx.concurrent.futures.c.a aVar3) {
                return Q.a(this.f975a, aVar3);
            }
        });
    }

    public static /* synthetic */ Object a(Q q5, androidx.concurrent.futures.c.a aVar) {
        q5.f994q = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    public static /* synthetic */ void c(Q q5, AtomicReference atomicReference) {
        q5.getClass();
        ((p062m0.a) atomicReference.get()).accept(c0.b.c(0, q5));
    }

    private static void h(float[] fArr, float[] fArr2, c0.a aVar) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (aVar == null) {
            return;
        }
        p117y.m.d(fArr, 0.5f);
        p117y.m.c(fArr, aVar.e(), 0.5f, 0.5f);
        if (aVar.d()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeO = p117y.q.o(aVar.c(), aVar.e());
        Matrix matrixE = p117y.q.e(p117y.q.r(aVar.c()), p117y.q.r(sizeO), aVar.e(), aVar.d());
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

    private static void i(float[] fArr, InterfaceC1464z interfaceC1464z) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        p117y.m.d(fArr, 0.5f);
        if (interfaceC1464z != null) {
            p062m0.h.j(interfaceC1464z.p(), "Camera has no transform.");
            p117y.m.c(fArr, interfaceC1464z.b().a(), 0.5f, 0.5f);
            if (interfaceC1464z.l()) {
                android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
                android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    public void E() {
        Executor executor;
        p062m0.a<c0.b> aVar;
        final AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f978a) {
            try {
                if (this.f990m == null || (aVar = this.f989l) == null) {
                    this.f991n = true;
                } else if (!this.f992o) {
                    atomicReference.set(aVar);
                    executor = this.f990m;
                    this.f991n = false;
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
                        Q.c(this.f976a, atomicReference);
                    }
                });
            } catch (RejectedExecutionException e5) {
                p098u.O.b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e5);
            }
        }
    }

    @Override // p098u.c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f978a) {
            try {
                if (!this.f992o) {
                    this.f992o = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f994q.c(null);
    }

    @Override // p098u.c0
    public Size d() {
        return this.f982e;
    }

    @Override // p098u.c0
    public int e() {
        return this.f981d;
    }

    public com.google.common.util.concurrent.f<Void> k() {
        return this.f993p;
    }

    @Override // p098u.c0
    public void l0(float[] fArr, float[] fArr2) {
        r(fArr, fArr2, true);
    }

    @Override // p098u.c0
    public void r(float[] fArr, float[] fArr2, boolean z4) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, z4 ? this.f985h : this.f986i, 0);
    }

    @Override // p098u.c0
    public Surface t0(Executor executor, p062m0.a<c0.b> aVar) {
        boolean z4;
        synchronized (this.f978a) {
            this.f990m = executor;
            this.f989l = aVar;
            z4 = this.f991n;
        }
        if (z4) {
            E();
        }
        return this.f979b;
    }
}
