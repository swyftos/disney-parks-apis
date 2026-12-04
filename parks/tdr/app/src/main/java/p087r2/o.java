package p087r2;

import B2.c;
import B2.d;
import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import p072o2.j;
import p101u2.l;
import p110w2.a;

/* JADX INFO: compiled from: TransformKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f19723a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f19724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f19725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f19726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f19727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a<PointF, PointF> f19728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a<?, PointF> f19729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a<d, d> f19730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a<Float, Float> f19731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a<Integer, Integer> f19732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f19733k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f19734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private a<?, Float> f19735m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a<?, Float> f19736n;

    public o(l lVar) {
        this.f19728f = lVar.c() == null ? null : lVar.c().a();
        this.f19729g = lVar.f() == null ? null : lVar.f().a();
        this.f19730h = lVar.h() == null ? null : lVar.h().a();
        this.f19731i = lVar.g() == null ? null : lVar.g().a();
        c cVar = lVar.i() == null ? null : (c) lVar.i().a();
        this.f19733k = cVar;
        if (cVar != null) {
            this.f19724b = new Matrix();
            this.f19725c = new Matrix();
            this.f19726d = new Matrix();
            this.f19727e = new float[9];
        } else {
            this.f19724b = null;
            this.f19725c = null;
            this.f19726d = null;
            this.f19727e = null;
        }
        this.f19734l = lVar.j() == null ? null : (c) lVar.j().a();
        if (lVar.e() != null) {
            this.f19732j = lVar.e().a();
        }
        if (lVar.k() != null) {
            this.f19735m = lVar.k().a();
        } else {
            this.f19735m = null;
        }
        if (lVar.d() != null) {
            this.f19736n = lVar.d().a();
        } else {
            this.f19736n = null;
        }
    }

    private void d() {
        for (int i5 = 0; i5 < 9; i5++) {
            this.f19727e[i5] = 0.0f;
        }
    }

    public void a(a aVar) {
        aVar.i(this.f19732j);
        aVar.i(this.f19735m);
        aVar.i(this.f19736n);
        aVar.i(this.f19728f);
        aVar.i(this.f19729g);
        aVar.i(this.f19730h);
        aVar.i(this.f19731i);
        aVar.i(this.f19733k);
        aVar.i(this.f19734l);
    }

    public void b(a.b bVar) {
        a<Integer, Integer> aVar = this.f19732j;
        if (aVar != null) {
            aVar.a(bVar);
        }
        a<?, Float> aVar2 = this.f19735m;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        a<?, Float> aVar3 = this.f19736n;
        if (aVar3 != null) {
            aVar3.a(bVar);
        }
        a<PointF, PointF> aVar4 = this.f19728f;
        if (aVar4 != null) {
            aVar4.a(bVar);
        }
        a<?, PointF> aVar5 = this.f19729g;
        if (aVar5 != null) {
            aVar5.a(bVar);
        }
        a<d, d> aVar6 = this.f19730h;
        if (aVar6 != null) {
            aVar6.a(bVar);
        }
        a<Float, Float> aVar7 = this.f19731i;
        if (aVar7 != null) {
            aVar7.a(bVar);
        }
        c cVar = this.f19733k;
        if (cVar != null) {
            cVar.a(bVar);
        }
        c cVar2 = this.f19734l;
        if (cVar2 != null) {
            cVar2.a(bVar);
        }
    }

    public <T> boolean c(T t5, c<T> cVar) {
        c cVar2;
        c cVar3;
        a<?, Float> aVar;
        a<?, Float> aVar2;
        if (t5 == j.f19197e) {
            a<PointF, PointF> aVar3 = this.f19728f;
            if (aVar3 == null) {
                this.f19728f = new p(cVar, new PointF());
                return true;
            }
            aVar3.n(cVar);
            return true;
        }
        if (t5 == j.f19198f) {
            a<?, PointF> aVar4 = this.f19729g;
            if (aVar4 == null) {
                this.f19729g = new p(cVar, new PointF());
                return true;
            }
            aVar4.n(cVar);
            return true;
        }
        if (t5 == j.f19199g) {
            a<?, PointF> aVar5 = this.f19729g;
            if (aVar5 instanceof m) {
                ((m) aVar5).r(cVar);
                return true;
            }
        }
        if (t5 == j.f19200h) {
            a<?, PointF> aVar6 = this.f19729g;
            if (aVar6 instanceof m) {
                ((m) aVar6).s(cVar);
                return true;
            }
        }
        if (t5 == j.f19205m) {
            a<d, d> aVar7 = this.f19730h;
            if (aVar7 == null) {
                this.f19730h = new p(cVar, new d());
                return true;
            }
            aVar7.n(cVar);
            return true;
        }
        if (t5 == j.f19206n) {
            a<Float, Float> aVar8 = this.f19731i;
            if (aVar8 == null) {
                this.f19731i = new p(cVar, Float.valueOf(0.0f));
                return true;
            }
            aVar8.n(cVar);
            return true;
        }
        if (t5 == j.f19195c) {
            a<Integer, Integer> aVar9 = this.f19732j;
            if (aVar9 == null) {
                this.f19732j = new p(cVar, 100);
                return true;
            }
            aVar9.n(cVar);
            return true;
        }
        if (t5 == j.f19187A && (aVar2 = this.f19735m) != null) {
            if (aVar2 == null) {
                this.f19735m = new p(cVar, 100);
                return true;
            }
            aVar2.n(cVar);
            return true;
        }
        if (t5 == j.f19188B && (aVar = this.f19736n) != null) {
            if (aVar == null) {
                this.f19736n = new p(cVar, 100);
                return true;
            }
            aVar.n(cVar);
            return true;
        }
        if (t5 == j.f19207o && (cVar3 = this.f19733k) != null) {
            if (cVar3 == null) {
                this.f19733k = new c(Collections.singletonList(new B2.a(Float.valueOf(0.0f))));
            }
            this.f19733k.n(cVar);
            return true;
        }
        if (t5 != j.f19208p || (cVar2 = this.f19734l) == null) {
            return false;
        }
        if (cVar2 == null) {
            this.f19734l = new c(Collections.singletonList(new B2.a(Float.valueOf(0.0f))));
        }
        this.f19734l.n(cVar);
        return true;
    }

    public a<?, Float> e() {
        return this.f19736n;
    }

    public Matrix f() {
        this.f19723a.reset();
        a<?, PointF> aVar = this.f19729g;
        if (aVar != null) {
            PointF pointFH = aVar.h();
            float f5 = pointFH.x;
            if (f5 != 0.0f || pointFH.y != 0.0f) {
                this.f19723a.preTranslate(f5, pointFH.y);
            }
        }
        a<Float, Float> aVar2 = this.f19731i;
        if (aVar2 != null) {
            float fFloatValue = aVar2 instanceof p ? aVar2.h().floatValue() : ((c) aVar2).p();
            if (fFloatValue != 0.0f) {
                this.f19723a.preRotate(fFloatValue);
            }
        }
        if (this.f19733k != null) {
            c cVar = this.f19734l;
            float fCos = cVar == null ? 0.0f : (float) Math.cos(Math.toRadians((-cVar.p()) + 90.0f));
            c cVar2 = this.f19734l;
            float fSin = cVar2 == null ? 1.0f : (float) Math.sin(Math.toRadians((-cVar2.p()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(this.f19733k.p()));
            d();
            float[] fArr = this.f19727e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f6 = -fSin;
            fArr[3] = f6;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f19724b.setValues(fArr);
            d();
            float[] fArr2 = this.f19727e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f19725c.setValues(fArr2);
            d();
            float[] fArr3 = this.f19727e;
            fArr3[0] = fCos;
            fArr3[1] = f6;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f19726d.setValues(fArr3);
            this.f19725c.preConcat(this.f19724b);
            this.f19726d.preConcat(this.f19725c);
            this.f19723a.preConcat(this.f19726d);
        }
        a<d, d> aVar3 = this.f19730h;
        if (aVar3 != null) {
            d dVarH = aVar3.h();
            if (dVarH.b() != 1.0f || dVarH.c() != 1.0f) {
                this.f19723a.preScale(dVarH.b(), dVarH.c());
            }
        }
        a<PointF, PointF> aVar4 = this.f19728f;
        if (aVar4 != null) {
            PointF pointFH2 = aVar4.h();
            float f7 = pointFH2.x;
            if (f7 != 0.0f || pointFH2.y != 0.0f) {
                this.f19723a.preTranslate(-f7, -pointFH2.y);
            }
        }
        return this.f19723a;
    }

    public Matrix g(float f5) {
        a<?, PointF> aVar = this.f19729g;
        PointF pointFH = aVar == null ? null : aVar.h();
        a<d, d> aVar2 = this.f19730h;
        d dVarH = aVar2 == null ? null : aVar2.h();
        this.f19723a.reset();
        if (pointFH != null) {
            this.f19723a.preTranslate(pointFH.x * f5, pointFH.y * f5);
        }
        if (dVarH != null) {
            double d5 = f5;
            this.f19723a.preScale((float) Math.pow(dVarH.b(), d5), (float) Math.pow(dVarH.c(), d5));
        }
        a<Float, Float> aVar3 = this.f19731i;
        if (aVar3 != null) {
            float fFloatValue = aVar3.h().floatValue();
            a<PointF, PointF> aVar4 = this.f19728f;
            PointF pointFH2 = aVar4 != null ? aVar4.h() : null;
            this.f19723a.preRotate(fFloatValue * f5, pointFH2 == null ? 0.0f : pointFH2.x, pointFH2 != null ? pointFH2.y : 0.0f);
        }
        return this.f19723a;
    }

    public a<?, Integer> h() {
        return this.f19732j;
    }

    public a<?, Float> i() {
        return this.f19735m;
    }

    public void j(float f5) {
        a<Integer, Integer> aVar = this.f19732j;
        if (aVar != null) {
            aVar.m(f5);
        }
        a<?, Float> aVar2 = this.f19735m;
        if (aVar2 != null) {
            aVar2.m(f5);
        }
        a<?, Float> aVar3 = this.f19736n;
        if (aVar3 != null) {
            aVar3.m(f5);
        }
        a<PointF, PointF> aVar4 = this.f19728f;
        if (aVar4 != null) {
            aVar4.m(f5);
        }
        a<?, PointF> aVar5 = this.f19729g;
        if (aVar5 != null) {
            aVar5.m(f5);
        }
        a<d, d> aVar6 = this.f19730h;
        if (aVar6 != null) {
            aVar6.m(f5);
        }
        a<Float, Float> aVar7 = this.f19731i;
        if (aVar7 != null) {
            aVar7.m(f5);
        }
        c cVar = this.f19733k;
        if (cVar != null) {
            cVar.m(f5);
        }
        c cVar2 = this.f19734l;
        if (cVar2 != null) {
            cVar2.m(f5);
        }
    }
}
