package p303x2;

import java.io.IOException;
import java.util.ArrayList;
import p173n2.d;
import p264u2.b;
import p264u2.n;
import p316y2.c;

/* JADX INFO: compiled from: ShapeGroupParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f60327a = c.a.a("nm", "hd", "it");

    static n a(c cVar, d dVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strS = null;
        boolean zH = false;
        while (cVar.D()) {
            int iX = cVar.X(f60327a);
            if (iX == 0) {
                strS = cVar.S();
            } else if (iX == 1) {
                zH = cVar.H();
            } else if (iX != 2) {
                cVar.c0();
            } else {
                cVar.c();
                while (cVar.D()) {
                    b bVarA = C5684g.a(cVar, dVar);
                    if (bVarA != null) {
                        arrayList.add(bVarA);
                    }
                }
                cVar.i();
            }
        }
        return new n(strS, arrayList, zH);
    }
}
