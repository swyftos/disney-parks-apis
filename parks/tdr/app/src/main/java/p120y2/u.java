package p120y2;

import java.io.IOException;
import p072o2.d;
import p101u2.h;
import p106v2.g;
import p125z2.c;

/* JADX INFO: compiled from: MaskParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class u {
    static g a(c cVar, d dVar) throws IOException {
        cVar.h();
        g.a aVar = null;
        h hVarK = null;
        p101u2.d dVarH = null;
        boolean zG = false;
        while (cVar.E()) {
            String strQ = cVar.Q();
            strQ.getClass();
            switch (strQ) {
                case "o":
                    dVarH = C1468d.h(cVar, dVar);
                    break;
                case "pt":
                    hVarK = C1468d.k(cVar, dVar);
                    break;
                case "inv":
                    zG = cVar.G();
                    break;
                case "mode":
                    String strR = cVar.R();
                    strR.getClass();
                    switch (strR) {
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
                            A2.d.c("Unknown mask mode " + strQ + ". Defaulting to Add.");
                            aVar = g.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    cVar.j0();
                    break;
            }
        }
        cVar.k();
        return new g(aVar, hVarK, dVarH, zG);
    }
}
