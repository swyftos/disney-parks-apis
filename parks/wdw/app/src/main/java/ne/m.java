package ne;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes24.dex */
class m {
    private static final oe.c.a a = oe.c.a.a("ch", "size", "w", "style", "fFamily", "data");
    private static final oe.c.a b = oe.c.a.a("shapes");

    static ie.d a(oe.c cVar, be.j jVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.n();
        double dK = 0.0d;
        String strU = null;
        String strU2 = null;
        char cCharAt = 0;
        double dK2 = 0.0d;
        while (cVar.F()) {
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                cCharAt = cVar.U().charAt(0);
            } else if (iD0 == 1) {
                dK2 = cVar.K();
            } else if (iD0 == 2) {
                dK = cVar.K();
            } else if (iD0 == 3) {
                strU = cVar.U();
            } else if (iD0 == 4) {
                strU2 = cVar.U();
            } else if (iD0 != 5) {
                cVar.i0();
                cVar.j0();
            } else {
                cVar.n();
                while (cVar.F()) {
                    if (cVar.d0(b) != 0) {
                        cVar.i0();
                        cVar.j0();
                    } else {
                        cVar.b();
                        while (cVar.F()) {
                            arrayList.add((ke.q) h.a(cVar, jVar));
                        }
                        cVar.q();
                    }
                }
                cVar.E();
            }
        }
        cVar.E();
        return new ie.d(arrayList, cCharAt, dK2, dK, strU, strU2);
    }
}
