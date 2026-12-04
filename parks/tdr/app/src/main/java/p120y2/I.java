package p120y2;

import java.io.IOException;
import p072o2.d;
import p101u2.b;
import p106v2.q;
import p125z2.c;

/* JADX INFO: compiled from: ShapeTrimPathParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f21687a = c.a.a("s", "e", "o", "nm", "m", "hd");

    static q a(c cVar, d dVar) throws IOException {
        String strR = null;
        q.a aVarA = null;
        b bVarF = null;
        b bVarF2 = null;
        b bVarF3 = null;
        boolean zG = false;
        while (cVar.E()) {
            int iZ = cVar.Z(f21687a);
            if (iZ == 0) {
                bVarF = C1468d.f(cVar, dVar, false);
            } else if (iZ == 1) {
                bVarF2 = C1468d.f(cVar, dVar, false);
            } else if (iZ == 2) {
                bVarF3 = C1468d.f(cVar, dVar, false);
            } else if (iZ == 3) {
                strR = cVar.R();
            } else if (iZ == 4) {
                aVarA = q.a.a(cVar.P());
            } else if (iZ != 5) {
                cVar.j0();
            } else {
                zG = cVar.G();
            }
        }
        return new q(strR, aVarA, bVarF, bVarF2, bVarF3, zG);
    }
}
