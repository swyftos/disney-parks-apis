package ge;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class d0 {
    private static final he.c.a a = he.c.a.a("nm", "p", "s", "r", "hd");

    static de.l a(he.c cVar, ud.j jVar) throws IOException {
        String strB = null;
        ce.o<PointF, PointF> oVarB = null;
        ce.f fVarI = null;
        ce.b bVarE = null;
        boolean zQ = false;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                strB = cVar.B();
            } else if (iS == 1) {
                oVarB = a.b(cVar, jVar);
            } else if (iS == 2) {
                fVarI = d.i(cVar, jVar);
            } else if (iS == 3) {
                bVarE = d.e(cVar, jVar);
            } else if (iS != 4) {
                cVar.V();
            } else {
                zQ = cVar.q();
            }
        }
        return new de.l(strB, oVarB, fVarI, bVarE, zQ);
    }
}
