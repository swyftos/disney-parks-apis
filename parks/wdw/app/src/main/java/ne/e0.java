package ne;

import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
class e0 {
    private static final oe.c.a a = oe.c.a.a("nm", "c", "o", "tr", "hd");

    static ke.m a(oe.c cVar, be.j jVar) throws IOException {
        String strU = null;
        je.b bVarF = null;
        je.b bVarF2 = null;
        je.n nVarG = null;
        boolean zH = false;
        while (cVar.F()) {
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                strU = cVar.U();
            } else if (iD0 == 1) {
                bVarF = d.f(cVar, jVar, false);
            } else if (iD0 == 2) {
                bVarF2 = d.f(cVar, jVar, false);
            } else if (iD0 == 3) {
                nVarG = c.g(cVar, jVar);
            } else if (iD0 != 4) {
                cVar.j0();
            } else {
                zH = cVar.H();
            }
        }
        return new ke.m(strU, bVarF, bVarF2, nVarG, zH);
    }
}
