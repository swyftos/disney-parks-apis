package p082q2;

import A2.g;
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
import p072o2.j;
import p087r2.a;
import p087r2.p;
import p097t2.e;
import p106v2.c;
import p106v2.d;
import p106v2.f;

/* JADX INFO: compiled from: GradientFillContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h implements e, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f19452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p110w2.a f19453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final S.h<LinearGradient> f19454d = new S.h<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final S.h<RadialGradient> f19455e = new S.h<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f19456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f19457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RectF f19458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<m> f19459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f19460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a<c, c> f19461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a<Integer, Integer> f19462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final a<PointF, PointF> f19463m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a<PointF, PointF> f19464n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f19465o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p f19466p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.airbnb.lottie.a f19467q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f19468r;

    public h(com.airbnb.lottie.a aVar, p110w2.a aVar2, d dVar) {
        Path path = new Path();
        this.f19456f = path;
        this.f19457g = new p077p2.a(1);
        this.f19458h = new RectF();
        this.f19459i = new ArrayList();
        this.f19453c = aVar2;
        this.f19451a = dVar.f();
        this.f19452b = dVar.i();
        this.f19467q = aVar;
        this.f19460j = dVar.e();
        path.setFillType(dVar.c());
        this.f19468r = (int) (aVar.p().d() / 32.0f);
        a<c, c> aVarA = dVar.d().a();
        this.f19461k = aVarA;
        aVarA.a(this);
        aVar2.i(aVarA);
        a<Integer, Integer> aVarA2 = dVar.g().a();
        this.f19462l = aVarA2;
        aVarA2.a(this);
        aVar2.i(aVarA2);
        a<PointF, PointF> aVarA3 = dVar.h().a();
        this.f19463m = aVarA3;
        aVarA3.a(this);
        aVar2.i(aVarA3);
        a<PointF, PointF> aVarA4 = dVar.b().a();
        this.f19464n = aVarA4;
        aVarA4.a(this);
        aVar2.i(aVarA4);
    }

    private int[] f(int[] iArr) {
        p pVar = this.f19466p;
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

    private int h() {
        int iRound = Math.round(this.f19463m.f() * this.f19468r);
        int iRound2 = Math.round(this.f19464n.f() * this.f19468r);
        int iRound3 = Math.round(this.f19461k.f() * this.f19468r);
        int i5 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i5 = i5 * 31 * iRound2;
        }
        return iRound3 != 0 ? i5 * 31 * iRound3 : i5;
    }

    private LinearGradient i() {
        long jH = h();
        LinearGradient linearGradientF = this.f19454d.f(jH);
        if (linearGradientF != null) {
            return linearGradientF;
        }
        PointF pointFH = this.f19463m.h();
        PointF pointFH2 = this.f19464n.h();
        c cVarH = this.f19461k.h();
        LinearGradient linearGradient = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, f(cVarH.a()), cVarH.b(), Shader.TileMode.CLAMP);
        this.f19454d.l(jH, linearGradient);
        return linearGradient;
    }

    private RadialGradient j() {
        long jH = h();
        RadialGradient radialGradientF = this.f19455e.f(jH);
        if (radialGradientF != null) {
            return radialGradientF;
        }
        PointF pointFH = this.f19463m.h();
        PointF pointFH2 = this.f19464n.h();
        c cVarH = this.f19461k.h();
        int[] iArrF = f(cVarH.a());
        float[] fArrB = cVarH.b();
        float f5 = pointFH.x;
        float f6 = pointFH.y;
        float fHypot = (float) Math.hypot(pointFH2.x - f5, pointFH2.y - f6);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient = new RadialGradient(f5, f6, fHypot, iArrF, fArrB, Shader.TileMode.CLAMP);
        this.f19455e.l(jH, radialGradient);
        return radialGradient;
    }

    @Override // r2.a.b
    public void a() {
        this.f19467q.invalidateSelf();
    }

    @Override // p082q2.c
    public void b(List<c> list, List<c> list2) {
        for (int i5 = 0; i5 < list2.size(); i5++) {
            c cVar = list2.get(i5);
            if (cVar instanceof m) {
                this.f19459i.add((m) cVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p097t2.f
    public <T> void c(T t5, B2.c<T> cVar) {
        if (t5 == j.f19196d) {
            this.f19462l.n(cVar);
            return;
        }
        if (t5 == j.f19191E) {
            a<ColorFilter, ColorFilter> aVar = this.f19465o;
            if (aVar != null) {
                this.f19453c.C(aVar);
            }
            if (cVar == null) {
                this.f19465o = null;
                return;
            }
            p pVar = new p(cVar);
            this.f19465o = pVar;
            pVar.a(this);
            this.f19453c.i(this.f19465o);
            return;
        }
        if (t5 == j.f19192F) {
            p pVar2 = this.f19466p;
            if (pVar2 != null) {
                this.f19453c.C(pVar2);
            }
            if (cVar == null) {
                this.f19466p = null;
                return;
            }
            this.f19454d.b();
            this.f19455e.b();
            p pVar3 = new p(cVar);
            this.f19466p = pVar3;
            pVar3.a(this);
            this.f19453c.i(this.f19466p);
        }
    }

    @Override // p097t2.f
    public void d(e eVar, int i5, List<e> list, e eVar2) {
        g.m(eVar, i5, list, eVar2, this);
    }

    @Override // p082q2.e
    public void e(RectF rectF, Matrix matrix, boolean z4) {
        this.f19456f.reset();
        for (int i5 = 0; i5 < this.f19459i.size(); i5++) {
            this.f19456f.addPath(this.f19459i.get(i5).getPath(), matrix);
        }
        this.f19456f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p082q2.e
    public void g(Canvas canvas, Matrix matrix, int i5) {
        if (this.f19452b) {
            return;
        }
        p072o2.c.a("GradientFillContent#draw");
        this.f19456f.reset();
        for (int i6 = 0; i6 < this.f19459i.size(); i6++) {
            this.f19456f.addPath(this.f19459i.get(i6).getPath(), matrix);
        }
        this.f19456f.computeBounds(this.f19458h, false);
        Shader shaderI = this.f19460j == f.LINEAR ? i() : j();
        shaderI.setLocalMatrix(matrix);
        this.f19457g.setShader(shaderI);
        a<ColorFilter, ColorFilter> aVar = this.f19465o;
        if (aVar != null) {
            this.f19457g.setColorFilter(aVar.h());
        }
        this.f19457g.setAlpha(g.d((int) ((((i5 / 255.0f) * this.f19462l.h().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f19456f, this.f19457g);
        p072o2.c.b("GradientFillContent#draw");
    }

    @Override // p082q2.c
    public String getName() {
        return this.f19451a;
    }
}
