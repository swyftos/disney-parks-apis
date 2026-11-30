package ge;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class f0 {
    private static final he.c.a a = he.c.a.a("nm", "r", "hd");

    static de.n a(he.c cVar, ud.j jVar) throws IOException {
        boolean zQ = false;
        String strB = null;
        ce.b bVarF = null;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                strB = cVar.B();
            } else if (iS == 1) {
                bVarF = d.f(cVar, jVar, true);
            } else if (iS != 2) {
                cVar.V();
            } else {
                zQ = cVar.q();
            }
        }
        if (zQ) {
            return null;
        }
        return new de.n(strB, bVarF);
    }
}
