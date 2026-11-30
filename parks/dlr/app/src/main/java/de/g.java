package de;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import be.e0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class g implements e, ee.a.b, k {
    private final Path a;
    private final Paint b;
    private final le.b c;
    private final String d;
    private final boolean e;
    private final List<m> f;
    private final ee.a<Integer, Integer> g;
    private final ee.a<Integer, Integer> h;
    private ee.a<ColorFilter, ColorFilter> i;
    private final com.airbnb.lottie.p j;
    private ee.a<Float, Float> k;
    float l;

    public g(com.airbnb.lottie.p pVar, le.b bVar, ke.p pVar2) {
        Path path = new Path();
        this.a = path;
        this.b = new ce.a(1);
        this.f = new ArrayList();
        this.c = bVar;
        this.d = pVar2.d();
        this.e = pVar2.f();
        this.j = pVar;
        if (bVar.x() != null) {
            ee.d dVarA = bVar.x().a().a();
            this.k = dVarA;
            dVarA.a(this);
            bVar.j(this.k);
        }
        if (pVar2.b() == null || pVar2.e() == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(pVar2.c());
        ee.a<Integer, Integer> aVarA = pVar2.b().a();
        this.g = aVarA;
        aVarA.a(this);
        bVar.j(aVarA);
        ee.a<Integer, Integer> aVarA2 = pVar2.e().a();
        this.h = aVarA2;
        aVarA2.a(this);
        bVar.j(aVarA2);
    }

    @Override // ie.f
    public void c(ie.e eVar, int i, List<ie.e> list, ie.e eVar2) {
        pe.j.k(eVar, i, list, eVar2, this);
    }

    @Override // de.e
    public void d(Canvas canvas, Matrix matrix, int i, pe.b bVar) {
        if (this.e) {
            return;
        }
        if (be.f.h()) {
            be.f.b("FillContent#draw");
        }
        int iR = ((ee.b) this.g).r();
        float fIntValue = this.h.h().intValue() / 100.0f;
        this.b.setColor((pe.j.c((int) (i * fIntValue), 0, 255) << 24) | (iR & 16777215));
        ee.a<ColorFilter, ColorFilter> aVar = this.i;
        if (aVar != null) {
            this.b.setColorFilter(aVar.h());
        }
        ee.a<Float, Float> aVar2 = this.k;
        if (aVar2 != null) {
            float fFloatValue = aVar2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.b.setMaskFilter(null);
            } else if (fFloatValue != this.l) {
                this.b.setMaskFilter(this.c.y(fFloatValue));
            }
            this.l = fFloatValue;
        }
        if (bVar != null) {
            bVar.c((int) (fIntValue * 255.0f), this.b);
        } else {
            this.b.clearShadowLayer();
        }
        this.a.reset();
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            this.a.addPath(this.f.get(i2).getPath(), matrix);
        }
        canvas.drawPath(this.a, this.b);
        if (be.f.h()) {
            be.f.c("FillContent#draw");
        }
    }

    @Override // de.e
    public void e(RectF rectF, Matrix matrix, boolean z) {
        this.a.reset();
        for (int i = 0; i < this.f.size(); i++) {
            this.a.addPath(this.f.get(i).getPath(), matrix);
        }
        this.a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // ee.a.b
    public void g() {
        this.j.invalidateSelf();
    }

    @Override // de.c
    public String getName() {
        return this.d;
    }

    @Override // de.c
    public void h(List<c> list, List<c> list2) {
        for (int i = 0; i < list2.size(); i++) {
            c cVar = list2.get(i);
            if (cVar instanceof m) {
                this.f.add((m) cVar);
            }
        }
    }

    @Override // ie.f
    public <T> void i(T t, qe.c<T> cVar) {
        if (t == e0.a) {
            this.g.o(cVar);
            return;
        }
        if (t == e0.d) {
            this.h.o(cVar);
            return;
        }
        if (t == e0.K) {
            ee.a<ColorFilter, ColorFilter> aVar = this.i;
            if (aVar != null) {
                this.c.H(aVar);
            }
            if (cVar == null) {
                this.i = null;
                return;
            }
            ee.q qVar = new ee.q(cVar);
            this.i = qVar;
            qVar.a(this);
            this.c.j(this.i);
            return;
        }
        if (t == e0.j) {
            ee.a<Float, Float> aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.o(cVar);
                return;
            }
            ee.q qVar2 = new ee.q(cVar);
            this.k = qVar2;
            qVar2.a(this);
            this.c.j(this.k);
        }
    }
}
