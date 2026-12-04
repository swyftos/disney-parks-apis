package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.core.os.OperationCanceledException;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import p098u.M;
import p098u.O;
import p112x.S;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: ImageAnalysisAbstractAnalyzer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class i implements S.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f.a f7356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f7357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f7358c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f7360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f7361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Executor f7362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q f7363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageWriter f7364i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ByteBuffer f7369n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ByteBuffer f7370o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ByteBuffer f7371p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ByteBuffer f7372q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f7359d = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f7365j = new Rect();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f7366k = new Rect();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Matrix f7367l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Matrix f7368m = new Matrix();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f7373r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f7374s = true;

    i() {
    }

    public static /* synthetic */ void b(i iVar, n nVar, Matrix matrix, n nVar2, Rect rect, f.a aVar, androidx.concurrent.futures.c.a aVar2) {
        if (!iVar.f7374s) {
            aVar2.f(new OperationCanceledException("ImageAnalysis is detached"));
            return;
        }
        r rVar = new r(nVar2, M.e(nVar.J0().b(), nVar.J0().c(), iVar.f7360e ? 0 : iVar.f7357b, matrix));
        if (!rect.isEmpty()) {
            rVar.N(rect);
        }
        aVar.b(rVar);
        aVar2.c(null);
    }

    public static /* synthetic */ Object c(final i iVar, Executor executor, final n nVar, final Matrix matrix, final n nVar2, final Rect rect, final f.a aVar, final androidx.concurrent.futures.c.a aVar2) {
        iVar.getClass();
        executor.execute(new Runnable() { // from class: androidx.camera.core.h
            @Override // java.lang.Runnable
            public final void run() {
                i.b(this.f7349a, nVar, matrix, nVar2, rect, aVar, aVar2);
            }
        });
        return "analyzeImage";
    }

    private void h(n nVar) {
        if (this.f7359d != 1) {
            if (this.f7359d == 2 && this.f7369n == null) {
                this.f7369n = ByteBuffer.allocateDirect(nVar.j() * nVar.g() * 4);
                return;
            }
            return;
        }
        if (this.f7370o == null) {
            this.f7370o = ByteBuffer.allocateDirect(nVar.j() * nVar.g());
        }
        this.f7370o.position(0);
        if (this.f7371p == null) {
            this.f7371p = ByteBuffer.allocateDirect((nVar.j() * nVar.g()) / 4);
        }
        this.f7371p.position(0);
        if (this.f7372q == null) {
            this.f7372q = ByteBuffer.allocateDirect((nVar.j() * nVar.g()) / 4);
        }
        this.f7372q.position(0);
    }

    private static q i(int i5, int i6, int i7, int i8, int i9) {
        boolean z4 = i7 == 90 || i7 == 270;
        int i10 = z4 ? i6 : i5;
        if (!z4) {
            i5 = i6;
        }
        return new q(o.a(i10, i5, i8, i9));
    }

    static Matrix k(int i5, int i6, int i7, int i8, int i9) {
        Matrix matrix = new Matrix();
        if (i9 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i5, i6), p117y.q.f21463a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i9);
            matrix.postConcat(p117y.q.c(new RectF(0.0f, 0.0f, i7, i8)));
        }
        return matrix;
    }

    static Rect l(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    private void n(int i5, int i6, int i7, int i8) {
        Matrix matrixK = k(i5, i6, i7, i8, this.f7357b);
        this.f7366k = l(this.f7365j, matrixK);
        this.f7368m.setConcat(this.f7367l, matrixK);
    }

    private void o(n nVar, int i5) {
        q qVar = this.f7363h;
        if (qVar == null) {
            return;
        }
        qVar.m();
        this.f7363h = i(nVar.j(), nVar.g(), i5, this.f7363h.d(), this.f7363h.h());
        if (this.f7359d == 1) {
            ImageWriter imageWriter = this.f7364i;
            if (imageWriter != null) {
                C.a.a(imageWriter);
            }
            this.f7364i = C.a.c(this.f7363h.a(), this.f7363h.h());
        }
    }

    @Override // x.S.a
    public void a(S s5) {
        try {
            n nVarD = d(s5);
            if (nVarD != null) {
                m(nVarD);
            }
        } catch (IllegalStateException e5) {
            O.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e5);
        }
    }

    abstract n d(S s5);

    com.google.common.util.concurrent.f<Void> e(final n nVar) throws Throwable {
        Object obj;
        final Executor executor;
        final f.a aVar;
        boolean z4;
        q qVar;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        n nVar2;
        n nVarM;
        int i5 = this.f7360e ? this.f7357b : 0;
        Object obj2 = this.f7373r;
        synchronized (obj2) {
            try {
                try {
                    executor = this.f7362g;
                    aVar = this.f7356a;
                    z4 = this.f7360e && i5 != this.f7358c;
                    if (z4) {
                        o(nVar, i5);
                    }
                    if (this.f7360e) {
                        h(nVar);
                    }
                    try {
                        qVar = this.f7363h;
                        try {
                            imageWriter = this.f7364i;
                            byteBuffer = this.f7369n;
                            try {
                                byteBuffer2 = this.f7370o;
                                byteBuffer3 = this.f7371p;
                                byteBuffer4 = this.f7372q;
                            } catch (Throwable th) {
                                th = th;
                                obj = obj2;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            obj = obj2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = obj2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    obj = obj2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        if (aVar == null || executor == null || !this.f7374s) {
            return A.n.n(new OperationCanceledException("No analyzer or executor currently set."));
        }
        if (qVar == null) {
            nVar2 = null;
        } else {
            if (this.f7359d == 2) {
                nVarM = ImageProcessingUtil.g(nVar, qVar, byteBuffer, i5, this.f7361f);
            } else {
                if (this.f7359d == 1) {
                    if (this.f7361f) {
                        ImageProcessingUtil.c(nVar);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        nVarM = ImageProcessingUtil.m(nVar, qVar, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i5);
                    }
                }
                nVar2 = null;
            }
            nVar2 = nVarM;
        }
        boolean z5 = nVar2 == null;
        final n nVar3 = z5 ? nVar : nVar2;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.f7373r) {
            if (z4 && !z5) {
                try {
                    n(nVar.j(), nVar.g(), nVar3.j(), nVar3.g());
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            this.f7358c = i5;
            rect.set(this.f7366k);
            matrix.set(this.f7368m);
        }
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: androidx.camera.core.g
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(androidx.concurrent.futures.c.a aVar2) {
                return i.c(this.f7342a, executor, nVar, matrix, nVar3, rect, aVar, aVar2);
            }
        });
    }

    void f() {
        this.f7374s = true;
    }

    abstract void g();

    void j() {
        this.f7374s = false;
        g();
    }

    abstract void m(n nVar);

    void p(Executor executor, f.a aVar) {
        if (aVar == null) {
            g();
        }
        synchronized (this.f7373r) {
            this.f7356a = aVar;
            this.f7362g = executor;
        }
    }

    void q(boolean z4) {
        this.f7361f = z4;
    }

    void r(int i5) {
        this.f7359d = i5;
    }

    void s(boolean z4) {
        this.f7360e = z4;
    }

    void t(q qVar) {
        synchronized (this.f7373r) {
            this.f7363h = qVar;
        }
    }

    void u(int i5) {
        this.f7357b = i5;
    }

    void v(Matrix matrix) {
        synchronized (this.f7373r) {
            this.f7367l = matrix;
            this.f7368m = new Matrix(this.f7367l);
        }
    }

    void w(Rect rect) {
        synchronized (this.f7373r) {
            this.f7365j = rect;
            this.f7366k = new Rect(this.f7365j);
        }
    }
}
