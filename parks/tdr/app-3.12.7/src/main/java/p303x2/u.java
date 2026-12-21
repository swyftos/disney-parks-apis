package p303x2;

import java.io.IOException;
import p173n2.d;
import p251t2.h;
import p264u2.g;
import p316y2.c;

/* JADX INFO: compiled from: MaskParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class u {
    static g a(c cVar, d dVar) throws IOException {
        cVar.h();
        g.a aVar = null;
        h hVarK = null;
        p251t2.d dVarH = null;
        boolean zH = false;
        while (cVar.D()) {
            String strR = cVar.R();
            strR.getClass();
            switch (strR) {
                case "o":
                    dVarH = C5681d.h(cVar, dVar);
                    break;
                case "pt":
                    hVarK = C5681d.k(cVar, dVar);
                    break;
                case "inv":
                    zH = cVar.H();
                    break;
                case "mode":
                    String strS = cVar.S();
                    strS.getClass();
                    switch (strS) {
                        case "a":
                            aVar = g.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            dVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = g.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = g.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = g.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            p329z2.d.c("Unknown mask mode " + strR + ". Defaulting to Add.");
                            aVar = g.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    cVar.c0();
                    break;
            }
        }
        cVar.k();
        return new g(aVar, hVarK, dVarH, zH);
    }
}
