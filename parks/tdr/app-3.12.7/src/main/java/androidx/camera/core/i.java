package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.core.os.OperationCanceledException;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import p261u.M;
import p261u.O;
import p300x.S;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: ImageAnalysisAbstractAnalyzer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class i implements S.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f.a f16708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f16709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f16710c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f16712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f16713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Executor f16714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q f16715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageWriter f16716i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ByteBuffer f16721n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ByteBuffer f16722o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ByteBuffer f16723p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ByteBuffer f16724q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f16711d = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f16717j = new Rect();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f16718k = new Rect();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Matrix f16719l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Matrix f16720m = new Matrix();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f16725r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f16726s = true;

    i() {
    }

    public static /* synthetic */ void b(i iVar, n nVar, Matrix matrix, n nVar2, Rect rect, f.a aVar, androidx.concurrent.futures.c.a aVar2) {
        if (!iVar.f16726s) {
            aVar2.f(new OperationCanceledException("ImageAnalysis is detached"));
            return;
        }
        r rVar = new r(nVar2, M.e(nVar.K0().b(), nVar.K0().c(), iVar.f16712e ? 0 : iVar.f16709b, matrix));
        if (!rect.isEmpty()) {
            rVar.Q(rect);
        }
        aVar.b(rVar);
        aVar2.c(null);
    }

    public static /* synthetic */ Object c(final i iVar, Executor executor, final n nVar, final Matrix matrix, final n nVar2, final Rect rect, final f.a aVar, final androidx.concurrent.futures.c.a aVar2) {
        iVar.getClass();
        executor.execute(new Runnable() { // from class: androidx.camera.core.h
            @Override // java.lang.Runnable
            public final void run() {
                i.b(this.f16701a, nVar, matrix, nVar2, rect, aVar, aVar2);
            }
        });
        return "analyzeImage";
    }

    private void h(n nVar) {
        if (this.f16711d != 1) {
            if (this.f16711d == 2 && this.f16721n == null) {
                this.f16721n = ByteBuffer.allocateDirect(nVar.j() * nVar.g() * 4);
                return;
            }
            return;
        }
        if (this.f16722o == null) {
            this.f16722o = ByteBuffer.allocateDirect(nVar.j() * nVar.g());
        }
        this.f16722o.position(0);
        if (this.f16723p == null) {
            this.f16723p = ByteBuffer.allocateDirect((nVar.j() * nVar.g()) / 4);
        }
        this.f16723p.position(0);
        if (this.f16724q == null) {
            this.f16724q = ByteBuffer.allocateDirect((nVar.j() * nVar.g()) / 4);
        }
        this.f16724q.position(0);
    }

    private static q i(int i10, int i11, int i12, int i13, int i14) {
        boolean z10 = i12 == 90 || i12 == 270;
        int i15 = z10 ? i11 : i10;
        if (!z10) {
            i10 = i11;
        }
        return new q(o.a(i15, i10, i13, i14));
    }

    static Matrix k(int i10, int i11, int i12, int i13, int i14) {
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i10, i11), p313y.q.f60793a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i14);
            matrix.postConcat(p313y.q.c(new RectF(0.0f, 0.0f, i12, i13)));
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

    private void n(int i10, int i11, int i12, int i13) {
        Matrix matrixK = k(i10, i11, i12, i13, this.f16709b);
        this.f16718k = l(this.f16717j, matrixK);
        this.f16720m.setConcat(this.f16719l, matrixK);
    }

    private void o(n nVar, int i10) {
        q qVar = this.f16715h;
        if (qVar == null) {
            return;
        }
        qVar.m();
        this.f16715h = i(nVar.j(), nVar.g(), i10, this.f16715h.d(), this.f16715h.h());
        if (this.f16711d == 1) {
            ImageWriter imageWriter = this.f16716i;
            if (imageWriter != null) {
                C.a.a(imageWriter);
            }
            this.f16716i = C.a.c(this.f16715h.a(), this.f16715h.h());
        }
    }

    @Override // x.S.a
    public void a(S s10) {
        try {
            n nVarD = d(s10);
            if (nVarD != null) {
                m(nVarD);
            }
        } catch (IllegalStateException e10) {
            O.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e10);
        }
    }

    abstract n d(S s10);

    com.google.common.util.concurrent.f<Void> e(final n nVar) throws Throwable {
        Object obj;
        final Executor executor;
        final f.a aVar;
        boolean z10;
        q qVar;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        n nVar2;
        n nVarM;
        int i10 = this.f16712e ? this.f16709b : 0;
        Object obj2 = this.f16725r;
        synchronized (obj2) {
            try {
                try {
                    executor = this.f16714g;
                    aVar = this.f16708a;
                    z10 = this.f16712e && i10 != this.f16710c;
                    if (z10) {
                        o(nVar, i10);
                    }
                    if (this.f16712e) {
                        h(nVar);
                    }
                    try {
                        qVar = this.f16715h;
                        try {
                            imageWriter = this.f16716i;
                            byteBuffer = this.f16721n;
                            try {
                                byteBuffer2 = this.f16722o;
                                byteBuffer3 = this.f16723p;
                                byteBuffer4 = this.f16724q;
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
        if (aVar == null || executor == null || !this.f16726s) {
            return A.n.n(new OperationCanceledException("No analyzer or executor currently set."));
        }
        if (qVar == null) {
            nVar2 = null;
        } else {
            if (this.f16711d == 2) {
                nVarM = ImageProcessingUtil.g(nVar, qVar, byteBuffer, i10, this.f16713f);
            } else {
                if (this.f16711d == 1) {
                    if (this.f16713f) {
                        ImageProcessingUtil.c(nVar);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        nVarM = ImageProcessingUtil.m(nVar, qVar, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i10);
                    }
                }
                nVar2 = null;
            }
            nVar2 = nVarM;
        }
        boolean z11 = nVar2 == null;
        final n nVar3 = z11 ? nVar : nVar2;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.f16725r) {
            if (z10 && !z11) {
                try {
                    n(nVar.j(), nVar.g(), nVar3.j(), nVar3.g());
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            this.f16710c = i10;
            rect.set(this.f16718k);
            matrix.set(this.f16720m);
        }
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: androidx.camera.core.g
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(androidx.concurrent.futures.c.a aVar2) {
                return i.c(this.f16694a, executor, nVar, matrix, nVar3, rect, aVar, aVar2);
            }
        });
    }

    void f() {
        this.f16726s = true;
    }

    abstract void g();

    void j() {
        this.f16726s = false;
        g();
    }

    abstract void m(n nVar);

    void p(Executor executor, f.a aVar) {
        if (aVar == null) {
            g();
        }
        synchronized (this.f16725r) {
            this.f16708a = aVar;
            this.f16714g = executor;
        }
    }

    void q(boolean z10) {
        this.f16713f = z10;
    }

    void r(int i10) {
        this.f16711d = i10;
    }

    void s(boolean z10) {
        this.f16712e = z10;
    }

    void t(q qVar) {
        synchronized (this.f16725r) {
            this.f16715h = qVar;
        }
    }

    void u(int i10) {
        this.f16709b = i10;
    }

    void v(Matrix matrix) {
        synchronized (this.f16725r) {
            this.f16719l = matrix;
            this.f16720m = new Matrix(this.f16719l);
        }
    }

    void w(Rect rect) {
        synchronized (this.f16725r) {
            this.f16717j = rect;
            this.f16718k = new Rect(this.f16717j);
        }
    }
}
