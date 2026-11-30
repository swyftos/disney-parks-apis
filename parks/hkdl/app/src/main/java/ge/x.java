package ge;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class x {
    static de.i a(he.c cVar, ud.j jVar) throws IOException {
        cVar.f();
        de.i.a aVar = null;
        ce.h hVarK = null;
        ce.d dVarH = null;
        boolean zQ = false;
        while (cVar.l()) {
            String strA = cVar.A();
            strA.getClass();
            switch (strA) {
                case "o":
                    dVarH = d.h(cVar, jVar);
                    break;
                case "pt":
                    hVarK = d.k(cVar, jVar);
                    break;
                case "inv":
                    zQ = cVar.q();
                    break;
                case "mode":
                    String strB = cVar.B();
                    strB.getClass();
                    switch (strB) {
                        case "a":
                            aVar = de.i.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            jVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = de.i.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = de.i.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = de.i.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            ie.e.c("Unknown mask mode " + strA + ". Defaulting to Add.");
                            aVar = de.i.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    cVar.V();
                    break;
            }
        }
        cVar.k();
        return new de.i(aVar, hVarK, dVarH, zQ);
    }
}
