package ee;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes24.dex */
public class c implements ee.a.b {
    private final le.b a;
    private final ee.a.b b;
    private final ee.a<Integer, Integer> c;
    private final d d;
    private final d e;
    private final d f;
    private final d g;
    private Matrix h;

    class a extends qe.c<Float> {
        final /* synthetic */ qe.c d;

        a(qe.c cVar) {
            this.d = cVar;
        }

        @Override // qe.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float a(qe.b<Float> bVar) {
            Float f = (Float) this.d.a(bVar);
            if (f == null) {
                return null;
            }
            return Float.valueOf(f.floatValue() * 2.55f);
        }
    }

    public c(ee.a.b bVar, le.b bVar2, ne.j jVar) {
        this.b = bVar;
        this.a = bVar2;
        ee.a<Integer, Integer> aVarA = jVar.a().a();
        this.c = aVarA;
        aVarA.a(this);
        bVar2.j(aVarA);
        d dVarA = jVar.d().a();
        this.d = dVarA;
        dVarA.a(this);
        bVar2.j(dVarA);
        d dVarA2 = jVar.b().a();
        this.e = dVarA2;
        dVarA2.a(this);
        bVar2.j(dVarA2);
        d dVarA3 = jVar.c().a();
        this.f = dVarA3;
        dVarA3.a(this);
        bVar2.j(dVarA3);
        d dVarA4 = jVar.e().a();
        this.g = dVarA4;
        dVarA4.a(this);
        bVar2.j(dVarA4);
    }

    public pe.b a(Matrix matrix, int i) {
        float fR = this.e.r() * 0.017453292f;
        float fFloatValue = this.f.h().floatValue();
        double d = fR;
        float fSin = ((float) Math.sin(d)) * fFloatValue;
        float fCos = ((float) Math.cos(d + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = this.g.h().floatValue();
        int iIntValue = this.c.h().intValue();
        pe.b bVar = new pe.b(fFloatValue2 * 0.33f, fSin, fCos, Color.argb(Math.round((this.d.h().floatValue() * i) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        bVar.k(matrix);
        if (this.h == null) {
            this.h = new Matrix();
        }
        this.a.x.f().invert(this.h);
        bVar.k(this.h);
        return bVar;
    }

    public void b(qe.c<Integer> cVar) {
        this.c.o(cVar);
    }

    public void c(qe.c<Float> cVar) {
        this.e.o(cVar);
    }

    public void d(qe.c<Float> cVar) {
        this.f.o(cVar);
    }

    public void e(qe.c<Float> cVar) {
        if (cVar == null) {
            this.d.o(null);
        } else {
            this.d.o(new a(cVar));
        }
    }

    public void f(qe.c<Float> cVar) {
        this.g.o(cVar);
    }

    @Override // ee.a.b
    public void g() {
        this.b.g();
    }
}
