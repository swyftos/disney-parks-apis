package ne;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class m {
    private static final oe.c.a a = oe.c.a.a("ch", "size", "w", "style", "fFamily", "data");
    private static final oe.c.a b = oe.c.a.a("shapes");

    static ie.d a(oe.c cVar, be.j jVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.n();
        double dH = 0.0d;
        String strP = null;
        String strP2 = null;
        char cCharAt = 0;
        double dH2 = 0.0d;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                cCharAt = cVar.P().charAt(0);
            } else if (iY == 1) {
                dH2 = cVar.H();
            } else if (iY == 2) {
                dH = cVar.H();
            } else if (iY == 3) {
                strP = cVar.P();
            } else if (iY == 4) {
                strP2 = cVar.P();
            } else if (iY != 5) {
                cVar.b0();
                cVar.c0();
            } else {
                cVar.n();
                while (cVar.w()) {
                    if (cVar.Y(b) != 0) {
                        cVar.b0();
                        cVar.c0();
                    } else {
                        cVar.b();
                        while (cVar.w()) {
                            arrayList.add((ke.q) h.a(cVar, jVar));
                        }
                        cVar.q();
                    }
                }
                cVar.u();
            }
        }
        cVar.u();
        return new ie.d(arrayList, cCharAt, dH2, dH, strP, strP2);
    }
}
