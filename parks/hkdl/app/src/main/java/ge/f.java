package ge;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class f {
    private static final he.c.a a = he.c.a.a("nm", "p", "s", "hd", "d");

    static de.b a(he.c cVar, ud.j jVar, int i) throws IOException {
        boolean z = i == 3;
        boolean zQ = false;
        String strB = null;
        ce.o<PointF, PointF> oVarB = null;
        ce.f fVarI = null;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                strB = cVar.B();
            } else if (iS == 1) {
                oVarB = a.b(cVar, jVar);
            } else if (iS == 2) {
                fVarI = d.i(cVar, jVar);
            } else if (iS == 3) {
                zQ = cVar.q();
            } else if (iS != 4) {
                cVar.T();
                cVar.V();
            } else {
                z = cVar.y() == 3;
            }
        }
        return new de.b(strB, oVarB, fVarI, z, zQ);
    }
}
