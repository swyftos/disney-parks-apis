package ge;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class e0 {
    private static final he.c.a a = he.c.a.a("nm", "c", "o", "tr", "hd");

    static de.m a(he.c cVar, ud.j jVar) throws IOException {
        String strB = null;
        ce.b bVarF = null;
        ce.b bVarF2 = null;
        ce.n nVarG = null;
        boolean zQ = false;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                strB = cVar.B();
            } else if (iS == 1) {
                bVarF = d.f(cVar, jVar, false);
            } else if (iS == 2) {
                bVarF2 = d.f(cVar, jVar, false);
            } else if (iS == 3) {
                nVarG = c.g(cVar, jVar);
            } else if (iS != 4) {
                cVar.V();
            } else {
                zQ = cVar.q();
            }
        }
        return new de.m(strB, bVarF, bVarF2, nVarG, zQ);
    }
}
