package p082q2;

import A2.g;
import A2.h;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p072o2.c;
import p072o2.j;
import p087r2.p;
import p097t2.e;
import p101u2.d;
import p106v2.q;

/* JADX INFO: compiled from: BaseStrokeContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a implements r2.a.b, k, e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.a f19409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final p110w2.a f19410f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f19412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Paint f19413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p087r2.a<?, Float> f19414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p087r2.a<?, Integer> f19415k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<p087r2.a<?, Float>> f19416l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p087r2.a<?, Float> f19417m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p087r2.a<ColorFilter, ColorFilter> f19418n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PathMeasure f19405a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f19406b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f19407c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f19408d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<b> f19411g = new ArrayList();

    /* JADX INFO: compiled from: BaseStrokeContent.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<m> f19419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s f19420b;

        private b(s sVar) {
            this.f19419a = new ArrayList();
            this.f19420b = sVar;
        }
    }

    a(com.airbnb.lottie.a aVar, p110w2.a aVar2, Paint.Cap cap, Paint.Join join, float f5, d dVar, p101u2.b bVar, List<p101u2.b> list, p101u2.b bVar2) {
        p077p2.a aVar3 = new p077p2.a(1);
        this.f19413i = aVar3;
        this.f19409e = aVar;
        this.f19410f = aVar2;
        aVar3.setStyle(Paint.Style.STROKE);
        aVar3.setStrokeCap(cap);
        aVar3.setStrokeJoin(join);
        aVar3.setStrokeMiter(f5);
        this.f19415k = dVar.a();
        this.f19414j = bVar.a();
        if (bVar2 == null) {
            this.f19417m = null;
        } else {
            this.f19417m = bVar2.a();
        }
        this.f19416l = new ArrayList(list.size());
        this.f19412h = new float[list.size()];
        for (int i5 = 0; i5 < list.size(); i5++) {
            this.f19416l.add(list.get(i5).a());
        }
        aVar2.i(this.f19415k);
        aVar2.i(this.f19414j);
        for (int i6 = 0; i6 < this.f19416l.size(); i6++) {
            aVar2.i(this.f19416l.get(i6));
        }
        p087r2.a<?, Float> aVar4 = this.f19417m;
        if (aVar4 != null) {
            aVar2.i(aVar4);
        }
        this.f19415k.a(this);
        this.f19414j.a(this);
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.f19416l.get(i7).a(this);
        }
        p087r2.a<?, Float> aVar5 = this.f19417m;
        if (aVar5 != null) {
            aVar5.a(this);
        }
    }

    private void f(Matrix matrix) {
        c.a("StrokeContent#applyDashPattern");
        if (this.f19416l.isEmpty()) {
            c.b("StrokeContent#applyDashPattern");
            return;
        }
        float fG = h.g(matrix);
        for (int i5 = 0; i5 < this.f19416l.size(); i5++) {
            this.f19412h[i5] = this.f19416l.get(i5).h().floatValue();
            if (i5 % 2 == 0) {
                float[] fArr = this.f19412h;
                if (fArr[i5] < 1.0f) {
                    fArr[i5] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f19412h;
                if (fArr2[i5] < 0.1f) {
                    fArr2[i5] = 0.1f;
                }
            }
            float[] fArr3 = this.f19412h;
            fArr3[i5] = fArr3[i5] * fG;
        }
        p087r2.a<?, Float> aVar = this.f19417m;
        this.f19413i.setPathEffect(new DashPathEffect(this.f19412h, aVar == null ? 0.0f : fG * aVar.h().floatValue()));
        c.b("StrokeContent#applyDashPattern");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f6  */
    private void h(Canvas canvas, b bVar, Matrix matrix) {
        float f5;
        c.a("StrokeContent#applyTrimPath");
        if (bVar.f19420b == null) {
            c.b("StrokeContent#applyTrimPath");
            return;
        }
        this.f19406b.reset();
        for (int size = bVar.f19419a.size() - 1; size >= 0; size--) {
            this.f19406b.addPath(((m) bVar.f19419a.get(size)).getPath(), matrix);
        }
        this.f19405a.setPath(this.f19406b, false);
        float length = this.f19405a.getLength();
        while (this.f19405a.nextContour()) {
            length += this.f19405a.getLength();
        }
        float fFloatValue = (bVar.f19420b.f().h().floatValue() * length) / 360.0f;
        float fFloatValue2 = ((bVar.f19420b.h().h().floatValue() * length) / 100.0f) + fFloatValue;
        float fFloatValue3 = ((bVar.f19420b.d().h().floatValue() * length) / 100.0f) + fFloatValue;
        float f6 = 0.0f;
        for (int size2 = bVar.f19419a.size() - 1; size2 >= 0; size2--) {
            this.f19407c.set(((m) bVar.f19419a.get(size2)).getPath());
            this.f19407c.transform(matrix);
            this.f19405a.setPath(this.f19407c, false);
            float length2 = this.f19405a.getLength();
            if (fFloatValue3 > length) {
                float f7 = fFloatValue3 - length;
                if (f7 >= f6 + length2 || f6 >= f7) {
                    f5 = f6 + length2;
                    if (f5 < fFloatValue2 && f6 <= fFloatValue3) {
                        if (f5 > fFloatValue3 || fFloatValue2 >= f6) {
                            h.a(this.f19407c, fFloatValue2 < f6 ? 0.0f : (fFloatValue2 - f6) / length2, fFloatValue3 <= f5 ? (fFloatValue3 - f6) / length2 : 1.0f, 0.0f);
                            canvas.drawPath(this.f19407c, this.f19413i);
                        } else {
                            canvas.drawPath(this.f19407c, this.f19413i);
                        }
                    }
                } else {
                    h.a(this.f19407c, fFloatValue2 > length ? (fFloatValue2 - length) / length2 : 0.0f, Math.min(f7 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f19407c, this.f19413i);
                }
            } else {
                f5 = f6 + length2;
                if (f5 < fFloatValue2) {
                }
            }
            f6 += length2;
        }
        c.b("StrokeContent#applyTrimPath");
    }

    @Override // r2.a.b
    public void a() {
        this.f19409e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // p082q2.c
    public void b(List<c> list, List<c> list2) {
        s sVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof s) {
                s sVar2 = (s) cVar;
                if (sVar2.i() == q.a.INDIVIDUALLY) {
                    sVar = sVar2;
                }
            }
        }
        if (sVar != null) {
            sVar.c(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            c cVar2 = list2.get(size2);
            if (cVar2 instanceof s) {
                s sVar3 = (s) cVar2;
                if (sVar3.i() == q.a.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f19411g.add(bVar);
                    }
                    bVar = new b(sVar3);
                    sVar3.c(this);
                } else if (!(cVar2 instanceof m)) {
                    if (bVar == null) {
                        bVar = new b(sVar);
                    }
                    bVar.f19419a.add((m) cVar2);
                }
            } else if (!(cVar2 instanceof m)) {
                if (bVar == null) {
                    bVar = new b(sVar);
                }
                bVar.f19419a.add((m) cVar2);
            }
        }
        if (bVar != null) {
            this.f19411g.add(bVar);
        }
    }

    @Override // p097t2.f
    public <T> void c(T t5, B2.c<T> cVar) {
        if (t5 == j.f19196d) {
            this.f19415k.n(cVar);
            return;
        }
        if (t5 == j.f19209q) {
            this.f19414j.n(cVar);
            return;
        }
        if (t5 == j.f19191E) {
            p087r2.a<ColorFilter, ColorFilter> aVar = this.f19418n;
            if (aVar != null) {
                this.f19410f.C(aVar);
            }
            if (cVar == null) {
                this.f19418n = null;
                return;
            }
            p pVar = new p(cVar);
            this.f19418n = pVar;
            pVar.a(this);
            this.f19410f.i(this.f19418n);
        }
    }

    @Override // p097t2.f
    public void d(e eVar, int i5, List<e> list, e eVar2) {
        g.m(eVar, i5, list, eVar2, this);
    }

    @Override // p082q2.e
    public void e(RectF rectF, Matrix matrix, boolean z4) {
        c.a("StrokeContent#getBounds");
        this.f19406b.reset();
        for (int i5 = 0; i5 < this.f19411g.size(); i5++) {
            b bVar = this.f19411g.get(i5);
            for (int i6 = 0; i6 < bVar.f19419a.size(); i6++) {
                this.f19406b.addPath(((m) bVar.f19419a.get(i6)).getPath(), matrix);
            }
        }
        this.f19406b.computeBounds(this.f19408d, false);
        float fP = ((p087r2.c) this.f19414j).p();
        RectF rectF2 = this.f19408d;
        float f5 = fP / 2.0f;
        rectF2.set(rectF2.left - f5, rectF2.top - f5, rectF2.right + f5, rectF2.bottom + f5);
        rectF.set(this.f19408d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        c.b("StrokeContent#getBounds");
    }

    @Override // p082q2.e
    public void g(Canvas canvas, Matrix matrix, int i5) {
        c.a("StrokeContent#draw");
        if (h.h(matrix)) {
            c.b("StrokeContent#draw");
            return;
        }
        this.f19413i.setAlpha(g.d((int) ((((i5 / 255.0f) * ((p087r2.e) this.f19415k).p()) / 100.0f) * 255.0f), 0, 255));
        this.f19413i.setStrokeWidth(((p087r2.c) this.f19414j).p() * h.g(matrix));
        if (this.f19413i.getStrokeWidth() <= 0.0f) {
            c.b("StrokeContent#draw");
            return;
        }
        f(matrix);
        p087r2.a<ColorFilter, ColorFilter> aVar = this.f19418n;
        if (aVar != null) {
            this.f19413i.setColorFilter(aVar.h());
        }
        for (int i6 = 0; i6 < this.f19411g.size(); i6++) {
            b bVar = this.f19411g.get(i6);
            if (bVar.f19420b != null) {
                h(canvas, bVar, matrix);
            } else {
                c.a("StrokeContent#buildPath");
                this.f19406b.reset();
                for (int size = bVar.f19419a.size() - 1; size >= 0; size--) {
                    this.f19406b.addPath(((m) bVar.f19419a.get(size)).getPath(), matrix);
                }
                c.b("StrokeContent#buildPath");
                c.a("StrokeContent#drawPath");
                canvas.drawPath(this.f19406b, this.f19413i);
                c.b("StrokeContent#drawPath");
            }
        }
        c.b("StrokeContent#draw");
    }
}
