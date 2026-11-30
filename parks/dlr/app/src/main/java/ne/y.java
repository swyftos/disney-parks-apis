package ne;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class y {
    private static final oe.c.a a = oe.c.a.a("nm", "mm", "hd");

    static ke.j a(oe.c cVar) throws IOException {
        String strP = null;
        boolean zD = false;
        ke.j.a aVarForId = null;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                strP = cVar.P();
            } else if (iY == 1) {
                aVarForId = ke.j.a.forId(cVar.K());
            } else if (iY != 2) {
                cVar.b0();
                cVar.c0();
            } else {
                zD = cVar.D();
            }
        }
        return new ke.j(strP, aVarForId, zD);
    }
}
