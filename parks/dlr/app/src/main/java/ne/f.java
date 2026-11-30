package ne;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class f {
    private static final oe.c.a a = oe.c.a.a("nm", "p", "s", "hd", "d");

    static ke.b a(oe.c cVar, be.j jVar, int i) throws IOException {
        boolean z = i == 3;
        boolean zD = false;
        String strP = null;
        je.o<PointF, PointF> oVarB = null;
        je.f fVarI = null;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                strP = cVar.P();
            } else if (iY == 1) {
                oVarB = a.b(cVar, jVar);
            } else if (iY == 2) {
                fVarI = d.i(cVar, jVar);
            } else if (iY == 3) {
                zD = cVar.D();
            } else if (iY != 4) {
                cVar.b0();
                cVar.c0();
            } else {
                z = cVar.K() == 3;
            }
        }
        return new ke.b(strP, oVarB, fVarI, z, zD);
    }
}
