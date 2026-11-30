package ne;

import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
class k0 {
    static oe.c.a a = oe.c.a.a("nm", "ind", "ks", "hd");

    static ke.r a(oe.c cVar, be.j jVar) throws IOException {
        String strU = null;
        int iM = 0;
        boolean zH = false;
        je.h hVarK = null;
        while (cVar.F()) {
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                strU = cVar.U();
            } else if (iD0 == 1) {
                iM = cVar.M();
            } else if (iD0 == 2) {
                hVarK = d.k(cVar, jVar);
            } else if (iD0 != 3) {
                cVar.j0();
            } else {
                zH = cVar.H();
            }
        }
        return new ke.r(strU, iM, hVarK, zH);
    }
}
