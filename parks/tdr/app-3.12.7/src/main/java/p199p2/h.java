package p199p2;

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
import java.util.ArrayList;
import java.util.List;
import p173n2.j;
import p212q2.a;
import p212q2.p;
import p238s2.e;
import p264u2.c;
import p264u2.d;
import p264u2.f;
import p329z2.g;

/* JADX INFO: compiled from: GradientFillContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h implements e, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f49888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f49889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p277v2.a f49890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final S.h<LinearGradient> f49891d = new S.h<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final S.h<RadialGradient> f49892e = new S.h<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f49893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f49894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RectF f49895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<m> f49896i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f49897j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a<c, c> f49898k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a<Integer, Integer> f49899l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final a<PointF, PointF> f49900m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a<PointF, PointF> f49901n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f49902o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p f49903p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.airbnb.lottie.a f49904q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f49905r;

    public h(com.airbnb.lottie.a aVar, p277v2.a aVar2, d dVar) {
        Path path = new Path();
        this.f49893f = path;
        this.f49894g = new p186o2.a(1);
        this.f49895h = new RectF();
        this.f49896i = new ArrayList();
        this.f49890c = aVar2;
        this.f49888a = dVar.f();
        this.f49889b = dVar.i();
        this.f49904q = aVar;
        this.f49897j = dVar.e();
        path.setFillType(dVar.c());
        this.f49905r = (int) (aVar.p().d() / 32.0f);
        a<c, c> aVarA = dVar.d().a();
        this.f49898k = aVarA;
        aVarA.a(this);
        aVar2.i(aVarA);
        a<Integer, Integer> aVarA2 = dVar.g().a();
        this.f49899l = aVarA2;
        aVarA2.a(this);
        aVar2.i(aVarA2);
        a<PointF, PointF> aVarA3 = dVar.h().a();
        this.f49900m = aVarA3;
        aVarA3.a(this);
        aVar2.i(aVarA3);
        a<PointF, PointF> aVarA4 = dVar.b().a();
        this.f49901n = aVarA4;
        aVarA4.a(this);
        aVar2.i(aVarA4);
    }

    private int[] f(int[] iArr) {
        p pVar = this.f49903p;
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

    private int h() {
        int iRound = Math.round(this.f49900m.f() * this.f49905r);
        int iRound2 = Math.round(this.f49901n.f() * this.f49905r);
        int iRound3 = Math.round(this.f49898k.f() * this.f49905r);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    private LinearGradient i() {
        long jH = h();
        LinearGradient linearGradientF = this.f49891d.f(jH);
        if (linearGradientF != null) {
            return linearGradientF;
        }
        PointF pointFH = this.f49900m.h();
        PointF pointFH2 = this.f49901n.h();
        c cVarH = this.f49898k.h();
        LinearGradient linearGradient = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, f(cVarH.a()), cVarH.b(), Shader.TileMode.CLAMP);
        this.f49891d.l(jH, linearGradient);
        return linearGradient;
    }

    private RadialGradient j() {
        long jH = h();
        RadialGradient radialGradientF = this.f49892e.f(jH);
        if (radialGradientF != null) {
            return radialGradientF;
        }
        PointF pointFH = this.f49900m.h();
        PointF pointFH2 = this.f49901n.h();
        c cVarH = this.f49898k.h();
        int[] iArrF = f(cVarH.a());
        float[] fArrB = cVarH.b();
        float f10 = pointFH.x;
        float f11 = pointFH.y;
        float fHypot = (float) Math.hypot(pointFH2.x - f10, pointFH2.y - f11);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient = new RadialGradient(f10, f11, fHypot, iArrF, fArrB, Shader.TileMode.CLAMP);
        this.f49892e.l(jH, radialGradient);
        return radialGradient;
    }

    @Override // q2.a.b
    public void a() {
        this.f49904q.invalidateSelf();
    }

    @Override // p199p2.c
    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = list2.get(i10);
            if (cVar instanceof m) {
                this.f49896i.add((m) cVar);
            }
        }
    }

    @Override // p238s2.f
    public void c(e eVar, int i10, List<e> list, e eVar2) {
        g.m(eVar, i10, list, eVar2, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p238s2.f
    public <T> void d(T t10, A2.c<T> cVar) {
        if (t10 == j.f48790d) {
            this.f49899l.n(cVar);
            return;
        }
        if (t10 == j.f48785E) {
            a<ColorFilter, ColorFilter> aVar = this.f49902o;
            if (aVar != null) {
                this.f49890c.C(aVar);
            }
            if (cVar == null) {
                this.f49902o = null;
                return;
            }
            p pVar = new p(cVar);
            this.f49902o = pVar;
            pVar.a(this);
            this.f49890c.i(this.f49902o);
            return;
        }
        if (t10 == j.f48786F) {
            p pVar2 = this.f49903p;
            if (pVar2 != null) {
                this.f49890c.C(pVar2);
            }
            if (cVar == null) {
                this.f49903p = null;
                return;
            }
            this.f49891d.b();
            this.f49892e.b();
            p pVar3 = new p(cVar);
            this.f49903p = pVar3;
            pVar3.a(this);
            this.f49890c.i(this.f49903p);
        }
    }

    @Override // p199p2.e
    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f49893f.reset();
        for (int i10 = 0; i10 < this.f49896i.size(); i10++) {
            this.f49893f.addPath(this.f49896i.get(i10).getPath(), matrix);
        }
        this.f49893f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p199p2.e
    public void g(Canvas canvas, Matrix matrix, int i10) {
        if (this.f49889b) {
            return;
        }
        p173n2.c.a("GradientFillContent#draw");
        this.f49893f.reset();
        for (int i11 = 0; i11 < this.f49896i.size(); i11++) {
            this.f49893f.addPath(this.f49896i.get(i11).getPath(), matrix);
        }
        this.f49893f.computeBounds(this.f49895h, false);
        Shader shaderI = this.f49897j == f.LINEAR ? i() : j();
        shaderI.setLocalMatrix(matrix);
        this.f49894g.setShader(shaderI);
        a<ColorFilter, ColorFilter> aVar = this.f49902o;
        if (aVar != null) {
            this.f49894g.setColorFilter(aVar.h());
        }
        this.f49894g.setAlpha(g.d((int) ((((i10 / 255.0f) * this.f49899l.h().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f49893f, this.f49894g);
        p173n2.c.b("GradientFillContent#draw");
    }

    @Override // p199p2.c
    public String getName() {
        return this.f49888a;
    }
}
