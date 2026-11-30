package ge;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class a {
    private static final he.c.a a = he.c.a.a("k", "x", "y");

    public static ce.e a(he.c cVar, ud.j jVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (cVar.M() == he.c.b.BEGIN_ARRAY) {
            cVar.b();
            while (cVar.l()) {
                arrayList.add(z.a(cVar, jVar));
            }
            cVar.i();
            u.b(arrayList);
        } else {
            arrayList.add(new je.a(s.e(cVar, ie.l.e())));
        }
        return new ce.e(arrayList);
    }

    static ce.o<PointF, PointF> b(he.c cVar, ud.j jVar) throws IOException {
        cVar.f();
        ce.e eVarA = null;
        ce.b bVarE = null;
        boolean z = false;
        ce.b bVarE2 = null;
        while (cVar.M() != he.c.b.END_OBJECT) {
            int iS = cVar.S(a);
            if (iS == 0) {
                eVarA = a(cVar, jVar);
            } else if (iS != 1) {
                if (iS != 2) {
                    cVar.T();
                    cVar.V();
                } else if (cVar.M() == he.c.b.STRING) {
                    cVar.V();
                    z = true;
                } else {
                    bVarE = d.e(cVar, jVar);
                }
            } else if (cVar.M() == he.c.b.STRING) {
                cVar.V();
                z = true;
            } else {
                bVarE2 = d.e(cVar, jVar);
            }
        }
        cVar.k();
        if (z) {
            jVar.a("Lottie doesn't support expressions.");
        }
        return eVarA != null ? eVarA : new ce.i(bVarE2, bVarE);
    }
}
