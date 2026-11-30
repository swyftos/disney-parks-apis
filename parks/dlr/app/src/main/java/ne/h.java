package ne;

import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class h {
    private static final oe.c.a a = oe.c.a.a("ty", "d");

    static ke.c a(oe.c cVar, be.j jVar) throws IOException {
        ke.c cVarA;
        String strP;
        cVar.n();
        byte b = 2;
        int iK = 2;
        while (true) {
            cVarA = null;
            if (!cVar.w()) {
                strP = null;
                break;
            }
            int iY = cVar.Y(a);
            if (iY == 0) {
                strP = cVar.P();
                break;
            }
            if (iY != 1) {
                cVar.b0();
                cVar.c0();
            } else {
                iK = cVar.K();
            }
        }
        if (strP == null) {
            return null;
        }
        switch (strP.hashCode()) {
            case 3239:
                b = !strP.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                b = !strP.equals("fl") ? (byte) -1 : (byte) 1;
                break;
            case 3295:
                if (!strP.equals("gf")) {
                    b = -1;
                }
                break;
            case 3307:
                b = !strP.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b = !strP.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b = !strP.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b = !strP.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b = !strP.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b = !strP.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b = !strP.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b = !strP.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b = !strP.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b = !strP.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b = !strP.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                cVarA = f.a(cVar, jVar, iK);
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
                cVarA = c0.a(cVar, jVar, iK);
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
                pe.e.c("Unknown shape type " + strP);
                break;
        }
        while (cVar.w()) {
            cVar.c0();
        }
        cVar.u();
        return cVarA;
    }
}
