package p082q2;

import S.h;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import p072o2.j;
import p087r2.a;
import p087r2.p;
import p106v2.c;
import p106v2.e;
import p106v2.f;

/* JADX INFO: compiled from: GradientStrokeContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f19469o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f19470p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h<LinearGradient> f19471q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final h<RadialGradient> f19472r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final RectF f19473s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final f f19474t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f19475u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final a<c, c> f19476v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final a<PointF, PointF> f19477w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final a<PointF, PointF> f19478x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p f19479y;

    public i(com.airbnb.lottie.a aVar, p110w2.a aVar2, e eVar) {
        super(aVar, aVar2, eVar.b().a(), eVar.g().a(), eVar.i(), eVar.k(), eVar.m(), eVar.h(), eVar.c());
        this.f19471q = new h<>();
        this.f19472r = new h<>();
        this.f19473s = new RectF();
        this.f19469o = eVar.j();
        this.f19474t = eVar.f();
        this.f19470p = eVar.n();
        this.f19475u = (int) (aVar.p().d() / 32.0f);
        a<c, c> aVarA = eVar.e().a();
        this.f19476v = aVarA;
        aVarA.a(this);
        aVar2.i(aVarA);
        a<PointF, PointF> aVarA2 = eVar.l().a();
        this.f19477w = aVarA2;
        aVarA2.a(this);
        aVar2.i(aVarA2);
        a<PointF, PointF> aVarA3 = eVar.d().a();
        this.f19478x = aVarA3;
        aVarA3.a(this);
        aVar2.i(aVarA3);
    }

    private int[] i(int[] iArr) {
        p pVar = this.f19479y;
        if (pVar != null) {
            Integer[] numArr = (Integer[]) pVar.h();
            int i5 = 0;
            if (iArr.length == numArr.length) {
                while (i5 < iArr.length) {
                    iArr[i5] = numArr[i5].intValue();
                    i5++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i5 < numArr.length) {
                    iArr[i5] = numArr[i5].intValue();
                    i5++;
                }
            }
        }
        return iArr;
    }

    private int j() {
        int iRound = Math.round(this.f19477w.f() * this.f19475u);
        int iRound2 = Math.round(this.f19478x.f() * this.f19475u);
        int iRound3 = Math.round(this.f19476v.f() * this.f19475u);
        int i5 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i5 = i5 * 31 * iRound2;
        }
        return iRound3 != 0 ? i5 * 31 * iRound3 : i5;
    }

    private LinearGradient k() {
        long j5 = j();
        LinearGradient linearGradientF = this.f19471q.f(j5);
        if (linearGradientF != null) {
            return linearGradientF;
        }
        PointF pointFH = this.f19477w.h();
        PointF pointFH2 = this.f19478x.h();
        c cVarH = this.f19476v.h();
        LinearGradient linearGradient = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, i(cVarH.a()), cVarH.b(), Shader.TileMode.CLAMP);
        this.f19471q.l(j5, linearGradient);
        return linearGradient;
    }

    private RadialGradient l() {
        long j5 = j();
        RadialGradient radialGradientF = this.f19472r.f(j5);
        if (radialGradientF != null) {
            return radialGradientF;
        }
        PointF pointFH = this.f19477w.h();
        PointF pointFH2 = this.f19478x.h();
        c cVarH = this.f19476v.h();
        int[] iArrI = i(cVarH.a());
        float[] fArrB = cVarH.b();
        float f5 = pointFH.x;
        float f6 = pointFH.y;
        RadialGradient radialGradient = new RadialGradient(f5, f6, (float) Math.hypot(pointFH2.x - f5, pointFH2.y - f6), iArrI, fArrB, Shader.TileMode.CLAMP);
        this.f19472r.l(j5, radialGradient);
        return radialGradient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p082q2.a, p097t2.f
    public <T> void c(T t5, B2.c<T> cVar) {
        super.c(t5, cVar);
        if (t5 == j.f19192F) {
            p pVar = this.f19479y;
            if (pVar != null) {
                this.f19410f.C(pVar);
            }
            if (cVar == null) {
                this.f19479y = null;
                return;
            }
            p pVar2 = new p(cVar);
            this.f19479y = pVar2;
            pVar2.a(this);
            this.f19410f.i(this.f19479y);
        }
    }

    @Override // p082q2.a, p082q2.e
    public void g(Canvas canvas, Matrix matrix, int i5) {
        if (this.f19470p) {
            return;
        }
        e(this.f19473s, matrix, false);
        Shader shaderK = this.f19474t == f.LINEAR ? k() : l();
        shaderK.setLocalMatrix(matrix);
        this.f19413i.setShader(shaderK);
        super.g(canvas, matrix, i5);
    }

    @Override // p082q2.c
    public String getName() {
        return this.f19469o;
    }
}
