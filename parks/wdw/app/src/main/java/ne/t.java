package ne;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.m1;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes24.dex */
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
        float fK = 0.0f;
        boolean z = false;
        PointF pointFE4 = null;
        while (cVar.F()) {
            switch (cVar.d0(c)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    fK = (float) cVar.K();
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
                    z = cVar.M() == 1;
                    break;
                case 6:
                    pointFE2 = s.e(cVar, f);
                    break;
                case 7:
                    pointFE3 = s.e(cVar, f);
                    break;
                default:
                    cVar.j0();
                    break;
            }
        }
        cVar.E();
        if (z) {
            interpolatorB = a;
            t = tA2;
        } else {
            interpolatorB = (pointFE == null || pointFE4 == null) ? a : b(pointFE, pointFE4);
            t = tA;
        }
        qe.a<T> aVar = new qe.a<>(jVar, tA2, t, interpolatorB, fK, null);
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
        float fK = 0.0f;
        T tA2 = null;
        while (cVar.F()) {
            switch (cVar.d0(c)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    fK = (float) cVar.K();
                    break;
                case 1:
                    tA = n0Var.a(cVar, f);
                    break;
                case 2:
                    tA2 = n0Var.a(cVar, f);
                    break;
                case 3:
                    boolean z3 = z2;
                    if (cVar.X() == oe.c.b.BEGIN_OBJECT) {
                        cVar.n();
                        float fK2 = 0.0f;
                        float fK3 = 0.0f;
                        float fK4 = 0.0f;
                        float fK5 = 0.0f;
                        while (cVar.F()) {
                            int iD0 = cVar.d0(d);
                            if (iD0 == 0) {
                                pointF2 = pointF5;
                                oe.c.b bVarX = cVar.X();
                                oe.c.b bVar = oe.c.b.NUMBER;
                                if (bVarX == bVar) {
                                    fK4 = (float) cVar.K();
                                    fK2 = fK4;
                                } else {
                                    cVar.b();
                                    fK2 = (float) cVar.K();
                                    fK4 = cVar.X() == bVar ? (float) cVar.K() : fK2;
                                    cVar.q();
                                }
                            } else if (iD0 != 1) {
                                cVar.j0();
                            } else {
                                oe.c.b bVarX2 = cVar.X();
                                oe.c.b bVar2 = oe.c.b.NUMBER;
                                if (bVarX2 == bVar2) {
                                    pointF2 = pointF5;
                                    fK5 = (float) cVar.K();
                                    fK3 = fK5;
                                } else {
                                    pointF2 = pointF5;
                                    cVar.b();
                                    fK3 = (float) cVar.K();
                                    fK5 = cVar.X() == bVar2 ? (float) cVar.K() : fK3;
                                    cVar.q();
                                }
                            }
                            pointF5 = pointF2;
                        }
                        pointF3 = new PointF(fK2, fK3);
                        pointF4 = new PointF(fK4, fK5);
                        cVar.E();
                    } else {
                        pointFE = s.e(cVar, f);
                    }
                    z2 = z3;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    if (cVar.X() != oe.c.b.BEGIN_OBJECT) {
                        pointFE2 = s.e(cVar, f);
                    } else {
                        cVar.n();
                        float f3 = 0.0f;
                        float f4 = 0.0f;
                        float fK6 = 0.0f;
                        float fK7 = 0.0f;
                        while (cVar.F()) {
                            int iD1 = cVar.d0(d);
                            if (iD1 != 0) {
                                z = z2;
                                if (iD1 != 1) {
                                    cVar.j0();
                                } else {
                                    oe.c.b bVarX3 = cVar.X();
                                    oe.c.b bVar3 = oe.c.b.NUMBER;
                                    if (bVarX3 == bVar3) {
                                        fK7 = (float) cVar.K();
                                        f4 = fK7;
                                    } else {
                                        cVar.b();
                                        PointF pointF7 = pointFE3;
                                        float fK8 = (float) cVar.K();
                                        fK7 = cVar.X() == bVar3 ? (float) cVar.K() : fK8;
                                        cVar.q();
                                        pointFE3 = pointF7;
                                        f4 = fK8;
                                    }
                                }
                            } else {
                                z = z2;
                                PointF pointF8 = pointFE3;
                                oe.c.b bVarX4 = cVar.X();
                                oe.c.b bVar4 = oe.c.b.NUMBER;
                                if (bVarX4 == bVar4) {
                                    pointFE3 = pointF8;
                                    fK6 = (float) cVar.K();
                                    f3 = fK6;
                                } else {
                                    pointFE3 = pointF8;
                                    cVar.b();
                                    float fK9 = (float) cVar.K();
                                    if (cVar.X() == bVar4) {
                                        f2 = fK9;
                                        fK6 = (float) cVar.K();
                                    } else {
                                        f2 = fK9;
                                        fK6 = f2;
                                    }
                                    cVar.q();
                                    f3 = f2;
                                }
                            }
                            z2 = z;
                        }
                        PointF pointF9 = new PointF(f3, f4);
                        PointF pointF10 = new PointF(fK6, fK7);
                        cVar.E();
                        pointF6 = pointF10;
                        pointF5 = pointF9;
                    }
                    break;
                case 5:
                    z2 = cVar.M() == 1;
                    break;
                case 6:
                    pointFE3 = s.e(cVar, f);
                    break;
                case 7:
                    pointFE4 = s.e(cVar, f);
                    break;
                default:
                    cVar.j0();
                    break;
            }
        }
        boolean z4 = z2;
        PointF pointF11 = pointF5;
        cVar.E();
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
                    aVar = new qe.a<>(jVar, tA, t, interpolator, fK, null);
                } else {
                    pointF = pointFE4;
                    aVar = new qe.a<>(jVar, tA, t, interpolatorB2, interpolatorB3, fK, null);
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
            aVar = new qe.a<>(jVar, tA, t, interpolator, fK, null);
        } else {
            pointF = pointFE4;
            aVar = new qe.a<>(jVar, tA, t, interpolator, fK, null);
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
