package ne;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class d0 {
    private static final oe.c.a a = oe.c.a.a("nm", "p", "s", "r", "hd");

    static ke.l a(oe.c cVar, be.j jVar) throws IOException {
        String strP = null;
        je.o<PointF, PointF> oVarB = null;
        je.f fVarI = null;
        je.b bVarE = null;
        boolean zD = false;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                strP = cVar.P();
            } else if (iY == 1) {
                oVarB = a.b(cVar, jVar);
            } else if (iY == 2) {
                fVarI = d.i(cVar, jVar);
            } else if (iY == 3) {
                bVarE = d.e(cVar, jVar);
            } else if (iY != 4) {
                cVar.c0();
            } else {
                zD = cVar.D();
            }
        }
        return new ke.l(strP, oVarB, fVarI, bVarE, zD);
    }
}
