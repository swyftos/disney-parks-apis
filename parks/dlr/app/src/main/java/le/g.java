package le;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import be.e0;
import be.j;
import com.airbnb.lottie.p;
import java.util.Collections;
import java.util.List;
import ke.q;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class g extends b {
    private final de.d E;
    private final c F;
    private ee.c G;

    g(p pVar, e eVar, c cVar, j jVar) {
        super(pVar, eVar);
        this.F = cVar;
        de.d dVar = new de.d(pVar, this, new q("__container", eVar.o(), false), jVar);
        this.E = dVar;
        List<de.c> list = Collections.EMPTY_LIST;
        dVar.h(list, list);
        if (z() != null) {
            this.G = new ee.c(this, this, z());
        }
    }

    @Override // le.b
    protected void I(ie.e eVar, int i, List<ie.e> list, ie.e eVar2) {
        this.E.c(eVar, i, list, eVar2);
    }

    @Override // le.b, de.e
    public void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        this.E.e(rectF, this.o, z);
    }

    @Override // le.b, ie.f
    public <T> void i(T t, qe.c<T> cVar) {
        ee.c cVar2;
        ee.c cVar3;
        ee.c cVar4;
        ee.c cVar5;
        ee.c cVar6;
        super.i(t, cVar);
        if (t == e0.e && (cVar6 = this.G) != null) {
            cVar6.b(cVar);
            return;
        }
        if (t == e0.G && (cVar5 = this.G) != null) {
            cVar5.e(cVar);
            return;
        }
        if (t == e0.H && (cVar4 = this.G) != null) {
            cVar4.c(cVar);
            return;
        }
        if (t == e0.I && (cVar3 = this.G) != null) {
            cVar3.d(cVar);
        } else {
            if (t != e0.J || (cVar2 = this.G) == null) {
                return;
            }
            cVar2.f(cVar);
        }
    }

    @Override // le.b
    void u(Canvas canvas, Matrix matrix, int i, pe.b bVar) {
        ee.c cVar = this.G;
        if (cVar != null) {
            bVar = cVar.a(matrix, i);
        }
        this.E.d(canvas, matrix, i, bVar);
    }

    @Override // le.b
    public ke.a x() {
        ke.a aVarX = super.x();
        return aVarX != null ? aVarX : this.F.x();
    }
}
