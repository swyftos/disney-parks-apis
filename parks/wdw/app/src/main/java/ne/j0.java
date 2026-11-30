package ne;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes24.dex */
class j0 {
    private static final oe.c.a a = oe.c.a.a("nm", "hd", "it");

    static ke.q a(oe.c cVar, be.j jVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strU = null;
        boolean zH = false;
        while (cVar.F()) {
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                strU = cVar.U();
            } else if (iD0 == 1) {
                zH = cVar.H();
            } else if (iD0 != 2) {
                cVar.j0();
            } else {
                cVar.b();
                while (cVar.F()) {
                    ke.c cVarA = h.a(cVar, jVar);
                    if (cVarA != null) {
                        arrayList.add(cVarA);
                    }
                }
                cVar.q();
            }
        }
        return new ke.q(strU, arrayList, zH);
    }
}
