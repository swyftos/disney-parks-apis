package ne;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class m0 {
    private static final oe.c.a a = oe.c.a.a("s", "e", "o", "nm", "m", "hd");

    static ke.t a(oe.c cVar, be.j jVar) throws IOException {
        String strP = null;
        ke.t.a aVarForId = null;
        je.b bVarF = null;
        je.b bVarF2 = null;
        je.b bVarF3 = null;
        boolean zD = false;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                bVarF = d.f(cVar, jVar, false);
            } else if (iY == 1) {
                bVarF2 = d.f(cVar, jVar, false);
            } else if (iY == 2) {
                bVarF3 = d.f(cVar, jVar, false);
            } else if (iY == 3) {
                strP = cVar.P();
            } else if (iY == 4) {
                aVarForId = ke.t.a.forId(cVar.K());
            } else if (iY != 5) {
                cVar.c0();
            } else {
                zD = cVar.D();
            }
        }
        return new ke.t(strP, aVarForId, bVarF, bVarF2, bVarF3, zD);
    }
}
