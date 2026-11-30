package de;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import be.e0;

/* JADX INFO: loaded from: classes24.dex */
public class t extends a {
    private final le.b q;
    private final String r;
    private final boolean s;
    private final ee.a<Integer, Integer> t;
    private ee.a<ColorFilter, ColorFilter> u;

    public t(com.airbnb.lottie.p pVar, le.b bVar, ke.s sVar) {
        super(pVar, bVar, sVar.b().toPaintCap(), sVar.e().toPaintJoin(), sVar.g(), sVar.i(), sVar.j(), sVar.f(), sVar.d());
        this.q = bVar;
        this.r = sVar.h();
        this.s = sVar.k();
        ee.a<Integer, Integer> aVarA = sVar.c().a();
        this.t = aVarA;
        aVarA.a(this);
        bVar.j(aVarA);
    }

    @Override // de.a, de.e
    public void d(Canvas canvas, Matrix matrix, int i, pe.b bVar) {
        if (this.s) {
            return;
        }
        this.i.setColor(((ee.b) this.t).r());
        ee.a<ColorFilter, ColorFilter> aVar = this.u;
        if (aVar != null) {
            this.i.setColorFilter(aVar.h());
        }
        super.d(canvas, matrix, i, bVar);
    }

    @Override // de.c
    public String getName() {
        return this.r;
    }

    @Override // de.a, ie.f
    public <T> void i(T t, qe.c<T> cVar) {
        super.i(t, cVar);
        if (t == e0.b) {
            this.t.o(cVar);
            return;
        }
        if (t == e0.K) {
            ee.a<ColorFilter, ColorFilter> aVar = this.u;
            if (aVar != null) {
                this.q.H(aVar);
            }
            if (cVar == null) {
                this.u = null;
                return;
            }
            ee.q qVar = new ee.q(cVar);
            this.u = qVar;
            qVar.a(this);
            this.q.j(this.t);
        }
    }
}
