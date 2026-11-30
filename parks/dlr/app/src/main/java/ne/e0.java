package ne;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class e0 {
    private static final oe.c.a a = oe.c.a.a("nm", "c", "o", "tr", "hd");

    static ke.m a(oe.c cVar, be.j jVar) throws IOException {
        String strP = null;
        je.b bVarF = null;
        je.b bVarF2 = null;
        je.n nVarG = null;
        boolean zD = false;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                strP = cVar.P();
            } else if (iY == 1) {
                bVarF = d.f(cVar, jVar, false);
            } else if (iY == 2) {
                bVarF2 = d.f(cVar, jVar, false);
            } else if (iY == 3) {
                nVarG = c.g(cVar, jVar);
            } else if (iY != 4) {
                cVar.c0();
            } else {
                zD = cVar.D();
            }
        }
        return new ke.m(strP, bVarF, bVarF2, nVarG, zD);
    }
}
