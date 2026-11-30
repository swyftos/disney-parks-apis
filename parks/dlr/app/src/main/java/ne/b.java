package ne;

import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class b {
    private static final oe.c.a a = oe.c.a.a("s", "a");
    private static final oe.c.a b = oe.c.a.a("s", "e", "o", "r");
    private static final oe.c.a c = oe.c.a.a("fc", "sc", "sw", "t", "o");

    public static je.k a(oe.c cVar, be.j jVar) throws IOException {
        cVar.n();
        je.m mVarC = null;
        je.l lVarB = null;
        while (cVar.w()) {
            int iY = cVar.Y(a);
            if (iY == 0) {
                lVarB = b(cVar, jVar);
            } else if (iY != 1) {
                cVar.b0();
                cVar.c0();
            } else {
                mVarC = c(cVar, jVar);
            }
        }
        cVar.u();
        return new je.k(mVarC, lVarB);
    }

    private static je.l b(oe.c cVar, be.j jVar) throws IOException {
        cVar.n();
        je.d dVar = null;
        je.d dVarH = null;
        je.d dVarH2 = null;
        ke.u uVar = null;
        while (cVar.w()) {
            int iY = cVar.Y(b);
            if (iY == 0) {
                dVar = d.h(cVar, jVar);
            } else if (iY == 1) {
                dVarH = d.h(cVar, jVar);
            } else if (iY == 2) {
                dVarH2 = d.h(cVar, jVar);
            } else if (iY != 3) {
                cVar.b0();
                cVar.c0();
            } else {
                int iK = cVar.K();
                if (iK == 1 || iK == 2) {
                    uVar = iK == 1 ? ke.u.PERCENT : ke.u.INDEX;
                } else {
                    jVar.a("Unsupported text range units: " + iK);
                    uVar = ke.u.INDEX;
                }
            }
        }
        cVar.u();
        if (dVar == null && dVarH != null) {
            dVar = new je.d(Collections.singletonList(new qe.a(0)));
        }
        return new je.l(dVar, dVarH, dVarH2, uVar);
    }

    private static je.m c(oe.c cVar, be.j jVar) throws IOException {
        cVar.n();
        je.a aVarC = null;
        je.a aVarC2 = null;
        je.b bVarE = null;
        je.b bVarE2 = null;
        je.d dVarH = null;
        while (cVar.w()) {
            int iY = cVar.Y(c);
            if (iY == 0) {
                aVarC = d.c(cVar, jVar);
            } else if (iY == 1) {
                aVarC2 = d.c(cVar, jVar);
            } else if (iY == 2) {
                bVarE = d.e(cVar, jVar);
            } else if (iY == 3) {
                bVarE2 = d.e(cVar, jVar);
            } else if (iY != 4) {
                cVar.b0();
                cVar.c0();
            } else {
                dVarH = d.h(cVar, jVar);
            }
        }
        cVar.u();
        return new je.m(aVarC, aVarC2, bVarE, bVarE2, dVarH);
    }
}
