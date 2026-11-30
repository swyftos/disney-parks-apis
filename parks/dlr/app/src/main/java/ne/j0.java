package ne;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class j0 {
    private static final oe.c.a a = oe.c.a.a("nm", "hd", "it");

    static ke.q a(oe.c cVar, be.j jVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strP = null;
        boolean zD = false;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                strP = cVar.P();
            } else if (iY == 1) {
                zD = cVar.D();
            } else if (iY != 2) {
                cVar.c0();
            } else {
                cVar.b();
                while (cVar.w()) {
                    ke.c cVarA = h.a(cVar, jVar);
                    if (cVarA != null) {
                        arrayList.add(cVarA);
                    }
                }
                cVar.q();
            }
        }
        return new ke.q(strP, arrayList, zD);
    }
}
