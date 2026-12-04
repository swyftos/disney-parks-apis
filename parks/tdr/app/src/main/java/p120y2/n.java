package p120y2;

import B2.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p072o2.d;
import p101u2.b;
import p106v2.e;
import p106v2.f;
import p106v2.p;
import p125z2.c;

/* JADX INFO: compiled from: GradientStrokeParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f21705a = c.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f21706b = c.a.a("p", "k");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f21707c = c.a.a("n", "v");

    static e a(c cVar, d dVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        f fVar = null;
        String strR = null;
        p101u2.c cVarG = null;
        p101u2.f fVarI = null;
        p101u2.f fVarI2 = null;
        b bVarE = null;
        p.b bVar = null;
        p.c cVar2 = null;
        b bVar2 = null;
        float fO = 0.0f;
        boolean zG = false;
        p101u2.d dVarH = null;
        while (cVar.E()) {
            switch (cVar.Z(f21705a)) {
                case 0:
                    strR = cVar.R();
                    break;
                case 1:
                    cVar.h();
                    int iP = -1;
                    while (cVar.E()) {
                        int iZ = cVar.Z(f21706b);
                        if (iZ == 0) {
                            iP = cVar.P();
                        } else if (iZ != 1) {
                            cVar.b0();
                            cVar.j0();
                        } else {
                            cVarG = C1468d.g(cVar, dVar, iP);
                        }
                    }
                    cVar.k();
                    dVarH = dVarH;
                    fVar = fVar;
                    break;
                case 2:
                    dVarH = C1468d.h(cVar, dVar);
                    break;
                case 3:
                    p101u2.d dVar2 = dVarH;
                    fVar = cVar.P() == 1 ? f.LINEAR : f.RADIAL;
                    dVarH = dVar2;
                    break;
                case 4:
                    fVarI = C1468d.i(cVar, dVar);
                    break;
                case 5:
                    fVarI2 = C1468d.i(cVar, dVar);
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    bVarE = C1468d.e(cVar, dVar);
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    bVar = p.b.values()[cVar.P() - 1];
                    dVarH = dVarH;
                    fVar = fVar;
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    cVar2 = p.c.values()[cVar.P() - 1];
                    dVarH = dVarH;
                    fVar = fVar;
                    break;
                case 9:
                    fO = (float) cVar.O();
                    dVarH = dVarH;
                    fVar = fVar;
                    break;
                case 10:
                    fVar = fVar;
                    zG = cVar.G();
                    fVar = fVar;
                    break;
                case 11:
                    cVar.c();
                    while (cVar.E()) {
                        cVar.h();
                        String strR2 = null;
                        b bVarE2 = null;
                        while (cVar.E()) {
                            int iZ2 = cVar.Z(f21707c);
                            if (iZ2 != 0) {
                                f fVar2 = fVar;
                                if (iZ2 != 1) {
                                    cVar.b0();
                                    cVar.j0();
                                } else {
                                    bVarE2 = C1468d.e(cVar, dVar);
                                }
                                fVar = fVar2;
                            } else {
                                strR2 = cVar.R();
                            }
                        }
                        f fVar3 = fVar;
                        cVar.k();
                        if (strR2.equals("o")) {
                            bVar2 = bVarE2;
                        } else {
                            if (strR2.equals("d") || strR2.equals("g")) {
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
                    cVar.j0();
                    break;
            }
        }
        f fVar4 = fVar;
        p101u2.d dVar3 = dVarH;
        if (dVar3 == null) {
            dVar3 = new p101u2.d(Collections.singletonList(new a(100)));
        }
        return new e(strR, fVar4, cVarG, dVar3, fVarI, fVarI2, bVarE, bVar, cVar2, fO, arrayList, bVar2, zG);
    }
}
