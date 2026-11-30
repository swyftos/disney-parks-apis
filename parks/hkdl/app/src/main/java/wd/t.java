package wd;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import ud.e0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class t extends a {
    private final ee.b q;
    private final String r;
    private final boolean s;
    private final xd.a<Integer, Integer> t;
    private xd.a<ColorFilter, ColorFilter> u;

    public t(com.airbnb.lottie.p pVar, ee.b bVar, de.s sVar) {
        super(pVar, bVar, sVar.b().toPaintCap(), sVar.e().toPaintJoin(), sVar.g(), sVar.i(), sVar.j(), sVar.f(), sVar.d());
        this.q = bVar;
        this.r = sVar.h();
        this.s = sVar.k();
        xd.a<Integer, Integer> aVarJ = sVar.c().j();
        this.t = aVarJ;
        aVarJ.a(this);
        bVar.j(aVarJ);
    }

    @Override // wd.c
    public String getName() {
        return this.r;
    }

    @Override // wd.a, be.f
    public <T> void h(T t, je.c<T> cVar) {
        super.h(t, cVar);
        if (t == e0.b) {
            this.t.o(cVar);
            return;
        }
        if (t == e0.K) {
            xd.a<ColorFilter, ColorFilter> aVar = this.u;
            if (aVar != null) {
                this.q.H(aVar);
            }
            if (cVar == null) {
                this.u = null;
                return;
            }
            xd.q qVar = new xd.q(cVar);
            this.u = qVar;
            qVar.a(this);
            this.q.j(this.t);
        }
    }

    @Override // wd.a, wd.e
    public void i(Canvas canvas, Matrix matrix, int i, ie.b bVar) {
        if (this.s) {
            return;
        }
        this.i.setColor(((xd.b) this.t).r());
        xd.a<ColorFilter, ColorFilter> aVar = this.u;
        if (aVar != null) {
            this.i.setColorFilter(aVar.h());
        }
        super.i(canvas, matrix, i, bVar);
    }
}
