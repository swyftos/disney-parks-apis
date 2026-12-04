package p120y2;

import java.io.IOException;
import p106v2.h;
import p125z2.c;

/* JADX INFO: compiled from: MergePathsParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f21724a = c.a.a("nm", "mm", "hd");

    static h a(c cVar) throws IOException {
        String strR = null;
        boolean zG = false;
        h.a aVarA = null;
        while (cVar.E()) {
            int iZ = cVar.Z(f21724a);
            if (iZ == 0) {
                strR = cVar.R();
            } else if (iZ == 1) {
                aVarA = h.a.a(cVar.P());
            } else if (iZ != 2) {
                cVar.b0();
                cVar.j0();
            } else {
                zG = cVar.G();
            }
        }
        return new h(strR, aVarA, zG);
    }
}
