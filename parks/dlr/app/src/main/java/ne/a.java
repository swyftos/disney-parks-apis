package ne;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class a {
    private static final oe.c.a a = oe.c.a.a("k", "x", "y");

    public static je.e a(oe.c cVar, be.j jVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (cVar.V() == oe.c.b.BEGIN_ARRAY) {
            cVar.b();
            while (cVar.w()) {
                arrayList.add(z.a(cVar, jVar));
            }
            cVar.q();
            u.b(arrayList);
        } else {
            arrayList.add(new qe.a(s.e(cVar, pe.l.e())));
        }
        return new je.e(arrayList);
    }

    static je.o<PointF, PointF> b(oe.c cVar, be.j jVar) throws IOException {
        cVar.n();
        je.e eVarA = null;
        je.b bVarE = null;
        boolean z = false;
        je.b bVarE2 = null;
        while (cVar.V() != oe.c.b.END_OBJECT) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                eVarA = a(cVar, jVar);
            } else if (iY != 1) {
                if (iY != 2) {
                    cVar.b0();
                    cVar.c0();
                } else if (cVar.V() == oe.c.b.STRING) {
                    cVar.c0();
                    z = true;
                } else {
                    bVarE = d.e(cVar, jVar);
                }
            } else if (cVar.V() == oe.c.b.STRING) {
                cVar.c0();
                z = true;
            } else {
                bVarE2 = d.e(cVar, jVar);
            }
        }
        cVar.u();
        if (z) {
            jVar.a("Lottie doesn't support expressions.");
        }
        return eVarA != null ? eVarA : new je.i(bVarE2, bVarE);
    }
}
