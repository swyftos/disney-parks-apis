package p120y2;

import A2.g;
import A2.h;
import S.l;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;
import p072o2.d;
import p075p0.a;
import p123z0.e;
import p125z2.c;

/* JADX INFO: compiled from: KeyframeParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l<WeakReference<Interpolator>> f21712b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Interpolator f21711a = new LinearInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static c.a f21713c = c.a.a("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static c.a f21714d = c.a.a("x", "y");

    q() {
    }

    private static WeakReference<Interpolator> a(int i5) {
        WeakReference<Interpolator> weakReferenceG;
        synchronized (q.class) {
            weakReferenceG = g().g(i5);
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
        int i5 = h.i(pointF.x, pointF.y, pointF2.x, fC);
        WeakReference<Interpolator> weakReferenceA = a(i5);
        Interpolator interpolator = weakReferenceA != null ? weakReferenceA.get() : null;
        if (weakReferenceA != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorA = a.a(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e5) {
            interpolatorA = "The Path cannot loop back on itself.".equals(e5.getMessage()) ? a.a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        try {
            h(i5, new WeakReference(interpolatorA));
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return interpolatorA;
    }

    static <T> B2.a<T> c(c cVar, d dVar, float f5, J<T> j5, boolean z4, boolean z5) throws IOException {
        if (z4 && z5) {
            return e(dVar, cVar, f5, j5);
        }
        return z4 ? d(dVar, cVar, f5, j5) : f(cVar, f5, j5);
    }

    private static <T> B2.a<T> d(d dVar, c cVar, float f5, J<T> j5) throws IOException {
        Interpolator interpolatorB;
        T t5;
        cVar.h();
        PointF pointFE = null;
        T tA = null;
        T tA2 = null;
        PointF pointFE2 = null;
        PointF pointFE3 = null;
        float fO = 0.0f;
        boolean z4 = false;
        PointF pointFE4 = null;
        while (cVar.E()) {
            switch (cVar.Z(f21713c)) {
                case 0:
                    fO = (float) cVar.O();
                    break;
                case 1:
                    tA2 = j5.a(cVar, f5);
                    break;
                case 2:
                    tA = j5.a(cVar, f5);
                    break;
                case 3:
                    pointFE = p.e(cVar, 1.0f);
                    break;
                case 4:
                    pointFE4 = p.e(cVar, 1.0f);
                    break;
                case 5:
                    z4 = cVar.P() == 1;
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    pointFE2 = p.e(cVar, f5);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    pointFE3 = p.e(cVar, f5);
                    break;
                default:
                    cVar.j0();
                    break;
            }
        }
        cVar.k();
        if (z4) {
            interpolatorB = f21711a;
            t5 = tA2;
        } else {
            interpolatorB = (pointFE == null || pointFE4 == null) ? f21711a : b(pointFE, pointFE4);
            t5 = tA;
        }
        B2.a<T> aVar = new B2.a<>(dVar, tA2, t5, interpolatorB, fO, null);
        aVar.f223o = pointFE2;
        aVar.f224p = pointFE3;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01e2  */
    private static <T> B2.a<T> e(d dVar, c cVar, float f5, J<T> j5) throws IOException {
        Interpolator interpolatorB;
        Interpolator interpolatorB2;
        Interpolator interpolatorB3;
        T t5;
        Interpolator interpolator;
        PointF pointF;
        B2.a<T> aVar;
        PointF pointF2;
        boolean z4;
        float f6;
        cVar.h();
        boolean z5 = false;
        PointF pointFE = null;
        PointF pointFE2 = null;
        PointF pointF3 = null;
        T tA = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointFE3 = null;
        PointF pointFE4 = null;
        float fO = 0.0f;
        T tA2 = null;
        while (cVar.E()) {
            switch (cVar.Z(f21713c)) {
                case 0:
                    fO = (float) cVar.O();
                    break;
                case 1:
                    tA = j5.a(cVar, f5);
                    break;
                case 2:
                    tA2 = j5.a(cVar, f5);
                    break;
                case 3:
                    boolean z6 = z5;
                    if (cVar.U() == c.b.BEGIN_OBJECT) {
                        cVar.h();
                        float fO2 = 0.0f;
                        float fO3 = 0.0f;
                        float fO4 = 0.0f;
                        float fO5 = 0.0f;
                        while (cVar.E()) {
                            int iZ = cVar.Z(f21714d);
                            if (iZ == 0) {
                                pointF2 = pointF5;
                                c.b bVarU = cVar.U();
                                c.b bVar = c.b.NUMBER;
                                if (bVarU == bVar) {
                                    fO4 = (float) cVar.O();
                                    fO2 = fO4;
                                } else {
                                    cVar.c();
                                    fO2 = (float) cVar.O();
                                    fO4 = cVar.U() == bVar ? (float) cVar.O() : fO2;
                                    cVar.i();
                                }
                            } else if (iZ != 1) {
                                cVar.j0();
                            } else {
                                c.b bVarU2 = cVar.U();
                                c.b bVar2 = c.b.NUMBER;
                                if (bVarU2 == bVar2) {
                                    pointF2 = pointF5;
                                    fO5 = (float) cVar.O();
                                    fO3 = fO5;
                                } else {
                                    pointF2 = pointF5;
                                    cVar.c();
                                    fO3 = (float) cVar.O();
                                    fO5 = cVar.U() == bVar2 ? (float) cVar.O() : fO3;
                                    cVar.i();
                                }
                            }
                            pointF5 = pointF2;
                        }
                        pointF3 = new PointF(fO2, fO3);
                        pointF4 = new PointF(fO4, fO5);
                        cVar.k();
                    } else {
                        pointFE = p.e(cVar, f5);
                    }
                    z5 = z6;
                    break;
                case 4:
                    if (cVar.U() != c.b.BEGIN_OBJECT) {
                        pointFE2 = p.e(cVar, f5);
                    } else {
                        cVar.h();
                        float f7 = 0.0f;
                        float f8 = 0.0f;
                        float fO6 = 0.0f;
                        float fO7 = 0.0f;
                        while (cVar.E()) {
                            int iZ2 = cVar.Z(f21714d);
                            if (iZ2 != 0) {
                                z4 = z5;
                                if (iZ2 != 1) {
                                    cVar.j0();
                                } else {
                                    c.b bVarU3 = cVar.U();
                                    c.b bVar3 = c.b.NUMBER;
                                    if (bVarU3 == bVar3) {
                                        fO7 = (float) cVar.O();
                                        f8 = fO7;
                                    } else {
                                        cVar.c();
                                        PointF pointF7 = pointFE3;
                                        float fO8 = (float) cVar.O();
                                        fO7 = cVar.U() == bVar3 ? (float) cVar.O() : fO8;
                                        cVar.i();
                                        pointFE3 = pointF7;
                                        f8 = fO8;
                                    }
                                }
                            } else {
                                z4 = z5;
                                PointF pointF8 = pointFE3;
                                c.b bVarU4 = cVar.U();
                                c.b bVar4 = c.b.NUMBER;
                                if (bVarU4 == bVar4) {
                                    pointFE3 = pointF8;
                                    fO6 = (float) cVar.O();
                                    f7 = fO6;
                                } else {
                                    pointFE3 = pointF8;
                                    cVar.c();
                                    float fO9 = (float) cVar.O();
                                    if (cVar.U() == bVar4) {
                                        f6 = fO9;
                                        fO6 = (float) cVar.O();
                                    } else {
                                        f6 = fO9;
                                        fO6 = f6;
                                    }
                                    cVar.i();
                                    f7 = f6;
                                }
                            }
                            z5 = z4;
                        }
                        PointF pointF9 = new PointF(f7, f8);
                        PointF pointF10 = new PointF(fO6, fO7);
                        cVar.k();
                        pointF6 = pointF10;
                        pointF5 = pointF9;
                    }
                    break;
                case 5:
                    z5 = cVar.P() == 1;
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    pointFE3 = p.e(cVar, f5);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    pointFE4 = p.e(cVar, f5);
                    break;
                default:
                    cVar.j0();
                    break;
            }
        }
        boolean z7 = z5;
        PointF pointF11 = pointF5;
        cVar.k();
        if (z7) {
            interpolator = f21711a;
            t5 = tA;
        } else {
            if (pointFE == null || pointFE2 == null) {
                if (pointF3 == null || pointF4 == null || pointF11 == null || pointF6 == null) {
                    interpolatorB = f21711a;
                } else {
                    interpolatorB2 = b(pointF3, pointF11);
                    interpolatorB3 = b(pointF4, pointF6);
                    t5 = tA2;
                    interpolator = null;
                }
                if (interpolatorB2 != null || interpolatorB3 == null) {
                    pointF = pointFE4;
                    aVar = new B2.a<>(dVar, tA, t5, interpolator, fO, null);
                } else {
                    pointF = pointFE4;
                    aVar = new B2.a<>(dVar, tA, t5, interpolatorB2, interpolatorB3, fO, null);
                }
                aVar.f223o = pointFE3;
                aVar.f224p = pointF;
                return aVar;
            }
            interpolatorB = b(pointFE, pointFE2);
            interpolator = interpolatorB;
            t5 = tA2;
        }
        interpolatorB2 = null;
        interpolatorB3 = null;
        if (interpolatorB2 != null) {
            pointF = pointFE4;
            aVar = new B2.a<>(dVar, tA, t5, interpolator, fO, null);
        } else {
            pointF = pointFE4;
            aVar = new B2.a<>(dVar, tA, t5, interpolator, fO, null);
        }
        aVar.f223o = pointFE3;
        aVar.f224p = pointF;
        return aVar;
    }

    private static <T> B2.a<T> f(c cVar, float f5, J<T> j5) throws IOException {
        return new B2.a<>(j5.a(cVar, f5));
    }

    private static l<WeakReference<Interpolator>> g() {
        if (f21712b == null) {
            f21712b = new l<>();
        }
        return f21712b;
    }

    private static void h(int i5, WeakReference<Interpolator> weakReference) {
        synchronized (q.class) {
            f21712b.o(i5, weakReference);
        }
    }
}
