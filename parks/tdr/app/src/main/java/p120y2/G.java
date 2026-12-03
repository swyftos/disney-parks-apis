package p120y2;

import java.io.IOException;
import p072o2.d;
import p101u2.h;
import p106v2.o;
import p125z2.c;

/* JADX INFO: compiled from: ShapePathParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c.a f21684a = c.a.a("nm", "ind", "ks", "hd");

    static o a(c cVar, d dVar) throws IOException {
        String strR = null;
        int iP = 0;
        boolean zG = false;
        h hVarK = null;
        while (cVar.E()) {
            int iZ = cVar.Z(f21684a);
            if (iZ == 0) {
                strR = cVar.R();
            } else if (iZ == 1) {
                iP = cVar.P();
            } else if (iZ == 2) {
                hVarK = C1468d.k(cVar, dVar);
            } else if (iZ != 3) {
                cVar.j0();
            } else {
                zG = cVar.G();
            }
        }
        return new o(strR, iP, hVarK, zG);
    }
}
