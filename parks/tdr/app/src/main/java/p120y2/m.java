package p120y2;

import B2.a;
import android.graphics.Path;
import java.io.IOException;
import java.util.Collections;
import p106v2.d;
import p106v2.f;
import p123z0.e;
import p125z2.c;

/* JADX INFO: compiled from: GradientFillParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f21703a = c.a.a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f21704b = c.a.a("p", "k");

    static d a(c cVar, p072o2.d dVar) throws IOException {
        p101u2.d dVar2 = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strR = null;
        f fVar = null;
        p101u2.c cVarG = null;
        p101u2.f fVarI = null;
        p101u2.f fVarI2 = null;
        boolean zG = false;
        while (cVar.E()) {
            switch (cVar.Z(f21703a)) {
                case 0:
                    strR = cVar.R();
                    break;
                case 1:
                    cVar.h();
                    int iP = -1;
                    while (cVar.E()) {
                        int iZ = cVar.Z(f21704b);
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
                    break;
                case 2:
                    dVar2 = C1468d.h(cVar, dVar);
                    break;
                case 3:
                    fVar = cVar.P() == 1 ? f.LINEAR : f.RADIAL;
                    break;
                case 4:
                    fVarI = C1468d.i(cVar, dVar);
                    break;
                case 5:
                    fVarI2 = C1468d.i(cVar, dVar);
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    fillType = cVar.P() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    zG = cVar.G();
                    break;
                default:
                    cVar.b0();
                    cVar.j0();
                    break;
            }
        }
        if (dVar2 == null) {
            dVar2 = new p101u2.d(Collections.singletonList(new a(100)));
        }
        return new d(strR, fVar, fillType, cVarG, dVar2, fVarI, fVarI2, null, null, zG);
    }
}
