package p199p2;

import S.h;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import p173n2.j;
import p212q2.a;
import p212q2.p;
import p264u2.c;
import p264u2.e;
import p264u2.f;

/* JADX INFO: compiled from: GradientStrokeContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f49906o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f49907p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h<LinearGradient> f49908q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final h<RadialGradient> f49909r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final RectF f49910s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final f f49911t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f49912u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final a<c, c> f49913v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final a<PointF, PointF> f49914w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final a<PointF, PointF> f49915x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p f49916y;

    public i(com.airbnb.lottie.a aVar, p277v2.a aVar2, e eVar) {
        super(aVar, aVar2, eVar.b().a(), eVar.g().a(), eVar.i(), eVar.k(), eVar.m(), eVar.h(), eVar.c());
        this.f49908q = new h<>();
        this.f49909r = new h<>();
        this.f49910s = new RectF();
        this.f49906o = eVar.j();
        this.f49911t = eVar.f();
        this.f49907p = eVar.n();
        this.f49912u = (int) (aVar.p().d() / 32.0f);
        a<c, c> aVarA = eVar.e().a();
        this.f49913v = aVarA;
        aVarA.a(this);
        aVar2.i(aVarA);
        a<PointF, PointF> aVarA2 = eVar.l().a();
        this.f49914w = aVarA2;
        aVarA2.a(this);
        aVar2.i(aVarA2);
        a<PointF, PointF> aVarA3 = eVar.d().a();
        this.f49915x = aVarA3;
        aVarA3.a(this);
        aVar2.i(aVarA3);
    }

    private int[] i(int[] iArr) {
        p pVar = this.f49916y;
        if (pVar != null) {
            Integer[] numArr = (Integer[]) pVar.h();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    private int j() {
        int iRound = Math.round(this.f49914w.f() * this.f49912u);
        int iRound2 = Math.round(this.f49915x.f() * this.f49912u);
        int iRound3 = Math.round(this.f49913v.f() * this.f49912u);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    private LinearGradient k() {
        long j10 = j();
        LinearGradient linearGradientF = this.f49908q.f(j10);
        if (linearGradientF != null) {
            return linearGradientF;
        }
        PointF pointFH = this.f49914w.h();
        PointF pointFH2 = this.f49915x.h();
        c cVarH = this.f49913v.h();
        LinearGradient linearGradient = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, i(cVarH.a()), cVarH.b(), Shader.TileMode.CLAMP);
        this.f49908q.l(j10, linearGradient);
        return linearGradient;
    }

    private RadialGradient l() {
        long j10 = j();
        RadialGradient radialGradientF = this.f49909r.f(j10);
        if (radialGradientF != null) {
            return radialGradientF;
        }
        PointF pointFH = this.f49914w.h();
        PointF pointFH2 = this.f49915x.h();
        c cVarH = this.f49913v.h();
        int[] iArrI = i(cVarH.a());
        float[] fArrB = cVarH.b();
        float f10 = pointFH.x;
        float f11 = pointFH.y;
        RadialGradient radialGradient = new RadialGradient(f10, f11, (float) Math.hypot(pointFH2.x - f10, pointFH2.y - f11), iArrI, fArrB, Shader.TileMode.CLAMP);
        this.f49909r.l(j10, radialGradient);
        return radialGradient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p199p2.a, p238s2.f
    public <T> void d(T t10, A2.c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == j.f48786F) {
            p pVar = this.f49916y;
            if (pVar != null) {
                this.f49847f.C(pVar);
            }
            if (cVar == null) {
                this.f49916y = null;
                return;
            }
            p pVar2 = new p(cVar);
            this.f49916y = pVar2;
            pVar2.a(this);
            this.f49847f.i(this.f49916y);
        }
    }

    @Override // p199p2.a, p199p2.e
    public void g(Canvas canvas, Matrix matrix, int i10) {
        if (this.f49907p) {
            return;
        }
        e(this.f49910s, matrix, false);
        Shader shaderK = this.f49911t == f.LINEAR ? k() : l();
        shaderK.setLocalMatrix(matrix);
        this.f49850i.setShader(shaderK);
        super.g(canvas, matrix, i10);
    }

    @Override // p199p2.c
    public String getName() {
        return this.f49906o;
    }
}
