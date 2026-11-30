package ne;

import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
class m0 {
    private static final oe.c.a a = oe.c.a.a("s", "e", "o", "nm", "m", "hd");

    static ke.t a(oe.c cVar, be.j jVar) throws IOException {
        String strU = null;
        ke.t.a aVarForId = null;
        je.b bVarF = null;
        je.b bVarF2 = null;
        je.b bVarF3 = null;
        boolean zH = false;
        while (cVar.F()) {
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                bVarF = d.f(cVar, jVar, false);
            } else if (iD0 == 1) {
                bVarF2 = d.f(cVar, jVar, false);
            } else if (iD0 == 2) {
                bVarF3 = d.f(cVar, jVar, false);
            } else if (iD0 == 3) {
                strU = cVar.U();
            } else if (iD0 == 4) {
                aVarForId = ke.t.a.forId(cVar.M());
            } else if (iD0 != 5) {
                cVar.j0();
            } else {
                zH = cVar.H();
            }
        }
        return new ke.t(strU, aVarForId, bVarF, bVarF2, bVarF3, zH);
    }
}
