package ge;

import android.graphics.Path;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class i0 {
    private static final he.c.a a = he.c.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    static de.p a(he.c cVar, ud.j jVar) throws IOException {
        ce.d dVar = null;
        String strB = null;
        ce.a aVarC = null;
        boolean zQ = false;
        boolean zQ2 = false;
        int iY = 1;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                strB = cVar.B();
            } else if (iS == 1) {
                aVarC = d.c(cVar, jVar);
            } else if (iS == 2) {
                dVar = d.h(cVar, jVar);
            } else if (iS == 3) {
                zQ = cVar.q();
            } else if (iS == 4) {
                iY = cVar.y();
            } else if (iS != 5) {
                cVar.T();
                cVar.V();
            } else {
                zQ2 = cVar.q();
            }
        }
        if (dVar == null) {
            dVar = new ce.d(Collections.singletonList(new je.a(100)));
        }
        return new de.p(strB, zQ, iY == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarC, dVar, zQ2);
    }
}
