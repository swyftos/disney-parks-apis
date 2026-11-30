package ne;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.m1;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class t {
    private static m1<WeakReference<Interpolator>> b;
    private static final Interpolator a = new LinearInterpolator();
    static oe.c.a c = oe.c.a.a("t", "s", "e", "o", "i", "h", "to", "ti");
    static oe.c.a d = oe.c.a.a("x", "y");

    t() {
    }

    private static WeakReference<Interpolator> a(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (t.class) {
            weakReference = (WeakReference) g().e(i);
        }
        return weakReference;
    }

    private static Interpolator b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorA;
        pointF.x = pe.j.b(pointF.x, -1.0f, 1.0f);
        pointF.y = pe.j.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = pe.j.b(pointF2.x, -1.0f, 1.0f);
        float fB = pe.j.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        int i = pe.l.i(pointF.x, pointF.y, pointF2.x, fB);
        WeakReference<Interpolator> weakReferenceA = be.f.e() ? null : a(i);
        Interpolator interpolator = weakReferenceA != null ? weakReferenceA.get() : null;
        if (weakReferenceA != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorA = z4.a.a(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            interpolatorA = "The Path cannot loop back on itself.".equals(e.getMessage()) ? z4.a.a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!be.f.e()) {
            try {
                h(i, new WeakReference(interpolatorA));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolatorA;
    }

    static <T> qe.a<T> c(oe.c cVar, be.j jVar, float f, n0<T> n0Var, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return e(jVar, cVar, f, n0Var);
        }
        return z ? d(jVar, cVar, f, n0Var) : f(cVar, f, n0Var);
    }

    private static <T> qe.a<T> d(be.j jVar, oe.c cVar, float f, n0<T> n0Var) throws IOException {
        Interpolator interpolatorB;
        T t;
        cVar.n();
        PointF pointFE = null;
        T tA = null;
        T tA2 = null;
        PointF pointFE2 = null;
        PointF pointFE3 = null;
        float fH = 0.0f;
        boolean z = false;
        PointF pointFE4 = null;
        while (cVar.w()) {
            switch (cVar.Y(c)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    fH = (float) cVar.H();
                    break;
                case 1:
                    tA2 = n0Var.a(cVar, f);
                    break;
                case 2:
                    tA = n0Var.a(cVar, f);
                    break;
                case 3:
                    pointFE = s.e(cVar, 1.0f);
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    pointFE4 = s.e(cVar, 1.0f);
                    break;
                case 5:
                    z = cVar.K() == 1;
                    break;
                case 6:
                    pointFE2 = s.e(cVar, f);
                    break;
                case 7:
                    pointFE3 = s.e(cVar, f);
                    break;
                default:
                    cVar.c0();
                    break;
            }
        }
        cVar.u();
        if (z) {
            interpolatorB = a;
            t = tA2;
        } else {
            interpolatorB = (pointFE == null || pointFE4 == null) ? a : b(pointFE, pointFE4);
            t = tA;
        }
        qe.a<T> aVar = new qe.a<>(jVar, tA2, t, interpolatorB, fH, null);
        aVar.o = pointFE2;
        aVar.p = pointFE3;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01e2  */
    private static <T> qe.a<T> e(be.j jVar, oe.c cVar, float f, n0<T> n0Var) throws IOException {
        Interpolator interpolatorB;
        Interpolator interpolatorB2;
        Interpolator interpolatorB3;
        T t;
        Interpolator interpolator;
        PointF pointF;
        qe.a<T> aVar;
        PointF pointF2;
        boolean z;
        float f2;
        cVar.n();
        boolean z2 = false;
        PointF pointFE = null;
        PointF pointFE2 = null;
        PointF pointF3 = null;
        T tA = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointFE3 = null;
        PointF pointFE4 = null;
        float fH = 0.0f;
        T tA2 = null;
        while (cVar.w()) {
            switch (cVar.Y(c)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    fH = (float) cVar.H();
                    break;
                case 1:
                    tA = n0Var.a(cVar, f);
                    break;
                case 2:
                    tA2 = n0Var.a(cVar, f);
                    break;
                case 3:
                    boolean z3 = z2;
                    if (cVar.V() == oe.c.b.BEGIN_OBJECT) {
                        cVar.n();
                        float fH2 = 0.0f;
                        float fH3 = 0.0f;
                        float fH4 = 0.0f;
                        float fH5 = 0.0f;
                        while (cVar.w()) {
                            int iY = cVar.Y(d);
                            if (iY == 0) {
                                pointF2 = pointF5;
                                oe.c.b bVarV = cVar.V();
                                oe.c.b bVar = oe.c.b.NUMBER;
                                if (bVarV == bVar) {
                                    fH4 = (float) cVar.H();
                                    fH2 = fH4;
                                } else {
                                    cVar.b();
                                    fH2 = (float) cVar.H();
                                    fH4 = cVar.V() == bVar ? (float) cVar.H() : fH2;
                                    cVar.q();
                                }
                            } else if (iY != 1) {
                                cVar.c0();
                            } else {
                                oe.c.b bVarV2 = cVar.V();
                                oe.c.b bVar2 = oe.c.b.NUMBER;
                                if (bVarV2 == bVar2) {
                                    pointF2 = pointF5;
                                    fH5 = (float) cVar.H();
                                    fH3 = fH5;
                                } else {
                                    pointF2 = pointF5;
                                    cVar.b();
                                    fH3 = (float) cVar.H();
                                    fH5 = cVar.V() == bVar2 ? (float) cVar.H() : fH3;
                                    cVar.q();
                                }
                            }
                            pointF5 = pointF2;
                        }
                        pointF3 = new PointF(fH2, fH3);
                        pointF4 = new PointF(fH4, fH5);
                        cVar.u();
                    } else {
                        pointFE = s.e(cVar, f);
                    }
                    z2 = z3;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    if (cVar.V() != oe.c.b.BEGIN_OBJECT) {
                        pointFE2 = s.e(cVar, f);
                    } else {
                        cVar.n();
                        float f3 = 0.0f;
                        float f4 = 0.0f;
                        float fH6 = 0.0f;
                        float fH7 = 0.0f;
                        while (cVar.w()) {
                            int iY2 = cVar.Y(d);
                            if (iY2 != 0) {
                                z = z2;
                                if (iY2 != 1) {
                                    cVar.c0();
                                } else {
                                    oe.c.b bVarV3 = cVar.V();
                                    oe.c.b bVar3 = oe.c.b.NUMBER;
                                    if (bVarV3 == bVar3) {
                                        fH7 = (float) cVar.H();
                                        f4 = fH7;
                                    } else {
                                        cVar.b();
                                        PointF pointF7 = pointFE3;
                                        float fH8 = (float) cVar.H();
                                        fH7 = cVar.V() == bVar3 ? (float) cVar.H() : fH8;
                                        cVar.q();
                                        pointFE3 = pointF7;
                                        f4 = fH8;
                                    }
                                }
                            } else {
                                z = z2;
                                PointF pointF8 = pointFE3;
                                oe.c.b bVarV4 = cVar.V();
                                oe.c.b bVar4 = oe.c.b.NUMBER;
                                if (bVarV4 == bVar4) {
                                    pointFE3 = pointF8;
                                    fH6 = (float) cVar.H();
                                    f3 = fH6;
                                } else {
                                    pointFE3 = pointF8;
                                    cVar.b();
                                    float fH9 = (float) cVar.H();
                                    if (cVar.V() == bVar4) {
                                        f2 = fH9;
                                        fH6 = (float) cVar.H();
                                    } else {
                                        f2 = fH9;
                                        fH6 = f2;
                                    }
                                    cVar.q();
                                    f3 = f2;
                                }
                            }
                            z2 = z;
                        }
                        PointF pointF9 = new PointF(f3, f4);
                        PointF pointF10 = new PointF(fH6, fH7);
                        cVar.u();
                        pointF6 = pointF10;
                        pointF5 = pointF9;
                    }
                    break;
                case 5:
                    z2 = cVar.K() == 1;
                    break;
                case 6:
                    pointFE3 = s.e(cVar, f);
                    break;
                case 7:
                    pointFE4 = s.e(cVar, f);
                    break;
                default:
                    cVar.c0();
                    break;
            }
        }
        boolean z4 = z2;
        PointF pointF11 = pointF5;
        cVar.u();
        if (z4) {
            interpolator = a;
            t = tA;
        } else {
            if (pointFE == null || pointFE2 == null) {
                if (pointF3 == null || pointF4 == null || pointF11 == null || pointF6 == null) {
                    interpolatorB = a;
                } else {
                    interpolatorB2 = b(pointF3, pointF11);
                    interpolatorB3 = b(pointF4, pointF6);
                    t = tA2;
                    interpolator = null;
                }
                if (interpolatorB2 != null || interpolatorB3 == null) {
                    pointF = pointFE4;
                    aVar = new qe.a<>(jVar, tA, t, interpolator, fH, null);
                } else {
                    pointF = pointFE4;
                    aVar = new qe.a<>(jVar, tA, t, interpolatorB2, interpolatorB3, fH, null);
                }
                aVar.o = pointFE3;
                aVar.p = pointF;
                return aVar;
            }
            interpolatorB = b(pointFE, pointFE2);
            interpolator = interpolatorB;
            t = tA2;
        }
        interpolatorB2 = null;
        interpolatorB3 = null;
        if (interpolatorB2 != null) {
            pointF = pointFE4;
            aVar = new qe.a<>(jVar, tA, t, interpolator, fH, null);
        } else {
            pointF = pointFE4;
            aVar = new qe.a<>(jVar, tA, t, interpolator, fH, null);
        }
        aVar.o = pointFE3;
        aVar.p = pointF;
        return aVar;
    }

    private static <T> qe.a<T> f(oe.c cVar, float f, n0<T> n0Var) throws IOException {
        return new qe.a<>(n0Var.a(cVar, f));
    }

    private static m1<WeakReference<Interpolator>> g() {
        if (b == null) {
            b = new m1<>();
        }
        return b;
    }

    private static void h(int i, WeakReference<Interpolator> weakReference) {
        synchronized (t.class) {
            b.k(i, weakReference);
        }
    }
}
