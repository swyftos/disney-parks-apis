package ge;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class k0 {
    static he.c.a a = he.c.a.a("nm", "ind", "ks", "hd");

    static de.r a(he.c cVar, ud.j jVar) throws IOException {
        String strB = null;
        int iY = 0;
        boolean zQ = false;
        ce.h hVarK = null;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                strB = cVar.B();
            } else if (iS == 1) {
                iY = cVar.y();
            } else if (iS == 2) {
                hVarK = d.k(cVar, jVar);
            } else if (iS != 3) {
                cVar.V();
            } else {
                zQ = cVar.q();
            }
        }
        return new de.r(strB, iY, hVarK, zQ);
    }
}
