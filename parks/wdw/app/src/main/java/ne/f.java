package ne;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
class f {
    private static final oe.c.a a = oe.c.a.a("nm", "p", "s", "hd", "d");

    static ke.b a(oe.c cVar, be.j jVar, int i) throws IOException {
        boolean z = i == 3;
        boolean zH = false;
        String strU = null;
        je.o<PointF, PointF> oVarB = null;
        je.f fVarI = null;
        while (cVar.F()) {
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                strU = cVar.U();
            } else if (iD0 == 1) {
                oVarB = a.b(cVar, jVar);
            } else if (iD0 == 2) {
                fVarI = d.i(cVar, jVar);
            } else if (iD0 == 3) {
                zH = cVar.H();
            } else if (iD0 != 4) {
                cVar.i0();
                cVar.j0();
            } else {
                z = cVar.M() == 3;
            }
        }
        return new ke.b(strU, oVarB, fVarI, z, zH);
    }
}
