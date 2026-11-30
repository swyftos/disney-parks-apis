package wd;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.b0;
import java.util.ArrayList;
import java.util.List;
import ud.e0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class h implements e, xd.a.b, k {
    private final String a;
    private final boolean b;
    private final ee.b c;
    private final b0<LinearGradient> d = new b0<>();
    private final b0<RadialGradient> e = new b0<>();
    private final Path f;
    private final Paint g;
    private final RectF h;
    private final List<m> i;
    private final de.g j;
    private final xd.a<de.d, de.d> k;
    private final xd.a<Integer, Integer> l;
    private final xd.a<PointF, PointF> m;
    private final xd.a<PointF, PointF> n;
    private xd.a<ColorFilter, ColorFilter> o;
    private xd.q p;
    private final com.airbnb.lottie.p q;
    private final int r;
    private xd.a<Float, Float> s;
    float t;

    public h(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar, de.e eVar) {
        Path path = new Path();
        this.f = path;
        this.g = new vd.a(1);
        this.h = new RectF();
        this.i = new ArrayList();
        this.t = 0.0f;
        this.c = bVar;
        this.a = eVar.f();
        this.b = eVar.i();
        this.q = pVar;
        this.j = eVar.e();
        path.setFillType(eVar.c());
        this.r = (int) (jVar.d() / 32.0f);
        xd.a<de.d, de.d> aVarJ = eVar.d().j();
        this.k = aVarJ;
        aVarJ.a(this);
        bVar.j(aVarJ);
        xd.a<Integer, Integer> aVarJ2 = eVar.g().j();
        this.l = aVarJ2;
        aVarJ2.a(this);
        bVar.j(aVarJ2);
        xd.a<PointF, PointF> aVarJ3 = eVar.h().j();
        this.m = aVarJ3;
        aVarJ3.a(this);
        bVar.j(aVarJ3);
        xd.a<PointF, PointF> aVarJ4 = eVar.b().j();
        this.n = aVarJ4;
        aVarJ4.a(this);
        bVar.j(aVarJ4);
        if (bVar.x() != null) {
            xd.d dVarJ = bVar.x().a().j();
            this.s = dVarJ;
            dVarJ.a(this);
            bVar.j(this.s);
        }
    }

    private int[] c(int[] iArr) {
        xd.q qVar = this.p;
        if (qVar != null) {
            Integer[] numArr = (Integer[]) qVar.h();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    private int j() {
        int iRound = Math.round(this.m.f() * this.r);
        int iRound2 = Math.round(this.n.f() * this.r);
        int iRound3 = Math.round(this.k.f() * this.r);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient k() {
        float[] fArr;
        int[] iArr;
        long j = j();
        LinearGradient linearGradient = (LinearGradient) this.d.d(j);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFH = this.m.h();
        PointF pointFH2 = this.n.h();
        de.d dVarH = this.k.h();
        int[] iArrC = c(dVarH.d());
        float[] fArrE = dVarH.e();
        if (iArrC.length < 2) {
            iArr = new int[]{iArrC[0], iArrC[0]};
            fArr = new float[]{0.0f, 1.0f};
        } else {
            fArr = fArrE;
            iArr = iArrC;
        }
        LinearGradient linearGradient2 = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, iArr, fArr, Shader.TileMode.CLAMP);
        this.d.j(j, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient l() {
        float[] fArr;
        int[] iArr;
        long j = j();
        RadialGradient radialGradient = (RadialGradient) this.e.d(j);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFH = this.m.h();
        PointF pointFH2 = this.n.h();
        de.d dVarH = this.k.h();
        int[] iArrC = c(dVarH.d());
        float[] fArrE = dVarH.e();
        if (iArrC.length < 2) {
            iArr = new int[]{iArrC[0], iArrC[0]};
            fArr = new float[]{0.0f, 1.0f};
        } else {
            fArr = fArrE;
            iArr = iArrC;
        }
        float f = pointFH.x;
        float f2 = pointFH.y;
        float fHypot = (float) Math.hypot(pointFH2.x - f, pointFH2.y - f2);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArr, fArr, Shader.TileMode.CLAMP);
        this.e.j(j, radialGradient2);
        return radialGradient2;
    }

    @Override // wd.e
    public void b(RectF rectF, Matrix matrix, boolean z) {
        this.f.reset();
        for (int i = 0; i < this.i.size(); i++) {
            this.f.addPath(this.i.get(i).getPath(), matrix);
        }
        this.f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // xd.a.b
    public void d() {
        this.q.invalidateSelf();
    }

    @Override // wd.c
    public void e(List<c> list, List<c> list2) {
        for (int i = 0; i < list2.size(); i++) {
            c cVar = list2.get(i);
            if (cVar instanceof m) {
                this.i.add((m) cVar);
            }
        }
    }

    @Override // be.f
    public void f(be.e eVar, int i, List<be.e> list, be.e eVar2) {
        ie.j.k(eVar, i, list, eVar2, this);
    }

    @Override // wd.c
    public String getName() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // be.f
    public <T> void h(T t, je.c<T> cVar) {
        if (t == e0.d) {
            this.l.o(cVar);
            return;
        }
        if (t == e0.K) {
            xd.a<ColorFilter, ColorFilter> aVar = this.o;
            if (aVar != null) {
                this.c.H(aVar);
            }
            if (cVar == null) {
                this.o = null;
                return;
            }
            xd.q qVar = new xd.q(cVar);
            this.o = qVar;
            qVar.a(this);
            this.c.j(this.o);
            return;
        }
        if (t != e0.L) {
            if (t == e0.j) {
                xd.a<Float, Float> aVar2 = this.s;
                if (aVar2 != null) {
                    aVar2.o(cVar);
                    return;
                }
                xd.q qVar2 = new xd.q(cVar);
                this.s = qVar2;
                qVar2.a(this);
                this.c.j(this.s);
                return;
            }
            return;
        }
        xd.q qVar3 = this.p;
        if (qVar3 != null) {
            this.c.H(qVar3);
        }
        if (cVar == null) {
            this.p = null;
            return;
        }
        this.d.a();
        this.e.a();
        xd.q qVar4 = new xd.q(cVar);
        this.p = qVar4;
        qVar4.a(this);
        this.c.j(this.p);
    }

    @Override // wd.e
    public void i(Canvas canvas, Matrix matrix, int i, ie.b bVar) {
        if (this.b) {
            return;
        }
        if (ud.f.h()) {
            ud.f.b("GradientFillContent#draw");
        }
        this.f.reset();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.f.addPath(this.i.get(i2).getPath(), matrix);
        }
        this.f.computeBounds(this.h, false);
        Shader shaderK = this.j == de.g.LINEAR ? k() : l();
        shaderK.setLocalMatrix(matrix);
        this.g.setShader(shaderK);
        xd.a<ColorFilter, ColorFilter> aVar = this.o;
        if (aVar != null) {
            this.g.setColorFilter(aVar.h());
        }
        xd.a<Float, Float> aVar2 = this.s;
        if (aVar2 != null) {
            float fFloatValue = aVar2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.g.setMaskFilter(null);
            } else if (fFloatValue != this.t) {
                this.g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = fFloatValue;
        }
        float fIntValue = this.l.h().intValue() / 100.0f;
        this.g.setAlpha(ie.j.c((int) (i * fIntValue), 0, 255));
        if (bVar != null) {
            bVar.c((int) (fIntValue * 255.0f), this.g);
        }
        canvas.drawPath(this.f, this.g);
        if (ud.f.h()) {
            ud.f.c("GradientFillContent#draw");
        }
    }
}
