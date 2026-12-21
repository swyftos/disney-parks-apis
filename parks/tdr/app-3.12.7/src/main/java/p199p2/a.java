package p199p2;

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
import p173n2.c;
import p173n2.j;
import p212q2.p;
import p238s2.e;
import p251t2.d;
import p264u2.q;
import p329z2.g;
import p329z2.h;

/* JADX INFO: compiled from: BaseStrokeContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a implements q2.a.b, k, e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.a f49846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final p277v2.a f49847f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f49849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Paint f49850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p212q2.a<?, Float> f49851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p212q2.a<?, Integer> f49852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<p212q2.a<?, Float>> f49853l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p212q2.a<?, Float> f49854m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p212q2.a<ColorFilter, ColorFilter> f49855n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PathMeasure f49842a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f49843b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f49844c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f49845d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<b> f49848g = new ArrayList();

    /* JADX INFO: compiled from: BaseStrokeContent.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<m> f49856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s f49857b;

        private b(s sVar) {
            this.f49856a = new ArrayList();
            this.f49857b = sVar;
        }
    }

    a(com.airbnb.lottie.a aVar, p277v2.a aVar2, Paint.Cap cap, Paint.Join join, float f10, d dVar, p251t2.b bVar, List<p251t2.b> list, p251t2.b bVar2) {
        p186o2.a aVar3 = new p186o2.a(1);
        this.f49850i = aVar3;
        this.f49846e = aVar;
        this.f49847f = aVar2;
        aVar3.setStyle(Paint.Style.STROKE);
        aVar3.setStrokeCap(cap);
        aVar3.setStrokeJoin(join);
        aVar3.setStrokeMiter(f10);
        this.f49852k = dVar.a();
        this.f49851j = bVar.a();
        if (bVar2 == null) {
            this.f49854m = null;
        } else {
            this.f49854m = bVar2.a();
        }
        this.f49853l = new ArrayList(list.size());
        this.f49849h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f49853l.add(list.get(i10).a());
        }
        aVar2.i(this.f49852k);
        aVar2.i(this.f49851j);
        for (int i11 = 0; i11 < this.f49853l.size(); i11++) {
            aVar2.i(this.f49853l.get(i11));
        }
        p212q2.a<?, Float> aVar4 = this.f49854m;
        if (aVar4 != null) {
            aVar2.i(aVar4);
        }
        this.f49852k.a(this);
        this.f49851j.a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f49853l.get(i12).a(this);
        }
        p212q2.a<?, Float> aVar5 = this.f49854m;
        if (aVar5 != null) {
            aVar5.a(this);
        }
    }

    private void f(Matrix matrix) {
        c.a("StrokeContent#applyDashPattern");
        if (this.f49853l.isEmpty()) {
            c.b("StrokeContent#applyDashPattern");
            return;
        }
        float fG = h.g(matrix);
        for (int i10 = 0; i10 < this.f49853l.size(); i10++) {
            this.f49849h[i10] = this.f49853l.get(i10).h().floatValue();
            if (i10 % 2 == 0) {
                float[] fArr = this.f49849h;
                if (fArr[i10] < 1.0f) {
                    fArr[i10] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f49849h;
                if (fArr2[i10] < 0.1f) {
                    fArr2[i10] = 0.1f;
                }
            }
            float[] fArr3 = this.f49849h;
            fArr3[i10] = fArr3[i10] * fG;
        }
        p212q2.a<?, Float> aVar = this.f49854m;
        this.f49850i.setPathEffect(new DashPathEffect(this.f49849h, aVar == null ? 0.0f : fG * aVar.h().floatValue()));
        c.b("StrokeContent#applyDashPattern");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f6  */
    private void h(Canvas canvas, b bVar, Matrix matrix) {
        float f10;
        c.a("StrokeContent#applyTrimPath");
        if (bVar.f49857b == null) {
            c.b("StrokeContent#applyTrimPath");
            return;
        }
        this.f49843b.reset();
        for (int size = bVar.f49856a.size() - 1; size >= 0; size--) {
            this.f49843b.addPath(((m) bVar.f49856a.get(size)).getPath(), matrix);
        }
        this.f49842a.setPath(this.f49843b, false);
        float length = this.f49842a.getLength();
        while (this.f49842a.nextContour()) {
            length += this.f49842a.getLength();
        }
        float fFloatValue = (bVar.f49857b.f().h().floatValue() * length) / 360.0f;
        float fFloatValue2 = ((bVar.f49857b.h().h().floatValue() * length) / 100.0f) + fFloatValue;
        float fFloatValue3 = ((bVar.f49857b.d().h().floatValue() * length) / 100.0f) + fFloatValue;
        float f11 = 0.0f;
        for (int size2 = bVar.f49856a.size() - 1; size2 >= 0; size2--) {
            this.f49844c.set(((m) bVar.f49856a.get(size2)).getPath());
            this.f49844c.transform(matrix);
            this.f49842a.setPath(this.f49844c, false);
            float length2 = this.f49842a.getLength();
            if (fFloatValue3 > length) {
                float f12 = fFloatValue3 - length;
                if (f12 >= f11 + length2 || f11 >= f12) {
                    f10 = f11 + length2;
                    if (f10 < fFloatValue2 && f11 <= fFloatValue3) {
                        if (f10 > fFloatValue3 || fFloatValue2 >= f11) {
                            h.a(this.f49844c, fFloatValue2 < f11 ? 0.0f : (fFloatValue2 - f11) / length2, fFloatValue3 <= f10 ? (fFloatValue3 - f11) / length2 : 1.0f, 0.0f);
                            canvas.drawPath(this.f49844c, this.f49850i);
                        } else {
                            canvas.drawPath(this.f49844c, this.f49850i);
                        }
                    }
                } else {
                    h.a(this.f49844c, fFloatValue2 > length ? (fFloatValue2 - length) / length2 : 0.0f, Math.min(f12 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f49844c, this.f49850i);
                }
            } else {
                f10 = f11 + length2;
                if (f10 < fFloatValue2) {
                }
            }
            f11 += length2;
        }
        c.b("StrokeContent#applyTrimPath");
    }

    @Override // q2.a.b
    public void a() {
        this.f49846e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // p199p2.c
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
                        this.f49848g.add(bVar);
                    }
                    bVar = new b(sVar3);
                    sVar3.c(this);
                } else if (!(cVar2 instanceof m)) {
                    if (bVar == null) {
                        bVar = new b(sVar);
                    }
                    bVar.f49856a.add((m) cVar2);
                }
            } else if (!(cVar2 instanceof m)) {
                if (bVar == null) {
                    bVar = new b(sVar);
                }
                bVar.f49856a.add((m) cVar2);
            }
        }
        if (bVar != null) {
            this.f49848g.add(bVar);
        }
    }

    @Override // p238s2.f
    public void c(e eVar, int i10, List<e> list, e eVar2) {
        g.m(eVar, i10, list, eVar2, this);
    }

    @Override // p238s2.f
    public <T> void d(T t10, A2.c<T> cVar) {
        if (t10 == j.f48790d) {
            this.f49852k.n(cVar);
            return;
        }
        if (t10 == j.f48803q) {
            this.f49851j.n(cVar);
            return;
        }
        if (t10 == j.f48785E) {
            p212q2.a<ColorFilter, ColorFilter> aVar = this.f49855n;
            if (aVar != null) {
                this.f49847f.C(aVar);
            }
            if (cVar == null) {
                this.f49855n = null;
                return;
            }
            p pVar = new p(cVar);
            this.f49855n = pVar;
            pVar.a(this);
            this.f49847f.i(this.f49855n);
        }
    }

    @Override // p199p2.e
    public void e(RectF rectF, Matrix matrix, boolean z10) {
        c.a("StrokeContent#getBounds");
        this.f49843b.reset();
        for (int i10 = 0; i10 < this.f49848g.size(); i10++) {
            b bVar = this.f49848g.get(i10);
            for (int i11 = 0; i11 < bVar.f49856a.size(); i11++) {
                this.f49843b.addPath(((m) bVar.f49856a.get(i11)).getPath(), matrix);
            }
        }
        this.f49843b.computeBounds(this.f49845d, false);
        float fP = ((p212q2.c) this.f49851j).p();
        RectF rectF2 = this.f49845d;
        float f10 = fP / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.f49845d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        c.b("StrokeContent#getBounds");
    }

    @Override // p199p2.e
    public void g(Canvas canvas, Matrix matrix, int i10) {
        c.a("StrokeContent#draw");
        if (h.h(matrix)) {
            c.b("StrokeContent#draw");
            return;
        }
        this.f49850i.setAlpha(g.d((int) ((((i10 / 255.0f) * ((p212q2.e) this.f49852k).p()) / 100.0f) * 255.0f), 0, 255));
        this.f49850i.setStrokeWidth(((p212q2.c) this.f49851j).p() * h.g(matrix));
        if (this.f49850i.getStrokeWidth() <= 0.0f) {
            c.b("StrokeContent#draw");
            return;
        }
        f(matrix);
        p212q2.a<ColorFilter, ColorFilter> aVar = this.f49855n;
        if (aVar != null) {
            this.f49850i.setColorFilter(aVar.h());
        }
        for (int i11 = 0; i11 < this.f49848g.size(); i11++) {
            b bVar = this.f49848g.get(i11);
            if (bVar.f49857b != null) {
                h(canvas, bVar, matrix);
            } else {
                c.a("StrokeContent#buildPath");
                this.f49843b.reset();
                for (int size = bVar.f49856a.size() - 1; size >= 0; size--) {
                    this.f49843b.addPath(((m) bVar.f49856a.get(size)).getPath(), matrix);
                }
                c.b("StrokeContent#buildPath");
                c.a("StrokeContent#drawPath");
                canvas.drawPath(this.f49843b, this.f49850i);
                c.b("StrokeContent#drawPath");
            }
        }
        c.b("StrokeContent#draw");
    }
}
