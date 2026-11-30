package wd;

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
import ud.e0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public abstract class a implements xd.a.b, k, e {
    private final com.airbnb.lottie.p e;
    protected final ee.b f;
    private final float[] h;
    final Paint i;
    private final xd.a<?, Float> j;
    private final xd.a<?, Integer> k;
    private final List<xd.a<?, Float>> l;
    private final xd.a<?, Float> m;
    private xd.a<ColorFilter, ColorFilter> n;
    private xd.a<Float, Float> o;
    float p;
    private final PathMeasure a = new PathMeasure();
    private final Path b = new Path();
    private final Path c = new Path();
    private final RectF d = new RectF();
    private final List<b> g = new ArrayList();

    private static final class b {
        private final List<m> a;
        private final u b;

        private b(u uVar) {
            this.a = new ArrayList();
            this.b = uVar;
        }
    }

    a(com.airbnb.lottie.p pVar, ee.b bVar, Paint.Cap cap, Paint.Join join, float f, ce.d dVar, ce.b bVar2, List<ce.b> list, ce.b bVar3) {
        vd.a aVar = new vd.a(1);
        this.i = aVar;
        this.p = 0.0f;
        this.e = pVar;
        this.f = bVar;
        aVar.setStyle(Paint.Style.STROKE);
        aVar.setStrokeCap(cap);
        aVar.setStrokeJoin(join);
        aVar.setStrokeMiter(f);
        this.k = dVar.j();
        this.j = bVar2.j();
        if (bVar3 == null) {
            this.m = null;
        } else {
            this.m = bVar3.j();
        }
        this.l = new ArrayList(list.size());
        this.h = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.l.add(list.get(i).j());
        }
        bVar.j(this.k);
        bVar.j(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            bVar.j(this.l.get(i2));
        }
        xd.a<?, Float> aVar2 = this.m;
        if (aVar2 != null) {
            bVar.j(aVar2);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.l.get(i3).a(this);
        }
        xd.a<?, Float> aVar3 = this.m;
        if (aVar3 != null) {
            aVar3.a(this);
        }
        if (bVar.x() != null) {
            xd.d dVarJ = bVar.x().a().j();
            this.o = dVarJ;
            dVarJ.a(this);
            bVar.j(this.o);
        }
    }

    private void c() {
        if (ud.f.h()) {
            ud.f.b("StrokeContent#applyDashPattern");
        }
        if (this.l.isEmpty()) {
            if (ud.f.h()) {
                ud.f.c("StrokeContent#applyDashPattern");
                return;
            }
            return;
        }
        for (int i = 0; i < this.l.size(); i++) {
            this.h[i] = this.l.get(i).h().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.h;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.h;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
        }
        xd.a<?, Float> aVar = this.m;
        this.i.setPathEffect(new DashPathEffect(this.h, aVar == null ? 0.0f : aVar.h().floatValue()));
        if (ud.f.h()) {
            ud.f.c("StrokeContent#applyDashPattern");
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0123  */
    private void j(Canvas canvas, b bVar) {
        float f;
        if (ud.f.h()) {
            ud.f.b("StrokeContent#applyTrimPath");
        }
        if (bVar.b == null) {
            if (ud.f.h()) {
                ud.f.c("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.b.reset();
        for (int size = bVar.a.size() - 1; size >= 0; size--) {
            this.b.addPath(((m) bVar.a.get(size)).getPath());
        }
        float fFloatValue = bVar.b.j().h().floatValue() / 100.0f;
        float fFloatValue2 = bVar.b.f().h().floatValue() / 100.0f;
        float fFloatValue3 = bVar.b.h().h().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.b, this.i);
            if (ud.f.h()) {
                ud.f.c("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.a.setPath(this.b, false);
        float length = this.a.getLength();
        while (this.a.nextContour()) {
            length += this.a.getLength();
        }
        float f2 = fFloatValue3 * length;
        float f3 = (fFloatValue * length) + f2;
        float fMin = Math.min((fFloatValue2 * length) + f2, (f3 + length) - 1.0f);
        float f4 = 0.0f;
        for (int size2 = bVar.a.size() - 1; size2 >= 0; size2--) {
            this.c.set(((m) bVar.a.get(size2)).getPath());
            this.a.setPath(this.c, false);
            float length2 = this.a.getLength();
            if (fMin > length) {
                float f5 = fMin - length;
                if (f5 >= f4 + length2 || f4 >= f5) {
                    f = f4 + length2;
                    if (f < f3 && f4 <= fMin) {
                        if (f > fMin || f3 >= f4) {
                            ie.l.a(this.c, f3 < f4 ? 0.0f : (f3 - f4) / length2, fMin > f ? 1.0f : (fMin - f4) / length2, 0.0f);
                            canvas.drawPath(this.c, this.i);
                        } else {
                            canvas.drawPath(this.c, this.i);
                        }
                    }
                } else {
                    ie.l.a(this.c, f3 > length ? (f3 - length) / length2 : 0.0f, Math.min(f5 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.c, this.i);
                }
            } else {
                f = f4 + length2;
                if (f < f3) {
                }
            }
            f4 += length2;
        }
        if (ud.f.h()) {
            ud.f.c("StrokeContent#applyTrimPath");
        }
    }

    @Override // wd.e
    public void b(RectF rectF, Matrix matrix, boolean z) {
        if (ud.f.h()) {
            ud.f.b("StrokeContent#getBounds");
        }
        this.b.reset();
        for (int i = 0; i < this.g.size(); i++) {
            b bVar = this.g.get(i);
            for (int i2 = 0; i2 < bVar.a.size(); i2++) {
                this.b.addPath(((m) bVar.a.get(i2)).getPath(), matrix);
            }
        }
        this.b.computeBounds(this.d, false);
        float fR = ((xd.d) this.j).r();
        RectF rectF2 = this.d;
        float f = fR / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        if (ud.f.h()) {
            ud.f.c("StrokeContent#getBounds");
        }
    }

    @Override // xd.a.b
    public void d() {
        this.e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // wd.c
    public void e(List<c> list, List<c> list2) {
        u uVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof u) {
                u uVar2 = (u) cVar;
                if (uVar2.k() == de.t.a.INDIVIDUALLY) {
                    uVar = uVar2;
                }
            }
        }
        if (uVar != null) {
            uVar.c(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            c cVar2 = list2.get(size2);
            if (cVar2 instanceof u) {
                u uVar3 = (u) cVar2;
                if (uVar3.k() == de.t.a.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.g.add(bVar);
                    }
                    bVar = new b(uVar3);
                    uVar3.c(this);
                } else if (!(cVar2 instanceof m)) {
                    if (bVar == null) {
                        bVar = new b(uVar);
                    }
                    bVar.a.add((m) cVar2);
                }
            } else if (!(cVar2 instanceof m)) {
                if (bVar == null) {
                    bVar = new b(uVar);
                }
                bVar.a.add((m) cVar2);
            }
        }
        if (bVar != null) {
            this.g.add(bVar);
        }
    }

    @Override // be.f
    public void f(be.e eVar, int i, List<be.e> list, be.e eVar2) {
        ie.j.k(eVar, i, list, eVar2, this);
    }

    @Override // be.f
    public <T> void h(T t, je.c<T> cVar) {
        if (t == e0.d) {
            this.k.o(cVar);
            return;
        }
        if (t == e0.s) {
            this.j.o(cVar);
            return;
        }
        if (t == e0.K) {
            xd.a<ColorFilter, ColorFilter> aVar = this.n;
            if (aVar != null) {
                this.f.H(aVar);
            }
            if (cVar == null) {
                this.n = null;
                return;
            }
            xd.q qVar = new xd.q(cVar);
            this.n = qVar;
            qVar.a(this);
            this.f.j(this.n);
            return;
        }
        if (t == e0.j) {
            xd.a<Float, Float> aVar2 = this.o;
            if (aVar2 != null) {
                aVar2.o(cVar);
                return;
            }
            xd.q qVar2 = new xd.q(cVar);
            this.o = qVar2;
            qVar2.a(this);
            this.f.j(this.o);
        }
    }

    @Override // wd.e
    public void i(Canvas canvas, Matrix matrix, int i, ie.b bVar) {
        if (ud.f.h()) {
            ud.f.b("StrokeContent#draw");
        }
        if (ie.l.h(matrix)) {
            if (ud.f.h()) {
                ud.f.c("StrokeContent#draw");
                return;
            }
            return;
        }
        float fIntValue = this.k.h().intValue() / 100.0f;
        this.i.setAlpha(ie.j.c((int) (i * fIntValue), 0, 255));
        this.i.setStrokeWidth(((xd.d) this.j).r());
        if (this.i.getStrokeWidth() <= 0.0f) {
            if (ud.f.h()) {
                ud.f.c("StrokeContent#draw");
                return;
            }
            return;
        }
        c();
        xd.a<ColorFilter, ColorFilter> aVar = this.n;
        if (aVar != null) {
            this.i.setColorFilter(aVar.h());
        }
        xd.a<Float, Float> aVar2 = this.o;
        if (aVar2 != null) {
            float fFloatValue = aVar2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.i.setMaskFilter(null);
            } else if (fFloatValue != this.p) {
                this.i.setMaskFilter(this.f.y(fFloatValue));
            }
            this.p = fFloatValue;
        }
        if (bVar != null) {
            bVar.c((int) (fIntValue * 255.0f), this.i);
        }
        canvas.save();
        canvas.concat(matrix);
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            b bVar2 = this.g.get(i2);
            if (bVar2.b != null) {
                j(canvas, bVar2);
            } else {
                if (ud.f.h()) {
                    ud.f.b("StrokeContent#buildPath");
                }
                this.b.reset();
                for (int size = bVar2.a.size() - 1; size >= 0; size--) {
                    this.b.addPath(((m) bVar2.a.get(size)).getPath());
                }
                if (ud.f.h()) {
                    ud.f.c("StrokeContent#buildPath");
                    ud.f.b("StrokeContent#drawPath");
                }
                canvas.drawPath(this.b, this.i);
                if (ud.f.h()) {
                    ud.f.c("StrokeContent#drawPath");
                }
            }
        }
        canvas.restore();
        if (ud.f.h()) {
            ud.f.c("StrokeContent#draw");
        }
    }
}
