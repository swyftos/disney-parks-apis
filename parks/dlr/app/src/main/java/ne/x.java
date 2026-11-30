package ne;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class x {
    static ke.i a(oe.c cVar, be.j jVar) throws IOException {
        cVar.n();
        ke.i.a aVar = null;
        je.h hVarK = null;
        je.d dVarH = null;
        boolean zD = false;
        while (cVar.w()) {
            String strO = cVar.O();
            strO.getClass();
            switch (strO) {
                case "o":
                    dVarH = d.h(cVar, jVar);
                    break;
                case "pt":
                    hVarK = d.k(cVar, jVar);
                    break;
                case "inv":
                    zD = cVar.D();
                    break;
                case "mode":
                    String strP = cVar.P();
                    strP.getClass();
                    switch (strP) {
                        case "a":
                            aVar = ke.i.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            jVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = ke.i.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = ke.i.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = ke.i.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            pe.e.c("Unknown mask mode " + strO + ". Defaulting to Add.");
                            aVar = ke.i.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    cVar.c0();
                    break;
            }
        }
        cVar.u();
        return new ke.i(aVar, hVarK, dVarH, zD);
    }
}
