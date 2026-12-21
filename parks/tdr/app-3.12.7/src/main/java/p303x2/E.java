package p303x2;

import android.graphics.Path;
import java.io.IOException;
import java.util.Collections;
import p173n2.d;
import p251t2.a;
import p264u2.m;
import p316y2.c;

/* JADX INFO: compiled from: ShapeFillParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f60326a = c.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    static m a(c cVar, d dVar) throws IOException {
        p251t2.d dVar2 = null;
        String strS = null;
        a aVarC = null;
        boolean zH = false;
        boolean zH2 = false;
        int iK = 1;
        while (cVar.D()) {
            int iX = cVar.X(f60326a);
            if (iX == 0) {
                strS = cVar.S();
            } else if (iX == 1) {
                aVarC = C5681d.c(cVar, dVar);
            } else if (iX == 2) {
                dVar2 = C5681d.h(cVar, dVar);
            } else if (iX == 3) {
                zH = cVar.H();
            } else if (iX == 4) {
                iK = cVar.K();
            } else if (iX != 5) {
                cVar.b0();
                cVar.c0();
            } else {
                zH2 = cVar.H();
            }
        }
        if (dVar2 == null) {
            dVar2 = new p251t2.d(Collections.singletonList(new A2.a(100)));
        }
        return new m(strS, zH, iK == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarC, dVar2, zH2);
    }
}
