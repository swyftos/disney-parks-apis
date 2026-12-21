package p303x2;

import S.l;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;
import p173n2.d;
import p184o0.a;
import p314y0.e;
import p316y2.c;
import p329z2.g;
import p329z2.h;

/* JADX INFO: compiled from: KeyframeParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l<WeakReference<Interpolator>> f60356b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Interpolator f60355a = new LinearInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static c.a f60357c = c.a.a("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static c.a f60358d = c.a.a("x", "y");

    q() {
    }

    private static WeakReference<Interpolator> a(int i10) {
        WeakReference<Interpolator> weakReferenceG;
        synchronized (q.class) {
            weakReferenceG = g().g(i10);
        }
        return weakReferenceG;
    }

    private static Interpolator b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorA;
        pointF.x = g.c(pointF.x, -1.0f, 1.0f);
        pointF.y = g.c(pointF.y, -100.0f, 100.0f);
        pointF2.x = g.c(pointF2.x, -1.0f, 1.0f);
        float fC = g.c(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fC;
        int i10 = h.i(pointF.x, pointF.y, pointF2.x, fC);
        WeakReference<Interpolator> weakReferenceA = a(i10);
        Interpolator interpolator = weakReferenceA != null ? weakReferenceA.get() : null;
        if (weakReferenceA != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorA = a.a(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e10) {
            interpolatorA = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? a.a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        try {
            h(i10, new WeakReference(interpolatorA));
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return interpolatorA;
    }

    static <T> A2.a<T> c(c cVar, d dVar, float f10, J<T> j10, boolean z10, boolean z11) throws IOException {
        if (z10 && z11) {
            return e(dVar, cVar, f10, j10);
        }
        return z10 ? d(dVar, cVar, f10, j10) : f(cVar, f10, j10);
    }

    private static <T> A2.a<T> d(d dVar, c cVar, float f10, J<T> j10) throws IOException {
        Interpolator interpolatorB;
        T t10;
        cVar.h();
        PointF pointFE = null;
        T tA = null;
        T tA2 = null;
        PointF pointFE2 = null;
        PointF pointFE3 = null;
        float fI = 0.0f;
        boolean z10 = false;
        PointF pointFE4 = null;
        while (cVar.D()) {
            switch (cVar.X(f60357c)) {
                case 0:
                    fI = (float) cVar.I();
                    break;
                case 1:
                    tA2 = j10.a(cVar, f10);
                    break;
                case 2:
                    tA = j10.a(cVar, f10);
                    break;
                case 3:
                    pointFE = p.e(cVar, 1.0f);
                    break;
                case 4:
                    pointFE4 = p.e(cVar, 1.0f);
                    break;
                case 5:
                    z10 = cVar.K() == 1;
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    pointFE2 = p.e(cVar, f10);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    pointFE3 = p.e(cVar, f10);
                    break;
                default:
                    cVar.c0();
                    break;
            }
        }
        cVar.k();
        if (z10) {
            interpolatorB = f60355a;
            t10 = tA2;
        } else {
            interpolatorB = (pointFE == null || pointFE4 == null) ? f60355a : b(pointFE, pointFE4);
            t10 = tA;
        }
        A2.a<T> aVar = new A2.a<>(dVar, tA2, t10, interpolatorB, fI, null);
        aVar.f117o = pointFE2;
        aVar.f118p = pointFE3;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01e2  */
    private static <T> A2.a<T> e(d dVar, c cVar, float f10, J<T> j10) throws IOException {
        Interpolator interpolatorB;
        Interpolator interpolatorB2;
        Interpolator interpolatorB3;
        T t10;
        Interpolator interpolator;
        PointF pointF;
        A2.a<T> aVar;
        PointF pointF2;
        boolean z10;
        float f11;
        cVar.h();
        boolean z11 = false;
        PointF pointFE = null;
        PointF pointFE2 = null;
        PointF pointF3 = null;
        T tA = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointFE3 = null;
        PointF pointFE4 = null;
        float fI = 0.0f;
        T tA2 = null;
        while (cVar.D()) {
            switch (cVar.X(f60357c)) {
                case 0:
                    fI = (float) cVar.I();
                    break;
                case 1:
                    tA = j10.a(cVar, f10);
                    break;
                case 2:
                    tA2 = j10.a(cVar, f10);
                    break;
                case 3:
                    boolean z12 = z11;
                    if (cVar.U() == c.b.BEGIN_OBJECT) {
                        cVar.h();
                        float fI2 = 0.0f;
                        float fI3 = 0.0f;
                        float fI4 = 0.0f;
                        float fI5 = 0.0f;
                        while (cVar.D()) {
                            int iX = cVar.X(f60358d);
                            if (iX == 0) {
                                pointF2 = pointF5;
                                c.b bVarU = cVar.U();
                                c.b bVar = c.b.NUMBER;
                                if (bVarU == bVar) {
                                    fI4 = (float) cVar.I();
                                    fI2 = fI4;
                                } else {
                                    cVar.c();
                                    fI2 = (float) cVar.I();
                                    fI4 = cVar.U() == bVar ? (float) cVar.I() : fI2;
                                    cVar.i();
                                }
                            } else if (iX != 1) {
                                cVar.c0();
                            } else {
                                c.b bVarU2 = cVar.U();
                                c.b bVar2 = c.b.NUMBER;
                                if (bVarU2 == bVar2) {
                                    pointF2 = pointF5;
                                    fI5 = (float) cVar.I();
                                    fI3 = fI5;
                                } else {
                                    pointF2 = pointF5;
                                    cVar.c();
                                    fI3 = (float) cVar.I();
                                    fI5 = cVar.U() == bVar2 ? (float) cVar.I() : fI3;
                                    cVar.i();
                                }
                            }
                            pointF5 = pointF2;
                        }
                        pointF3 = new PointF(fI2, fI3);
                        pointF4 = new PointF(fI4, fI5);
                        cVar.k();
                    } else {
                        pointFE = p.e(cVar, f10);
                    }
                    z11 = z12;
                    break;
                case 4:
                    if (cVar.U() != c.b.BEGIN_OBJECT) {
                        pointFE2 = p.e(cVar, f10);
                    } else {
                        cVar.h();
                        float f12 = 0.0f;
                        float f13 = 0.0f;
                        float fI6 = 0.0f;
                        float fI7 = 0.0f;
                        while (cVar.D()) {
                            int iX2 = cVar.X(f60358d);
                            if (iX2 != 0) {
                                z10 = z11;
                                if (iX2 != 1) {
                                    cVar.c0();
                                } else {
                                    c.b bVarU3 = cVar.U();
                                    c.b bVar3 = c.b.NUMBER;
                                    if (bVarU3 == bVar3) {
                                        fI7 = (float) cVar.I();
                                        f13 = fI7;
                                    } else {
                                        cVar.c();
                                        PointF pointF7 = pointFE3;
                                        float fI8 = (float) cVar.I();
                                        fI7 = cVar.U() == bVar3 ? (float) cVar.I() : fI8;
                                        cVar.i();
                                        pointFE3 = pointF7;
                                        f13 = fI8;
                                    }
                                }
                            } else {
                                z10 = z11;
                                PointF pointF8 = pointFE3;
                                c.b bVarU4 = cVar.U();
                                c.b bVar4 = c.b.NUMBER;
                                if (bVarU4 == bVar4) {
                                    pointFE3 = pointF8;
                                    fI6 = (float) cVar.I();
                                    f12 = fI6;
                                } else {
                                    pointFE3 = pointF8;
                                    cVar.c();
                                    float fI9 = (float) cVar.I();
                                    if (cVar.U() == bVar4) {
                                        f11 = fI9;
                                        fI6 = (float) cVar.I();
                                    } else {
                                        f11 = fI9;
                                        fI6 = f11;
                                    }
                                    cVar.i();
                                    f12 = f11;
                                }
                            }
                            z11 = z10;
                        }
                        PointF pointF9 = new PointF(f12, f13);
                        PointF pointF10 = new PointF(fI6, fI7);
                        cVar.k();
                        pointF6 = pointF10;
                        pointF5 = pointF9;
                    }
                    break;
                case 5:
                    z11 = cVar.K() == 1;
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    pointFE3 = p.e(cVar, f10);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    pointFE4 = p.e(cVar, f10);
                    break;
                default:
                    cVar.c0();
                    break;
            }
        }
        boolean z13 = z11;
        PointF pointF11 = pointF5;
        cVar.k();
        if (z13) {
            interpolator = f60355a;
            t10 = tA;
        } else {
            if (pointFE == null || pointFE2 == null) {
                if (pointF3 == null || pointF4 == null || pointF11 == null || pointF6 == null) {
                    interpolatorB = f60355a;
                } else {
                    interpolatorB2 = b(pointF3, pointF11);
                    interpolatorB3 = b(pointF4, pointF6);
                    t10 = tA2;
                    interpolator = null;
                }
                if (interpolatorB2 != null || interpolatorB3 == null) {
                    pointF = pointFE4;
                    aVar = new A2.a<>(dVar, tA, t10, interpolator, fI, null);
                } else {
                    pointF = pointFE4;
                    aVar = new A2.a<>(dVar, tA, t10, interpolatorB2, interpolatorB3, fI, null);
                }
                aVar.f117o = pointFE3;
                aVar.f118p = pointF;
                return aVar;
            }
            interpolatorB = b(pointFE, pointFE2);
            interpolator = interpolatorB;
            t10 = tA2;
        }
        interpolatorB2 = null;
        interpolatorB3 = null;
        if (interpolatorB2 != null) {
            pointF = pointFE4;
            aVar = new A2.a<>(dVar, tA, t10, interpolator, fI, null);
        } else {
            pointF = pointFE4;
            aVar = new A2.a<>(dVar, tA, t10, interpolator, fI, null);
        }
        aVar.f117o = pointFE3;
        aVar.f118p = pointF;
        return aVar;
    }

    private static <T> A2.a<T> f(c cVar, float f10, J<T> j10) throws IOException {
        return new A2.a<>(j10.a(cVar, f10));
    }

    private static l<WeakReference<Interpolator>> g() {
        if (f60356b == null) {
            f60356b = new l<>();
        }
        return f60356b;
    }

    private static void h(int i10, WeakReference<Interpolator> weakReference) {
        synchronized (q.class) {
            f60356b.o(i10, weakReference);
        }
    }
}
