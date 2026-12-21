package p303x2;

import java.io.IOException;
import p316y2.c;

/* JADX INFO: compiled from: FontParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f60345a = c.a.a("fFamily", "fName", "fStyle", "ascent");

    static p238s2.c a(c cVar) throws IOException {
        cVar.h();
        String strS = null;
        String strS2 = null;
        float fI = 0.0f;
        String strS3 = null;
        while (cVar.D()) {
            int iX = cVar.X(f60345a);
            if (iX == 0) {
                strS = cVar.S();
            } else if (iX == 1) {
                strS3 = cVar.S();
            } else if (iX == 2) {
                strS2 = cVar.S();
            } else if (iX != 3) {
                cVar.b0();
                cVar.c0();
            } else {
                fI = (float) cVar.I();
            }
        }
        cVar.k();
        return new p238s2.c(strS, strS3, strS2, fI);
    }
}
