package p120y2;

import java.io.IOException;
import p072o2.d;
import p101u2.b;
import p101u2.l;
import p106v2.k;
import p125z2.c;

/* JADX INFO: compiled from: RepeaterParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f21678a = c.a.a("nm", "c", "o", "tr", "hd");

    static k a(c cVar, d dVar) throws IOException {
        String strR = null;
        b bVarF = null;
        b bVarF2 = null;
        l lVarG = null;
        boolean zG = false;
        while (cVar.E()) {
            int iZ = cVar.Z(f21678a);
            if (iZ == 0) {
                strR = cVar.R();
            } else if (iZ == 1) {
                bVarF = C1468d.f(cVar, dVar, false);
            } else if (iZ == 2) {
                bVarF2 = C1468d.f(cVar, dVar, false);
            } else if (iZ == 3) {
                lVarG = C1467c.g(cVar, dVar);
            } else if (iZ != 4) {
                cVar.j0();
            } else {
                zG = cVar.G();
            }
        }
        return new k(strR, bVarF, bVarF2, lVarG, zG);
    }
}
