package p303x2;

import java.io.IOException;
import p264u2.h;
import p316y2.c;

/* JADX INFO: compiled from: MergePathsParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f60368a = c.a.a("nm", "mm", "hd");

    static h a(c cVar) throws IOException {
        String strS = null;
        boolean zH = false;
        h.a aVarA = null;
        while (cVar.D()) {
            int iX = cVar.X(f60368a);
            if (iX == 0) {
                strS = cVar.S();
            } else if (iX == 1) {
                aVarA = h.a.a(cVar.K());
            } else if (iX != 2) {
                cVar.b0();
                cVar.c0();
            } else {
                zH = cVar.H();
            }
        }
        return new h(strS, aVarA, zH);
    }
}
