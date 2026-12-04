package p120y2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p072o2.d;
import p101u2.a;
import p101u2.b;
import p106v2.p;
import p123z0.e;
import p125z2.c;

/* JADX INFO: compiled from: ShapeStrokeParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f21685a = c.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f21686b = c.a.a("n", "v");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    static p a(c cVar, d dVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        float fO = 0.0f;
        boolean zG = false;
        p101u2.d dVar2 = null;
        String strR = null;
        b bVar = null;
        a aVarC = null;
        b bVarE = null;
        p.b bVar2 = null;
        p.c cVar2 = null;
        while (cVar.E()) {
            switch (cVar.Z(f21685a)) {
                case 0:
                    strR = cVar.R();
                    break;
                case 1:
                    aVarC = C1468d.c(cVar, dVar);
                    break;
                case 2:
                    bVarE = C1468d.e(cVar, dVar);
                    break;
                case 3:
                    dVar2 = C1468d.h(cVar, dVar);
                    break;
                case 4:
                    bVar2 = p.b.values()[cVar.P() - 1];
                    break;
                case 5:
                    cVar2 = p.c.values()[cVar.P() - 1];
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    fO = (float) cVar.O();
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    zG = cVar.G();
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    cVar.c();
                    while (cVar.E()) {
                        cVar.h();
                        String strR2 = null;
                        b bVarE2 = null;
                        while (cVar.E()) {
                            int iZ = cVar.Z(f21686b);
                            if (iZ == 0) {
                                strR2 = cVar.R();
                            } else if (iZ != 1) {
                                cVar.b0();
                                cVar.j0();
                            } else {
                                bVarE2 = C1468d.e(cVar, dVar);
                            }
                        }
                        cVar.k();
                        strR2.getClass();
                        switch (strR2) {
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
                    cVar.j0();
                    break;
            }
        }
        if (dVar2 == null) {
            dVar2 = new p101u2.d(Collections.singletonList(new B2.a(100)));
        }
        return new p(strR, bVar, arrayList, aVarC, dVar2, bVarE, bVar2, cVar2, fO, zG);
    }
}
