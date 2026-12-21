package p303x2;

import java.io.IOException;
import p173n2.d;
import p251t2.b;
import p264u2.q;
import p316y2.c;

/* JADX INFO: compiled from: ShapeTrimPathParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f60331a = c.a.a("s", "e", "o", "nm", "m", "hd");

    static q a(c cVar, d dVar) throws IOException {
        String strS = null;
        q.a aVarA = null;
        b bVarF = null;
        b bVarF2 = null;
        b bVarF3 = null;
        boolean zH = false;
        while (cVar.D()) {
            int iX = cVar.X(f60331a);
            if (iX == 0) {
                bVarF = C5681d.f(cVar, dVar, false);
            } else if (iX == 1) {
                bVarF2 = C5681d.f(cVar, dVar, false);
            } else if (iX == 2) {
                bVarF3 = C5681d.f(cVar, dVar, false);
            } else if (iX == 3) {
                strS = cVar.S();
            } else if (iX == 4) {
                aVarA = q.a.a(cVar.K());
            } else if (iX != 5) {
                cVar.c0();
            } else {
                zH = cVar.H();
            }
        }
        return new q(strS, aVarA, bVarF, bVarF2, bVarF3, zH);
    }
}
