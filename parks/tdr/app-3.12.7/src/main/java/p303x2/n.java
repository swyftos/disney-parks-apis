package p303x2;

import A2.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p173n2.d;
import p251t2.b;
import p264u2.e;
import p264u2.f;
import p264u2.p;
import p316y2.c;

/* JADX INFO: compiled from: GradientStrokeParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f60349a = c.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f60350b = c.a.a("p", "k");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f60351c = c.a.a("n", "v");

    static e a(c cVar, d dVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        f fVar = null;
        String strS = null;
        p251t2.c cVarG = null;
        p251t2.f fVarI = null;
        p251t2.f fVarI2 = null;
        b bVarE = null;
        p.b bVar = null;
        p.c cVar2 = null;
        b bVar2 = null;
        float fI = 0.0f;
        boolean zH = false;
        p251t2.d dVarH = null;
        while (cVar.D()) {
            switch (cVar.X(f60349a)) {
                case 0:
                    strS = cVar.S();
                    break;
                case 1:
                    cVar.h();
                    int iK = -1;
                    while (cVar.D()) {
                        int iX = cVar.X(f60350b);
                        if (iX == 0) {
                            iK = cVar.K();
                        } else if (iX != 1) {
                            cVar.b0();
                            cVar.c0();
                        } else {
                            cVarG = C5681d.g(cVar, dVar, iK);
                        }
                    }
                    cVar.k();
                    dVarH = dVarH;
                    fVar = fVar;
                    break;
                case 2:
                    dVarH = C5681d.h(cVar, dVar);
                    break;
                case 3:
                    p251t2.d dVar2 = dVarH;
                    fVar = cVar.K() == 1 ? f.LINEAR : f.RADIAL;
                    dVarH = dVar2;
                    break;
                case 4:
                    fVarI = C5681d.i(cVar, dVar);
                    break;
                case 5:
                    fVarI2 = C5681d.i(cVar, dVar);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    bVarE = C5681d.e(cVar, dVar);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    bVar = p.b.values()[cVar.K() - 1];
                    dVarH = dVarH;
                    fVar = fVar;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    cVar2 = p.c.values()[cVar.K() - 1];
                    dVarH = dVarH;
                    fVar = fVar;
                    break;
                case 9:
                    fI = (float) cVar.I();
                    dVarH = dVarH;
                    fVar = fVar;
                    break;
                case 10:
                    fVar = fVar;
                    zH = cVar.H();
                    fVar = fVar;
                    break;
                case 11:
                    cVar.c();
                    while (cVar.D()) {
                        cVar.h();
                        String strS2 = null;
                        b bVarE2 = null;
                        while (cVar.D()) {
                            int iX2 = cVar.X(f60351c);
                            if (iX2 != 0) {
                                f fVar2 = fVar;
                                if (iX2 != 1) {
                                    cVar.b0();
                                    cVar.c0();
                                } else {
                                    bVarE2 = C5681d.e(cVar, dVar);
                                }
                                fVar = fVar2;
                            } else {
                                strS2 = cVar.S();
                            }
                        }
                        f fVar3 = fVar;
                        cVar.k();
                        if (strS2.equals("o")) {
                            bVar2 = bVarE2;
                        } else {
                            if (strS2.equals("d") || strS2.equals("g")) {
                                dVar.u(true);
                                arrayList.add(bVarE2);
                            }
                            fVar = fVar3;
                        }
                        fVar = fVar3;
                    }
                    fVar = fVar;
                    cVar.i();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    fVar = fVar;
                    break;
                default:
                    cVar.b0();
                    cVar.c0();
                    break;
            }
        }
        f fVar4 = fVar;
        p251t2.d dVar3 = dVarH;
        if (dVar3 == null) {
            dVar3 = new p251t2.d(Collections.singletonList(new a(100)));
        }
        return new e(strS, fVar4, cVarG, dVar3, fVarI, fVarI2, bVarE, bVar, cVar2, fI, arrayList, bVar2, zH);
    }
}
