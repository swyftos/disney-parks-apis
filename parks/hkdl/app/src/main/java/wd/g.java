package wd;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import ud.e0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class g implements e, xd.a.b, k {
    private final Path a;
    private final Paint b;
    private final ee.b c;
    private final String d;
    private final boolean e;
    private final List<m> f;
    private final xd.a<Integer, Integer> g;
    private final xd.a<Integer, Integer> h;
    private xd.a<ColorFilter, ColorFilter> i;
    private final com.airbnb.lottie.p j;
    private xd.a<Float, Float> k;
    float l;

    public g(com.airbnb.lottie.p pVar, ee.b bVar, de.p pVar2) {
        Path path = new Path();
        this.a = path;
        this.b = new vd.a(1);
        this.f = new ArrayList();
        this.c = bVar;
        this.d = pVar2.d();
        this.e = pVar2.f();
        this.j = pVar;
        if (bVar.x() != null) {
            xd.d dVarJ = bVar.x().a().j();
            this.k = dVarJ;
            dVarJ.a(this);
            bVar.j(this.k);
        }
        if (pVar2.b() == null || pVar2.e() == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(pVar2.c());
        xd.a<Integer, Integer> aVarJ = pVar2.b().j();
        this.g = aVarJ;
        aVarJ.a(this);
        bVar.j(aVarJ);
        xd.a<Integer, Integer> aVarJ2 = pVar2.e().j();
        this.h = aVarJ2;
        aVarJ2.a(this);
        bVar.j(aVarJ2);
    }

    @Override // wd.e
    public void b(RectF rectF, Matrix matrix, boolean z) {
        this.a.reset();
        for (int i = 0; i < this.f.size(); i++) {
            this.a.addPath(this.f.get(i).getPath(), matrix);
        }
        this.a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // xd.a.b
    public void d() {
        this.j.invalidateSelf();
    }

    @Override // wd.c
    public void e(List<c> list, List<c> list2) {
        for (int i = 0; i < list2.size(); i++) {
            c cVar = list2.get(i);
            if (cVar instanceof m) {
                this.f.add((m) cVar);
            }
        }
    }

    @Override // be.f
    public void f(be.e eVar, int i, List<be.e> list, be.e eVar2) {
        ie.j.k(eVar, i, list, eVar2, this);
    }

    @Override // wd.c
    public String getName() {
        return this.d;
    }

    @Override // be.f
    public <T> void h(T t, je.c<T> cVar) {
        if (t == e0.a) {
            this.g.o(cVar);
            return;
        }
        if (t == e0.d) {
            this.h.o(cVar);
            return;
        }
        if (t == e0.K) {
            xd.a<ColorFilter, ColorFilter> aVar = this.i;
            if (aVar != null) {
                this.c.H(aVar);
            }
            if (cVar == null) {
                this.i = null;
                return;
            }
            xd.q qVar = new xd.q(cVar);
            this.i = qVar;
            qVar.a(this);
            this.c.j(this.i);
            return;
        }
        if (t == e0.j) {
            xd.a<Float, Float> aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.o(cVar);
                return;
            }
            xd.q qVar2 = new xd.q(cVar);
            this.k = qVar2;
            qVar2.a(this);
            this.c.j(this.k);
        }
    }

    @Override // wd.e
    public void i(Canvas canvas, Matrix matrix, int i, ie.b bVar) {
        if (this.e) {
            return;
        }
        if (ud.f.h()) {
            ud.f.b("FillContent#draw");
        }
        int iR = ((xd.b) this.g).r();
        float fIntValue = this.h.h().intValue() / 100.0f;
        this.b.setColor((ie.j.c((int) (i * fIntValue), 0, 255) << 24) | (iR & 16777215));
        xd.a<ColorFilter, ColorFilter> aVar = this.i;
        if (aVar != null) {
            this.b.setColorFilter(aVar.h());
        }
        xd.a<Float, Float> aVar2 = this.k;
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
        if (ud.f.h()) {
            ud.f.c("FillContent#draw");
        }
    }
}
