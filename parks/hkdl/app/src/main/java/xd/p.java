package xd;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import ud.e0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class p {
    private final Matrix a = new Matrix();
    private final Matrix b;
    private final Matrix c;
    private final Matrix d;
    private final float[] e;
    private a<PointF, PointF> f;
    private a<?, PointF> g;
    private a<je.d, je.d> h;
    private a<Float, Float> i;
    private a<Integer, Integer> j;
    private d k;
    private d l;
    private a<?, Float> m;
    private a<?, Float> n;
    private final boolean o;

    public p(ce.n nVar) {
        this.f = nVar.c() == null ? null : nVar.c().j();
        this.g = nVar.f() == null ? null : nVar.f().j();
        this.h = nVar.h() == null ? null : nVar.h().j();
        this.i = nVar.g() == null ? null : nVar.g().j();
        this.k = nVar.i() == null ? null : nVar.i().j();
        this.o = nVar.l();
        if (this.k != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        this.l = nVar.j() == null ? null : nVar.j().j();
        if (nVar.e() != null) {
            this.j = nVar.e().j();
        }
        if (nVar.k() != null) {
            this.m = nVar.k().j();
        } else {
            this.m = null;
        }
        if (nVar.d() != null) {
            this.n = nVar.d().j();
        } else {
            this.n = null;
        }
    }

    private void d() {
        for (int i = 0; i < 9; i++) {
            this.e[i] = 0.0f;
        }
    }

    public void a(ee.b bVar) {
        bVar.j(this.j);
        bVar.j(this.m);
        bVar.j(this.n);
        bVar.j(this.f);
        bVar.j(this.g);
        bVar.j(this.h);
        bVar.j(this.i);
        bVar.j(this.k);
        bVar.j(this.l);
    }

    public void b(a.b bVar) {
        a<Integer, Integer> aVar = this.j;
        if (aVar != null) {
            aVar.a(bVar);
        }
        a<?, Float> aVar2 = this.m;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        a<?, Float> aVar3 = this.n;
        if (aVar3 != null) {
            aVar3.a(bVar);
        }
        a<PointF, PointF> aVar4 = this.f;
        if (aVar4 != null) {
            aVar4.a(bVar);
        }
        a<?, PointF> aVar5 = this.g;
        if (aVar5 != null) {
            aVar5.a(bVar);
        }
        a<je.d, je.d> aVar6 = this.h;
        if (aVar6 != null) {
            aVar6.a(bVar);
        }
        a<Float, Float> aVar7 = this.i;
        if (aVar7 != null) {
            aVar7.a(bVar);
        }
        d dVar = this.k;
        if (dVar != null) {
            dVar.a(bVar);
        }
        d dVar2 = this.l;
        if (dVar2 != null) {
            dVar2.a(bVar);
        }
    }

    public <T> boolean c(T t, je.c<T> cVar) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (t == e0.f) {
            a<PointF, PointF> aVar = this.f;
            if (aVar == null) {
                this.f = new q(cVar, new PointF());
                return true;
            }
            aVar.o(cVar);
            return true;
        }
        if (t == e0.g) {
            a<?, PointF> aVar2 = this.g;
            if (aVar2 == null) {
                this.g = new q(cVar, new PointF());
                return true;
            }
            aVar2.o(cVar);
            return true;
        }
        if (t == e0.h) {
            a<?, PointF> aVar3 = this.g;
            if (aVar3 instanceof n) {
                ((n) aVar3).t(cVar);
                return true;
            }
        }
        if (t == e0.i) {
            a<?, PointF> aVar4 = this.g;
            if (aVar4 instanceof n) {
                ((n) aVar4).u(cVar);
                return true;
            }
        }
        if (t == e0.o) {
            a<je.d, je.d> aVar5 = this.h;
            if (aVar5 == null) {
                this.h = new q(cVar, new je.d());
                return true;
            }
            aVar5.o(cVar);
            return true;
        }
        if (t == e0.p) {
            a<Float, Float> aVar6 = this.i;
            if (aVar6 == null) {
                this.i = new q(cVar, fValueOf2);
                return true;
            }
            aVar6.o(cVar);
            return true;
        }
        if (t == e0.c) {
            a<Integer, Integer> aVar7 = this.j;
            if (aVar7 == null) {
                this.j = new q(cVar, 100);
                return true;
            }
            aVar7.o(cVar);
            return true;
        }
        if (t == e0.C) {
            a<?, Float> aVar8 = this.m;
            if (aVar8 == null) {
                this.m = new q(cVar, fValueOf);
                return true;
            }
            aVar8.o(cVar);
            return true;
        }
        if (t == e0.D) {
            a<?, Float> aVar9 = this.n;
            if (aVar9 == null) {
                this.n = new q(cVar, fValueOf);
                return true;
            }
            aVar9.o(cVar);
            return true;
        }
        if (t == e0.q) {
            if (this.k == null) {
                this.k = new d(Collections.singletonList(new je.a(fValueOf2)));
            }
            this.k.o(cVar);
            return true;
        }
        if (t != e0.r) {
            return false;
        }
        if (this.l == null) {
            this.l = new d(Collections.singletonList(new je.a(fValueOf2)));
        }
        this.l.o(cVar);
        return true;
    }

    public a<?, Float> e() {
        return this.n;
    }

    public Matrix f() {
        PointF pointFH;
        je.d dVarH;
        PointF pointFH2;
        this.a.reset();
        a<?, PointF> aVar = this.g;
        if (aVar != null && (pointFH2 = aVar.h()) != null) {
            float f = pointFH2.x;
            if (f != 0.0f || pointFH2.y != 0.0f) {
                this.a.preTranslate(f, pointFH2.y);
            }
        }
        if (!this.o) {
            a<Float, Float> aVar2 = this.i;
            if (aVar2 != null) {
                float fFloatValue = aVar2 instanceof q ? aVar2.h().floatValue() : ((d) aVar2).r();
                if (fFloatValue != 0.0f) {
                    this.a.preRotate(fFloatValue);
                }
            }
        } else if (aVar != null) {
            float f2 = aVar.f();
            PointF pointFH3 = aVar.h();
            float f3 = pointFH3.x;
            float f4 = pointFH3.y;
            aVar.n(1.0E-4f + f2);
            PointF pointFH4 = aVar.h();
            aVar.n(f2);
            this.a.preRotate((float) Math.toDegrees(Math.atan2(pointFH4.y - f4, pointFH4.x - f3)));
        }
        d dVar = this.k;
        if (dVar != null) {
            d dVar2 = this.l;
            float fCos = dVar2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-dVar2.r()) + 90.0f));
            d dVar3 = this.l;
            float fSin = dVar3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-dVar3.r()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(dVar.r()));
            d();
            float[] fArr = this.e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f5 = -fSin;
            fArr[3] = f5;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.b.setValues(fArr);
            d();
            float[] fArr2 = this.e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.c.setValues(fArr2);
            d();
            float[] fArr3 = this.e;
            fArr3[0] = fCos;
            fArr3[1] = f5;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.d.setValues(fArr3);
            this.c.preConcat(this.b);
            this.d.preConcat(this.c);
            this.a.preConcat(this.d);
        }
        a<je.d, je.d> aVar3 = this.h;
        if (aVar3 != null && (dVarH = aVar3.h()) != null && (dVarH.b() != 1.0f || dVarH.c() != 1.0f)) {
            this.a.preScale(dVarH.b(), dVarH.c());
        }
        a<PointF, PointF> aVar4 = this.f;
        if (aVar4 != null && (pointFH = aVar4.h()) != null) {
            float f6 = pointFH.x;
            if (f6 != 0.0f || pointFH.y != 0.0f) {
                this.a.preTranslate(-f6, -pointFH.y);
            }
        }
        return this.a;
    }

    public Matrix g(float f) {
        a<?, PointF> aVar = this.g;
        PointF pointFH = aVar == null ? null : aVar.h();
        a<je.d, je.d> aVar2 = this.h;
        je.d dVarH = aVar2 == null ? null : aVar2.h();
        this.a.reset();
        if (pointFH != null) {
            this.a.preTranslate(pointFH.x * f, pointFH.y * f);
        }
        if (dVarH != null) {
            double d = f;
            this.a.preScale((float) Math.pow(dVarH.b(), d), (float) Math.pow(dVarH.c(), d));
        }
        a<Float, Float> aVar3 = this.i;
        if (aVar3 != null) {
            float fFloatValue = aVar3.h().floatValue();
            a<PointF, PointF> aVar4 = this.f;
            PointF pointFH2 = aVar4 != null ? aVar4.h() : null;
            this.a.preRotate(fFloatValue * f, pointFH2 == null ? 0.0f : pointFH2.x, pointFH2 != null ? pointFH2.y : 0.0f);
        }
        return this.a;
    }

    public a<?, Integer> h() {
        return this.j;
    }

    public a<?, Float> i() {
        return this.m;
    }

    public void j(float f) {
        a<Integer, Integer> aVar = this.j;
        if (aVar != null) {
            aVar.n(f);
        }
        a<?, Float> aVar2 = this.m;
        if (aVar2 != null) {
            aVar2.n(f);
        }
        a<?, Float> aVar3 = this.n;
        if (aVar3 != null) {
            aVar3.n(f);
        }
        a<PointF, PointF> aVar4 = this.f;
        if (aVar4 != null) {
            aVar4.n(f);
        }
        a<?, PointF> aVar5 = this.g;
        if (aVar5 != null) {
            aVar5.n(f);
        }
        a<je.d, je.d> aVar6 = this.h;
        if (aVar6 != null) {
            aVar6.n(f);
        }
        a<Float, Float> aVar7 = this.i;
        if (aVar7 != null) {
            aVar7.n(f);
        }
        d dVar = this.k;
        if (dVar != null) {
            dVar.n(f);
        }
        d dVar2 = this.l;
        if (dVar2 != null) {
            dVar2.n(f);
        }
    }
}
