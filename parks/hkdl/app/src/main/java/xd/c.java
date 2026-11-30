package xd;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class c implements xd.a.b {
    private final ee.b a;
    private final xd.a.b b;
    private final xd.a<Integer, Integer> c;
    private final d d;
    private final d e;
    private final d f;
    private final d g;
    private Matrix h;

    class a extends je.c<Float> {
        final /* synthetic */ je.c d;

        a(je.c cVar) {
            this.d = cVar;
        }

        @Override // je.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float a(je.b<Float> bVar) {
            Float f = (Float) this.d.a(bVar);
            if (f == null) {
                return null;
            }
            return Float.valueOf(f.floatValue() * 2.55f);
        }
    }

    public c(xd.a.b bVar, ee.b bVar2, ge.j jVar) {
        this.b = bVar;
        this.a = bVar2;
        xd.a<Integer, Integer> aVarJ = jVar.a().j();
        this.c = aVarJ;
        aVarJ.a(this);
        bVar2.j(aVarJ);
        d dVarJ = jVar.d().j();
        this.d = dVarJ;
        dVarJ.a(this);
        bVar2.j(dVarJ);
        d dVarJ2 = jVar.b().j();
        this.e = dVarJ2;
        dVarJ2.a(this);
        bVar2.j(dVarJ2);
        d dVarJ3 = jVar.c().j();
        this.f = dVarJ3;
        dVarJ3.a(this);
        bVar2.j(dVarJ3);
        d dVarJ4 = jVar.e().j();
        this.g = dVarJ4;
        dVarJ4.a(this);
        bVar2.j(dVarJ4);
    }

    public ie.b a(Matrix matrix, int i) {
        float fR = this.e.r() * 0.017453292f;
        float fFloatValue = this.f.h().floatValue();
        double d = fR;
        float fSin = ((float) Math.sin(d)) * fFloatValue;
        float fCos = ((float) Math.cos(d + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = this.g.h().floatValue();
        int iIntValue = this.c.h().intValue();
        ie.b bVar = new ie.b(fFloatValue2 * 0.33f, fSin, fCos, Color.argb(Math.round((this.d.h().floatValue() * i) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        bVar.k(matrix);
        if (this.h == null) {
            this.h = new Matrix();
        }
        this.a.x.f().invert(this.h);
        bVar.k(this.h);
        return bVar;
    }

    public void b(je.c<Integer> cVar) {
        this.c.o(cVar);
    }

    public void c(je.c<Float> cVar) {
        this.e.o(cVar);
    }

    @Override // xd.a.b
    public void d() {
        this.b.d();
    }

    public void e(je.c<Float> cVar) {
        this.f.o(cVar);
    }

    public void f(je.c<Float> cVar) {
        if (cVar == null) {
            this.d.o(null);
        } else {
            this.d.o(new a(cVar));
        }
    }

    public void g(je.c<Float> cVar) {
        this.g.o(cVar);
    }
}
