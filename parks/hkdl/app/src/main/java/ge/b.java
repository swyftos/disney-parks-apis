package ge;

import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class b {
    private static final he.c.a a = he.c.a.a("s", "a");
    private static final he.c.a b = he.c.a.a("s", "e", "o", "r");
    private static final he.c.a c = he.c.a.a("fc", "sc", "sw", "t", "o");

    public static ce.k a(he.c cVar, ud.j jVar) throws IOException {
        cVar.f();
        ce.m mVarC = null;
        ce.l lVarB = null;
        while (cVar.l()) {
            int iS = cVar.S(a);
            if (iS == 0) {
                lVarB = b(cVar, jVar);
            } else if (iS != 1) {
                cVar.T();
                cVar.V();
            } else {
                mVarC = c(cVar, jVar);
            }
        }
        cVar.k();
        return new ce.k(mVarC, lVarB);
    }

    private static ce.l b(he.c cVar, ud.j jVar) throws IOException {
        cVar.f();
        ce.d dVar = null;
        ce.d dVarH = null;
        ce.d dVarH2 = null;
        de.u uVar = null;
        while (cVar.l()) {
            int iS = cVar.S(b);
            if (iS == 0) {
                dVar = d.h(cVar, jVar);
            } else if (iS == 1) {
                dVarH = d.h(cVar, jVar);
            } else if (iS == 2) {
                dVarH2 = d.h(cVar, jVar);
            } else if (iS != 3) {
                cVar.T();
                cVar.V();
            } else {
                int iY = cVar.y();
                if (iY == 1 || iY == 2) {
                    uVar = iY == 1 ? de.u.PERCENT : de.u.INDEX;
                } else {
                    jVar.a("Unsupported text range units: " + iY);
                    uVar = de.u.INDEX;
                }
            }
        }
        cVar.k();
        if (dVar == null && dVarH != null) {
            dVar = new ce.d(Collections.singletonList(new je.a(0)));
        }
        return new ce.l(dVar, dVarH, dVarH2, uVar);
    }

    private static ce.m c(he.c cVar, ud.j jVar) throws IOException {
        cVar.f();
        ce.a aVarC = null;
        ce.a aVarC2 = null;
        ce.b bVarE = null;
        ce.b bVarE2 = null;
        ce.d dVarH = null;
        while (cVar.l()) {
            int iS = cVar.S(c);
            if (iS == 0) {
                aVarC = d.c(cVar, jVar);
            } else if (iS == 1) {
                aVarC2 = d.c(cVar, jVar);
            } else if (iS == 2) {
                bVarE = d.e(cVar, jVar);
            } else if (iS == 3) {
                bVarE2 = d.e(cVar, jVar);
            } else if (iS != 4) {
                cVar.T();
                cVar.V();
            } else {
                dVarH = d.h(cVar, jVar);
            }
        }
        cVar.k();
        return new ce.m(aVarC, aVarC2, bVarE, bVarE2, dVarH);
    }
}
