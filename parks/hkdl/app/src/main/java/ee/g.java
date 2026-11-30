package ee;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.p;
import de.q;
import java.util.Collections;
import java.util.List;
import ud.e0;
import ud.j;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class g extends b {
    private final wd.d E;
    private final c F;
    private xd.c G;

    g(p pVar, e eVar, c cVar, j jVar) {
        super(pVar, eVar);
        this.F = cVar;
        wd.d dVar = new wd.d(pVar, this, new q("__container", eVar.o(), false), jVar);
        this.E = dVar;
        List<wd.c> list = Collections.EMPTY_LIST;
        dVar.e(list, list);
        if (z() != null) {
            this.G = new xd.c(this, this, z());
        }
    }

    @Override // ee.b
    protected void I(be.e eVar, int i, List<be.e> list, be.e eVar2) {
        this.E.f(eVar, i, list, eVar2);
    }

    @Override // ee.b, wd.e
    public void b(RectF rectF, Matrix matrix, boolean z) {
        super.b(rectF, matrix, z);
        this.E.b(rectF, this.o, z);
    }

    @Override // ee.b, be.f
    public <T> void h(T t, je.c<T> cVar) {
        xd.c cVar2;
        xd.c cVar3;
        xd.c cVar4;
        xd.c cVar5;
        xd.c cVar6;
        super.h(t, cVar);
        if (t == e0.e && (cVar6 = this.G) != null) {
            cVar6.b(cVar);
            return;
        }
        if (t == e0.G && (cVar5 = this.G) != null) {
            cVar5.f(cVar);
            return;
        }
        if (t == e0.H && (cVar4 = this.G) != null) {
            cVar4.c(cVar);
            return;
        }
        if (t == e0.I && (cVar3 = this.G) != null) {
            cVar3.e(cVar);
        } else {
            if (t != e0.J || (cVar2 = this.G) == null) {
                return;
            }
            cVar2.g(cVar);
        }
    }

    @Override // ee.b
    void u(Canvas canvas, Matrix matrix, int i, ie.b bVar) {
        xd.c cVar = this.G;
        if (cVar != null) {
            bVar = cVar.a(matrix, i);
        }
        this.E.i(canvas, matrix, i, bVar);
    }

    @Override // ee.b
    public de.a x() {
        de.a aVarX = super.x();
        return aVarX != null ? aVarX : this.F.x();
    }
}
