package p303x2;

import java.io.IOException;
import p173n2.d;
import p251t2.b;
import p251t2.l;
import p264u2.k;
import p316y2.c;

/* JADX INFO: compiled from: RepeaterParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f60322a = c.a.a("nm", "c", "o", "tr", "hd");

    static k a(c cVar, d dVar) throws IOException {
        String strS = null;
        b bVarF = null;
        b bVarF2 = null;
        l lVarG = null;
        boolean zH = false;
        while (cVar.D()) {
            int iX = cVar.X(f60322a);
            if (iX == 0) {
                strS = cVar.S();
            } else if (iX == 1) {
                bVarF = C5681d.f(cVar, dVar, false);
            } else if (iX == 2) {
                bVarF2 = C5681d.f(cVar, dVar, false);
            } else if (iX == 3) {
                lVarG = C5680c.g(cVar, dVar);
            } else if (iX != 4) {
                cVar.c0();
            } else {
                zH = cVar.H();
            }
        }
        return new k(strS, bVarF, bVarF2, lVarG, zH);
    }
}
