package ne;

import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
class x {
    static ke.i a(oe.c cVar, be.j jVar) throws IOException {
        cVar.n();
        ke.i.a aVar = null;
        je.h hVarK = null;
        je.d dVarH = null;
        boolean zH = false;
        while (cVar.F()) {
            String strQ = cVar.Q();
            strQ.getClass();
            switch (strQ) {
                case "o":
                    dVarH = d.h(cVar, jVar);
                    break;
                case "pt":
                    hVarK = d.k(cVar, jVar);
                    break;
                case "inv":
                    zH = cVar.H();
                    break;
                case "mode":
                    String strU = cVar.U();
                    strU.getClass();
                    switch (strU) {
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
                            pe.e.c("Unknown mask mode " + strQ + ". Defaulting to Add.");
                            aVar = ke.i.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    cVar.j0();
                    break;
            }
        }
        cVar.E();
        return new ke.i(aVar, hVarK, dVarH, zH);
    }
}
