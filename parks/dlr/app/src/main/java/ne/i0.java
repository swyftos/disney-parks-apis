package ne;

import android.graphics.Path;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class i0 {
    private static final oe.c.a a = oe.c.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    static ke.p a(oe.c cVar, be.j jVar) throws IOException {
        je.d dVar = null;
        String strP = null;
        je.a aVarC = null;
        boolean zD = false;
        boolean zD2 = false;
        int iK = 1;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                strP = cVar.P();
            } else if (iY == 1) {
                aVarC = d.c(cVar, jVar);
            } else if (iY == 2) {
                dVar = d.h(cVar, jVar);
            } else if (iY == 3) {
                zD = cVar.D();
            } else if (iY == 4) {
                iK = cVar.K();
            } else if (iY != 5) {
                cVar.b0();
                cVar.c0();
            } else {
                zD2 = cVar.D();
            }
        }
        if (dVar == null) {
            dVar = new je.d(Collections.singletonList(new qe.a(100)));
        }
        return new ke.p(strP, zD, iK == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarC, dVar, zD2);
    }
}
