package ge;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class m {
    private static final he.c.a a = he.c.a.a("ch", "size", "w", "style", "fFamily", "data");
    private static final he.c.a b = he.c.a.a("shapes");

    static be.d a(he.c cVar, ud.j jVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.f();
        double dS = 0.0d;
        String strB = null;
        String strB2 = null;
        char cCharAt = 0;
        double dS2 = 0.0d;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                cCharAt = cVar.B().charAt(0);
            } else if (iS == 1) {
                dS2 = cVar.s();
            } else if (iS == 2) {
                dS = cVar.s();
            } else if (iS == 3) {
                strB = cVar.B();
            } else if (iS == 4) {
                strB2 = cVar.B();
            } else if (iS != 5) {
                cVar.T();
                cVar.V();
            } else {
                cVar.f();
                while (cVar.l()) {
                    if (cVar.S(b) != 0) {
                        cVar.T();
                        cVar.V();
                    } else {
                        cVar.b();
                        while (cVar.l()) {
                            arrayList.add((de.q) h.a(cVar, jVar));
                        }
                        cVar.i();
                    }
                }
                cVar.k();
            }
        }
        cVar.k();
        return new be.d(arrayList, cCharAt, dS2, dS, strB, strB2);
    }
}
