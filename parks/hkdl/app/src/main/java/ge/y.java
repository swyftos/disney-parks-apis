package ge;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class y {
    private static final he.c.a a = he.c.a.a("nm", "mm", "hd");

    static de.j a(he.c cVar) throws IOException {
        String strB = null;
        boolean zQ = false;
        de.j.a aVarForId = null;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                strB = cVar.B();
            } else if (iS == 1) {
                aVarForId = de.j.a.forId(cVar.y());
            } else if (iS != 2) {
                cVar.T();
                cVar.V();
            } else {
                zQ = cVar.q();
            }
        }
        return new de.j(strB, aVarForId, zQ);
    }
}
