package ge;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class n {
    private static final he.c.a a = he.c.a.a("fFamily", "fName", "fStyle", "ascent");

    static be.c a(he.c cVar) throws IOException {
        cVar.f();
        String strB = null;
        String strB2 = null;
        float fS = 0.0f;
        String strB3 = null;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                strB = cVar.B();
            } else if (iS == 1) {
                strB3 = cVar.B();
            } else if (iS == 2) {
                strB2 = cVar.B();
            } else if (iS != 3) {
                cVar.T();
                cVar.V();
            } else {
                fS = (float) cVar.s();
            }
        }
        cVar.k();
        return new be.c(strB, strB3, strB2, fS);
    }
}
