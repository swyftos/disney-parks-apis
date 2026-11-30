package ge;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class h {
    private static final he.c.a a = he.c.a.a("ty", "d");

    static de.c a(he.c cVar, ud.j jVar) throws IOException {
        de.c cVarA;
        String strB;
        cVar.f();
        byte b = 2;
        int iY = 2;
        while (true) {
            cVarA = null;
            if (!cVar.l()) {
                strB = null;
                break;
            }
            int iS = cVar.S(a);
            if (iS == 0) {
                strB = cVar.B();
                break;
            }
            if (iS != 1) {
                cVar.T();
                cVar.V();
            } else {
                iY = cVar.y();
            }
        }
        if (strB == null) {
            return null;
        }
        switch (strB.hashCode()) {
            case 3239:
                b = !strB.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                b = !strB.equals("fl") ? (byte) -1 : (byte) 1;
                break;
            case 3295:
                if (!strB.equals("gf")) {
                    b = -1;
                }
                break;
            case 3307:
                b = !strB.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b = !strB.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b = !strB.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b = !strB.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b = !strB.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b = !strB.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b = !strB.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b = !strB.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b = !strB.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b = !strB.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b = !strB.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                cVarA = f.a(cVar, jVar, iY);
                break;
            case 1:
                cVarA = i0.a(cVar, jVar);
                break;
            case 2:
                cVarA = p.a(cVar, jVar);
                break;
            case 3:
                cVarA = j0.a(cVar, jVar);
                break;
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                cVarA = q.a(cVar, jVar);
                break;
            case 5:
                cVarA = y.a(cVar);
                jVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                cVarA = d0.a(cVar, jVar);
                break;
            case 7:
                cVarA = f0.a(cVar, jVar);
                break;
            case 8:
                cVarA = e0.a(cVar, jVar);
                break;
            case 9:
                cVarA = k0.a(cVar, jVar);
                break;
            case 10:
                cVarA = c0.a(cVar, jVar, iY);
                break;
            case 11:
                cVarA = l0.a(cVar, jVar);
                break;
            case 12:
                cVarA = m0.a(cVar, jVar);
                break;
            case 13:
                cVarA = c.g(cVar, jVar);
                break;
            default:
                ie.e.c("Unknown shape type " + strB);
                break;
        }
        while (cVar.l()) {
            cVar.V();
        }
        cVar.k();
        return cVarA;
    }
}
