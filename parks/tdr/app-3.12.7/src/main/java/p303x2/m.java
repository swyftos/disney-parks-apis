package p303x2;

import A2.a;
import android.graphics.Path;
import java.io.IOException;
import java.util.Collections;
import p264u2.d;
import p264u2.f;
import p314y0.e;
import p316y2.c;

/* JADX INFO: compiled from: GradientFillParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f60347a = c.a.a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f60348b = c.a.a("p", "k");

    static d a(c cVar, p173n2.d dVar) throws IOException {
        p251t2.d dVar2 = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strS = null;
        f fVar = null;
        p251t2.c cVarG = null;
        p251t2.f fVarI = null;
        p251t2.f fVarI2 = null;
        boolean zH = false;
        while (cVar.D()) {
            switch (cVar.X(f60347a)) {
                case 0:
                    strS = cVar.S();
                    break;
                case 1:
                    cVar.h();
                    int iK = -1;
                    while (cVar.D()) {
                        int iX = cVar.X(f60348b);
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
                    break;
                case 2:
                    dVar2 = C5681d.h(cVar, dVar);
                    break;
                case 3:
                    fVar = cVar.K() == 1 ? f.LINEAR : f.RADIAL;
                    break;
                case 4:
                    fVarI = C5681d.i(cVar, dVar);
                    break;
                case 5:
                    fVarI2 = C5681d.i(cVar, dVar);
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    fillType = cVar.K() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    zH = cVar.H();
                    break;
                default:
                    cVar.b0();
                    cVar.c0();
                    break;
            }
        }
        if (dVar2 == null) {
            dVar2 = new p251t2.d(Collections.singletonList(new a(100)));
        }
        return new d(strS, fVar, fillType, cVarG, dVar2, fVarI, fVarI2, null, null, zH);
    }
}
