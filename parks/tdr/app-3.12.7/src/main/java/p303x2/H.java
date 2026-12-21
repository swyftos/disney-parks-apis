package p303x2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p173n2.d;
import p251t2.a;
import p251t2.b;
import p264u2.p;
import p314y0.e;
import p316y2.c;

/* JADX INFO: compiled from: ShapeStrokeParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f60329a = c.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f60330b = c.a.a("n", "v");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    static p a(c cVar, d dVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        float fI = 0.0f;
        boolean zH = false;
        p251t2.d dVar2 = null;
        String strS = null;
        b bVar = null;
        a aVarC = null;
        b bVarE = null;
        p.b bVar2 = null;
        p.c cVar2 = null;
        while (cVar.D()) {
            switch (cVar.X(f60329a)) {
                case 0:
                    strS = cVar.S();
                    break;
                case 1:
                    aVarC = C5681d.c(cVar, dVar);
                    break;
                case 2:
                    bVarE = C5681d.e(cVar, dVar);
                    break;
                case 3:
                    dVar2 = C5681d.h(cVar, dVar);
                    break;
                case 4:
                    bVar2 = p.b.values()[cVar.K() - 1];
                    break;
                case 5:
                    cVar2 = p.c.values()[cVar.K() - 1];
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    fI = (float) cVar.I();
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    zH = cVar.H();
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    cVar.c();
                    while (cVar.D()) {
                        cVar.h();
                        String strS2 = null;
                        b bVarE2 = null;
                        while (cVar.D()) {
                            int iX = cVar.X(f60330b);
                            if (iX == 0) {
                                strS2 = cVar.S();
                            } else if (iX != 1) {
                                cVar.b0();
                                cVar.c0();
                            } else {
                                bVarE2 = C5681d.e(cVar, dVar);
                            }
                        }
                        cVar.k();
                        strS2.getClass();
                        switch (strS2) {
                            case "d":
                            case "g":
                                dVar.u(true);
                                arrayList.add(bVarE2);
                                break;
                            case "o":
                                bVar = bVarE2;
                                break;
                        }
                    }
                    cVar.i();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    break;
                default:
                    cVar.c0();
                    break;
            }
        }
        if (dVar2 == null) {
            dVar2 = new p251t2.d(Collections.singletonList(new A2.a(100)));
        }
        return new p(strS, bVar, arrayList, aVarC, dVar2, bVarE, bVar2, cVar2, fI, zH);
    }
}
