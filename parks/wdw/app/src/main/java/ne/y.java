package ne;

import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
class y {
    private static final oe.c.a a = oe.c.a.a("nm", "mm", "hd");

    static ke.j a(oe.c cVar) throws IOException {
        String strU = null;
        boolean zH = false;
        ke.j.a aVarForId = null;
        while (cVar.F()) {
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                strU = cVar.U();
            } else if (iD0 == 1) {
                aVarForId = ke.j.a.forId(cVar.M());
            } else if (iD0 != 2) {
                cVar.i0();
                cVar.j0();
            } else {
                zH = cVar.H();
            }
        }
        return new ke.j(strU, aVarForId, zH);
    }
}
