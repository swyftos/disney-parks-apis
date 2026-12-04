package p120y2;

import java.io.IOException;
import java.util.ArrayList;
import p072o2.d;
import p106v2.b;
import p106v2.n;
import p125z2.c;

/* JADX INFO: compiled from: ShapeGroupParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f21683a = c.a.a("nm", "hd", "it");

    static n a(c cVar, d dVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strR = null;
        boolean zG = false;
        while (cVar.E()) {
            int iZ = cVar.Z(f21683a);
            if (iZ == 0) {
                strR = cVar.R();
            } else if (iZ == 1) {
                zG = cVar.G();
            } else if (iZ != 2) {
                cVar.j0();
            } else {
                cVar.c();
                while (cVar.E()) {
                    b bVarA = C1471g.a(cVar, dVar);
                    if (bVarA != null) {
                        arrayList.add(bVarA);
                    }
                }
                cVar.i();
            }
        }
        return new n(strR, arrayList, zG);
    }
}
