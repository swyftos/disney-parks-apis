package ne;

import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
public class f0 {
    private static final oe.c.a a = oe.c.a.a("nm", "r", "hd");

    static ke.n a(oe.c cVar, be.j jVar) throws IOException {
        boolean zH = false;
        String strU = null;
        je.b bVarF = null;
        while (cVar.F()) {
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                strU = cVar.U();
            } else if (iD0 == 1) {
                bVarF = d.f(cVar, jVar, true);
            } else if (iD0 != 2) {
                cVar.j0();
            } else {
                zH = cVar.H();
            }
        }
        if (zH) {
            return null;
        }
        return new ke.n(strU, bVarF);
    }
}
