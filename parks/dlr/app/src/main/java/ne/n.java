package ne;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class n {
    private static final oe.c.a a = oe.c.a.a("fFamily", "fName", "fStyle", "ascent");

    static ie.c a(oe.c cVar) throws IOException {
        cVar.n();
        String strP = null;
        String strP2 = null;
        float fH = 0.0f;
        String strP3 = null;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                strP = cVar.P();
            } else if (iY == 1) {
                strP3 = cVar.P();
            } else if (iY == 2) {
                strP2 = cVar.P();
            } else if (iY != 3) {
                cVar.b0();
                cVar.c0();
            } else {
                fH = (float) cVar.H();
            }
        }
        cVar.u();
        return new ie.c(strP, strP3, strP2, fH);
    }
}
