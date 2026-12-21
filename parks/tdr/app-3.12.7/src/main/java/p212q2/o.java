package p212q2;

import A2.c;
import A2.d;
import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import p173n2.j;
import p251t2.l;
import p277v2.a;

/* JADX INFO: compiled from: TransformKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f50320a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f50321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f50322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f50323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f50324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a<PointF, PointF> f50325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a<?, PointF> f50326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a<d, d> f50327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a<Float, Float> f50328i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a<Integer, Integer> f50329j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f50330k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f50331l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private a<?, Float> f50332m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a<?, Float> f50333n;

    public o(l lVar) {
        this.f50325f = lVar.c() == null ? null : lVar.c().a();
        this.f50326g = lVar.f() == null ? null : lVar.f().a();
        this.f50327h = lVar.h() == null ? null : lVar.h().a();
        this.f50328i = lVar.g() == null ? null : lVar.g().a();
        c cVar = lVar.i() == null ? null : (c) lVar.i().a();
        this.f50330k = cVar;
        if (cVar != null) {
            this.f50321b = new Matrix();
            this.f50322c = new Matrix();
            this.f50323d = new Matrix();
            this.f50324e = new float[9];
        } else {
            this.f50321b = null;
            this.f50322c = null;
            this.f50323d = null;
            this.f50324e = null;
        }
        this.f50331l = lVar.j() == null ? null : (c) lVar.j().a();
        if (lVar.e() != null) {
            this.f50329j = lVar.e().a();
        }
        if (lVar.k() != null) {
            this.f50332m = lVar.k().a();
        } else {
            this.f50332m = null;
        }
        if (lVar.d() != null) {
            this.f50333n = lVar.d().a();
        } else {
            this.f50333n = null;
        }
    }

    private void d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f50324e[i10] = 0.0f;
        }
    }

    public void a(a aVar) {
        aVar.i(this.f50329j);
        aVar.i(this.f50332m);
        aVar.i(this.f50333n);
        aVar.i(this.f50325f);
        aVar.i(this.f50326g);
        aVar.i(this.f50327h);
        aVar.i(this.f50328i);
        aVar.i(this.f50330k);
        aVar.i(this.f50331l);
    }

    public void b(a.b bVar) {
        a<Integer, Integer> aVar = this.f50329j;
        if (aVar != null) {
            aVar.a(bVar);
        }
        a<?, Float> aVar2 = this.f50332m;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        a<?, Float> aVar3 = this.f50333n;
        if (aVar3 != null) {
            aVar3.a(bVar);
        }
        a<PointF, PointF> aVar4 = this.f50325f;
        if (aVar4 != null) {
            aVar4.a(bVar);
        }
        a<?, PointF> aVar5 = this.f50326g;
        if (aVar5 != null) {
            aVar5.a(bVar);
        }
        a<d, d> aVar6 = this.f50327h;
        if (aVar6 != null) {
            aVar6.a(bVar);
        }
        a<Float, Float> aVar7 = this.f50328i;
        if (aVar7 != null) {
            aVar7.a(bVar);
        }
        c cVar = this.f50330k;
        if (cVar != null) {
            cVar.a(bVar);
        }
        c cVar2 = this.f50331l;
        if (cVar2 != null) {
            cVar2.a(bVar);
        }
    }

    public <T> boolean c(T t10, c<T> cVar) {
        c cVar2;
        c cVar3;
        a<?, Float> aVar;
        a<?, Float> aVar2;
        if (t10 == j.f48791e) {
            a<PointF, PointF> aVar3 = this.f50325f;
            if (aVar3 == null) {
                this.f50325f = new p(cVar, new PointF());
                return true;
            }
            aVar3.n(cVar);
            return true;
        }
        if (t10 == j.f48792f) {
            a<?, PointF> aVar4 = this.f50326g;
            if (aVar4 == null) {
                this.f50326g = new p(cVar, new PointF());
                return true;
            }
            aVar4.n(cVar);
            return true;
        }
        if (t10 == j.f48793g) {
            a<?, PointF> aVar5 = this.f50326g;
            if (aVar5 instanceof m) {
                ((m) aVar5).r(cVar);
                return true;
            }
        }
        if (t10 == j.f48794h) {
            a<?, PointF> aVar6 = this.f50326g;
            if (aVar6 instanceof m) {
                ((m) aVar6).s(cVar);
                return true;
            }
        }
        if (t10 == j.f48799m) {
            a<d, d> aVar7 = this.f50327h;
            if (aVar7 == null) {
                this.f50327h = new p(cVar, new d());
                return true;
            }
            aVar7.n(cVar);
            return true;
        }
        if (t10 == j.f48800n) {
            a<Float, Float> aVar8 = this.f50328i;
            if (aVar8 == null) {
                this.f50328i = new p(cVar, Float.valueOf(0.0f));
                return true;
            }
            aVar8.n(cVar);
            return true;
        }
        if (t10 == j.f48789c) {
            a<Integer, Integer> aVar9 = this.f50329j;
            if (aVar9 == null) {
                this.f50329j = new p(cVar, 100);
                return true;
            }
            aVar9.n(cVar);
            return true;
        }
        if (t10 == j.f48781A && (aVar2 = this.f50332m) != null) {
            if (aVar2 == null) {
                this.f50332m = new p(cVar, 100);
                return true;
            }
            aVar2.n(cVar);
            return true;
        }
        if (t10 == j.f48782B && (aVar = this.f50333n) != null) {
            if (aVar == null) {
                this.f50333n = new p(cVar, 100);
                return true;
            }
            aVar.n(cVar);
            return true;
        }
        if (t10 == j.f48801o && (cVar3 = this.f50330k) != null) {
            if (cVar3 == null) {
                this.f50330k = new c(Collections.singletonList(new A2.a(Float.valueOf(0.0f))));
            }
            this.f50330k.n(cVar);
            return true;
        }
        if (t10 != j.f48802p || (cVar2 = this.f50331l) == null) {
            return false;
        }
        if (cVar2 == null) {
            this.f50331l = new c(Collections.singletonList(new A2.a(Float.valueOf(0.0f))));
        }
        this.f50331l.n(cVar);
        return true;
    }

    public a<?, Float> e() {
        return this.f50333n;
    }

    public Matrix f() {
        this.f50320a.reset();
        a<?, PointF> aVar = this.f50326g;
        if (aVar != null) {
            PointF pointFH = aVar.h();
            float f10 = pointFH.x;
            if (f10 != 0.0f || pointFH.y != 0.0f) {
                this.f50320a.preTranslate(f10, pointFH.y);
            }
        }
        a<Float, Float> aVar2 = this.f50328i;
        if (aVar2 != null) {
            float fFloatValue = aVar2 instanceof p ? aVar2.h().floatValue() : ((c) aVar2).p();
            if (fFloatValue != 0.0f) {
                this.f50320a.preRotate(fFloatValue);
            }
        }
        if (this.f50330k != null) {
            c cVar = this.f50331l;
            float fCos = cVar == null ? 0.0f : (float) Math.cos(Math.toRadians((-cVar.p()) + 90.0f));
            c cVar2 = this.f50331l;
            float fSin = cVar2 == null ? 1.0f : (float) Math.sin(Math.toRadians((-cVar2.p()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(this.f50330k.p()));
            d();
            float[] fArr = this.f50324e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f11 = -fSin;
            fArr[3] = f11;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f50321b.setValues(fArr);
            d();
            float[] fArr2 = this.f50324e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f50322c.setValues(fArr2);
            d();
            float[] fArr3 = this.f50324e;
            fArr3[0] = fCos;
            fArr3[1] = f11;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f50323d.setValues(fArr3);
            this.f50322c.preConcat(this.f50321b);
            this.f50323d.preConcat(this.f50322c);
            this.f50320a.preConcat(this.f50323d);
        }
        a<d, d> aVar3 = this.f50327h;
        if (aVar3 != null) {
            d dVarH = aVar3.h();
            if (dVarH.b() != 1.0f || dVarH.c() != 1.0f) {
                this.f50320a.preScale(dVarH.b(), dVarH.c());
            }
        }
        a<PointF, PointF> aVar4 = this.f50325f;
        if (aVar4 != null) {
            PointF pointFH2 = aVar4.h();
            float f12 = pointFH2.x;
            if (f12 != 0.0f || pointFH2.y != 0.0f) {
                this.f50320a.preTranslate(-f12, -pointFH2.y);
            }
        }
        return this.f50320a;
    }

    public Matrix g(float f10) {
        a<?, PointF> aVar = this.f50326g;
        PointF pointFH = aVar == null ? null : aVar.h();
        a<d, d> aVar2 = this.f50327h;
        d dVarH = aVar2 == null ? null : aVar2.h();
        this.f50320a.reset();
        if (pointFH != null) {
            this.f50320a.preTranslate(pointFH.x * f10, pointFH.y * f10);
        }
        if (dVarH != null) {
            double d10 = f10;
            this.f50320a.preScale((float) Math.pow(dVarH.b(), d10), (float) Math.pow(dVarH.c(), d10));
        }
        a<Float, Float> aVar3 = this.f50328i;
        if (aVar3 != null) {
            float fFloatValue = aVar3.h().floatValue();
            a<PointF, PointF> aVar4 = this.f50325f;
            PointF pointFH2 = aVar4 != null ? aVar4.h() : null;
            this.f50320a.preRotate(fFloatValue * f10, pointFH2 == null ? 0.0f : pointFH2.x, pointFH2 != null ? pointFH2.y : 0.0f);
        }
        return this.f50320a;
    }

    public a<?, Integer> h() {
        return this.f50329j;
    }

    public a<?, Float> i() {
        return this.f50332m;
    }

    public void j(float f10) {
        a<Integer, Integer> aVar = this.f50329j;
        if (aVar != null) {
            aVar.m(f10);
        }
        a<?, Float> aVar2 = this.f50332m;
        if (aVar2 != null) {
            aVar2.m(f10);
        }
        a<?, Float> aVar3 = this.f50333n;
        if (aVar3 != null) {
            aVar3.m(f10);
        }
        a<PointF, PointF> aVar4 = this.f50325f;
        if (aVar4 != null) {
            aVar4.m(f10);
        }
        a<?, PointF> aVar5 = this.f50326g;
        if (aVar5 != null) {
            aVar5.m(f10);
        }
        a<d, d> aVar6 = this.f50327h;
        if (aVar6 != null) {
            aVar6.m(f10);
        }
        a<Float, Float> aVar7 = this.f50328i;
        if (aVar7 != null) {
            aVar7.m(f10);
        }
        c cVar = this.f50330k;
        if (cVar != null) {
            cVar.m(f10);
        }
        c cVar2 = this.f50331l;
        if (cVar2 != null) {
            cVar2.m(f10);
        }
    }
}
