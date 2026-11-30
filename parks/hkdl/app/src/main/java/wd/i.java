package wd;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.b0;
import ud.e0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class i extends a {
    private xd.q A;
    private final String q;
    private final boolean r;
    private final b0<LinearGradient> s;
    private final b0<RadialGradient> t;
    private final RectF u;
    private final de.g v;
    private final int w;
    private final xd.a<de.d, de.d> x;
    private final xd.a<PointF, PointF> y;
    private final xd.a<PointF, PointF> z;

    public i(com.airbnb.lottie.p pVar, ee.b bVar, de.f fVar) {
        super(pVar, bVar, fVar.b().toPaintCap(), fVar.g().toPaintJoin(), fVar.i(), fVar.k(), fVar.m(), fVar.h(), fVar.c());
        this.s = new b0<>();
        this.t = new b0<>();
        this.u = new RectF();
        this.q = fVar.j();
        this.v = fVar.f();
        this.r = fVar.n();
        this.w = (int) (pVar.M().d() / 32.0f);
        xd.a<de.d, de.d> aVarJ = fVar.e().j();
        this.x = aVarJ;
        aVarJ.a(this);
        bVar.j(aVarJ);
        xd.a<PointF, PointF> aVarJ2 = fVar.l().j();
        this.y = aVarJ2;
        aVarJ2.a(this);
        bVar.j(aVarJ2);
        xd.a<PointF, PointF> aVarJ3 = fVar.d().j();
        this.z = aVarJ3;
        aVarJ3.a(this);
        bVar.j(aVarJ3);
    }

    private int[] k(int[] iArr) {
        xd.q qVar = this.A;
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

    private int l() {
        int iRound = Math.round(this.y.f() * this.w);
        int iRound2 = Math.round(this.z.f() * this.w);
        int iRound3 = Math.round(this.x.f() * this.w);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient m() {
        long jL = l();
        LinearGradient linearGradient = (LinearGradient) this.s.d(jL);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFH = this.y.h();
        PointF pointFH2 = this.z.h();
        de.d dVarH = this.x.h();
        LinearGradient linearGradient2 = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, k(dVarH.d()), dVarH.e(), Shader.TileMode.CLAMP);
        this.s.j(jL, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient n() {
        long jL = l();
        RadialGradient radialGradient = (RadialGradient) this.t.d(jL);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFH = this.y.h();
        PointF pointFH2 = this.z.h();
        de.d dVarH = this.x.h();
        int[] iArrK = k(dVarH.d());
        float[] fArrE = dVarH.e();
        float f = pointFH.x;
        float f2 = pointFH.y;
        RadialGradient radialGradient2 = new RadialGradient(f, f2, (float) Math.hypot(pointFH2.x - f, pointFH2.y - f2), iArrK, fArrE, Shader.TileMode.CLAMP);
        this.t.j(jL, radialGradient2);
        return radialGradient2;
    }

    @Override // wd.c
    public String getName() {
        return this.q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wd.a, be.f
    public <T> void h(T t, je.c<T> cVar) {
        super.h(t, cVar);
        if (t == e0.L) {
            xd.q qVar = this.A;
            if (qVar != null) {
                this.f.H(qVar);
            }
            if (cVar == null) {
                this.A = null;
                return;
            }
            xd.q qVar2 = new xd.q(cVar);
            this.A = qVar2;
            qVar2.a(this);
            this.f.j(this.A);
        }
    }

    @Override // wd.a, wd.e
    public void i(Canvas canvas, Matrix matrix, int i, ie.b bVar) {
        if (this.r) {
            return;
        }
        b(this.u, matrix, false);
        this.i.setShader(this.v == de.g.LINEAR ? m() : n());
        super.i(canvas, matrix, i, bVar);
    }
}
