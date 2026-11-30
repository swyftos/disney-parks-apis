package ne;

import android.graphics.Path;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes24.dex */
class i0 {
    private static final oe.c.a a = oe.c.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    static ke.p a(oe.c cVar, be.j jVar) throws IOException {
        je.d dVar = null;
        String strU = null;
        je.a aVarC = null;
        boolean zH = false;
        boolean zH2 = false;
        int iM = 1;
        while (cVar.F()) {
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                strU = cVar.U();
            } else if (iD0 == 1) {
                aVarC = d.c(cVar, jVar);
            } else if (iD0 == 2) {
                dVar = d.h(cVar, jVar);
            } else if (iD0 == 3) {
                zH = cVar.H();
            } else if (iD0 == 4) {
                iM = cVar.M();
            } else if (iD0 != 5) {
                cVar.i0();
                cVar.j0();
            } else {
                zH2 = cVar.H();
            }
        }
        if (dVar == null) {
            dVar = new je.d(Collections.singletonList(new qe.a(100)));
        }
        return new ke.p(strU, zH, iM == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarC, dVar, zH2);
    }
}
