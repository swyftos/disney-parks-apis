package ge;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class j0 {
    private static final he.c.a a = he.c.a.a("nm", "hd", "it");

    static de.q a(he.c cVar, ud.j jVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strB = null;
        boolean zQ = false;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                strB = cVar.B();
            } else if (iS == 1) {
                zQ = cVar.q();
            } else if (iS != 2) {
                cVar.V();
            } else {
                cVar.b();
                while (cVar.l()) {
                    de.c cVarA = h.a(cVar, jVar);
                    if (cVarA != null) {
                        arrayList.add(cVarA);
                    }
                }
                cVar.i();
            }
        }
        return new de.q(strB, arrayList, zQ);
    }
}
