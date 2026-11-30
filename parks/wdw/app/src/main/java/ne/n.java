package ne;

import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
class n {
    private static final oe.c.a a = oe.c.a.a("fFamily", "fName", "fStyle", "ascent");

    static ie.c a(oe.c cVar) throws IOException {
        cVar.n();
        String strU = null;
        String strU2 = null;
        float fK = 0.0f;
        String strU3 = null;
        while (cVar.F()) {
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                strU = cVar.U();
            } else if (iD0 == 1) {
                strU3 = cVar.U();
            } else if (iD0 == 2) {
                strU2 = cVar.U();
            } else if (iD0 != 3) {
                cVar.i0();
                cVar.j0();
            } else {
                fK = (float) cVar.K();
            }
        }
        cVar.E();
        return new ie.c(strU, strU3, strU2, fK);
    }
}
