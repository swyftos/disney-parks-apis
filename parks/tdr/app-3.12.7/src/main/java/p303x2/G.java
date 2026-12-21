package p303x2;

import java.io.IOException;
import p173n2.d;
import p251t2.h;
import p264u2.o;
import p316y2.c;

/* JADX INFO: compiled from: ShapePathParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c.a f60328a = c.a.a("nm", "ind", "ks", "hd");

    static o a(c cVar, d dVar) throws IOException {
        String strS = null;
        int iK = 0;
        boolean zH = false;
        h hVarK = null;
        while (cVar.D()) {
            int iX = cVar.X(f60328a);
            if (iX == 0) {
                strS = cVar.S();
            } else if (iX == 1) {
                iK = cVar.K();
            } else if (iX == 2) {
                hVarK = C5681d.k(cVar, dVar);
            } else if (iX != 3) {
                cVar.c0();
            } else {
                zH = cVar.H();
            }
        }
        return new o(strS, iK, hVarK, zH);
    }
}
