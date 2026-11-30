package ge;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class m0 {
    private static final he.c.a a = he.c.a.a("s", "e", "o", "nm", "m", "hd");

    static de.t a(he.c cVar, ud.j jVar) throws IOException {
        String strB = null;
        de.t.a aVarForId = null;
        ce.b bVarF = null;
        ce.b bVarF2 = null;
        ce.b bVarF3 = null;
        boolean zQ = false;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                bVarF = d.f(cVar, jVar, false);
            } else if (iS == 1) {
                bVarF2 = d.f(cVar, jVar, false);
            } else if (iS == 2) {
                bVarF3 = d.f(cVar, jVar, false);
            } else if (iS == 3) {
                strB = cVar.B();
            } else if (iS == 4) {
                aVarForId = de.t.a.forId(cVar.y());
            } else if (iS != 5) {
                cVar.V();
            } else {
                zQ = cVar.q();
            }
        }
        return new de.t(strB, aVarForId, bVarF, bVarF2, bVarF3, zQ);
    }
}
