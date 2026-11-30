package ne;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
class d0 {
    private static final oe.c.a a = oe.c.a.a("nm", "p", "s", "r", "hd");

    static ke.l a(oe.c cVar, be.j jVar) throws IOException {
        String strU = null;
        je.o<PointF, PointF> oVarB = null;
        je.f fVarI = null;
        je.b bVarE = null;
        boolean zH = false;
        while (cVar.F()) {
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                strU = cVar.U();
            } else if (iD0 == 1) {
                oVarB = a.b(cVar, jVar);
            } else if (iD0 == 2) {
                fVarI = d.i(cVar, jVar);
            } else if (iD0 == 3) {
                bVarE = d.e(cVar, jVar);
            } else if (iD0 != 4) {
                cVar.j0();
            } else {
                zH = cVar.H();
            }
        }
        return new ke.l(strU, oVarB, fVarI, bVarE, zH);
    }
}
