package p120y2;

import java.io.IOException;
import p125z2.c;

/* JADX INFO: compiled from: FontParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f21701a = c.a.a("fFamily", "fName", "fStyle", "ascent");

    static p097t2.c a(c cVar) throws IOException {
        cVar.h();
        String strR = null;
        String strR2 = null;
        float fO = 0.0f;
        String strR3 = null;
        while (cVar.E()) {
            int iZ = cVar.Z(f21701a);
            if (iZ == 0) {
                strR = cVar.R();
            } else if (iZ == 1) {
                strR3 = cVar.R();
            } else if (iZ == 2) {
                strR2 = cVar.R();
            } else if (iZ != 3) {
                cVar.b0();
                cVar.j0();
            } else {
                fO = (float) cVar.O();
            }
        }
        cVar.k();
        return new p097t2.c(strR, strR3, strR2, fO);
    }
}
