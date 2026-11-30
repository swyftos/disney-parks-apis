package ne;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class k0 {
    static oe.c.a a = oe.c.a.a("nm", "ind", "ks", "hd");

    static ke.r a(oe.c cVar, be.j jVar) throws IOException {
        String strP = null;
        int iK = 0;
        boolean zD = false;
        je.h hVarK = null;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                strP = cVar.P();
            } else if (iY == 1) {
                iK = cVar.K();
            } else if (iY == 2) {
                hVarK = d.k(cVar, jVar);
            } else if (iY != 3) {
                cVar.c0();
            } else {
                zD = cVar.D();
            }
        }
        return new ke.r(strP, iK, hVarK, zD);
    }
}
