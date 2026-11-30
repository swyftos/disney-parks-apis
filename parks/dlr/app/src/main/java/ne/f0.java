package ne;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class f0 {
    private static final oe.c.a a = oe.c.a.a("nm", "r", "hd");

    static ke.n a(oe.c cVar, be.j jVar) throws IOException {
        boolean zD = false;
        String strP = null;
        je.b bVarF = null;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                strP = cVar.P();
            } else if (iY == 1) {
                bVarF = d.f(cVar, jVar, true);
            } else if (iY != 2) {
                cVar.c0();
            } else {
                zD = cVar.D();
            }
        }
        if (zD) {
            return null;
        }
        return new ke.n(strP, bVarF);
    }
}
