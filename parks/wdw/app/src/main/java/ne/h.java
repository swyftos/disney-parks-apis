package ne;

import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
class h {
    private static final oe.c.a a = oe.c.a.a("ty", "d");

    static ke.c a(oe.c cVar, be.j jVar) throws IOException {
        ke.c cVarA;
        String strU;
        cVar.n();
        byte b = 2;
        int iM = 2;
        while (true) {
            cVarA = null;
            if (!cVar.F()) {
                strU = null;
                break;
            }
            int iD0 = cVar.d0(a);
            if (iD0 == 0) {
                strU = cVar.U();
                break;
            }
            if (iD0 != 1) {
                cVar.i0();
                cVar.j0();
            } else {
                iM = cVar.M();
            }
        }
        if (strU == null) {
            return null;
        }
        switch (strU.hashCode()) {
            case 3239:
                b = !strU.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                b = !strU.equals("fl") ? (byte) -1 : (byte) 1;
                break;
            case 3295:
                if (!strU.equals("gf")) {
                    b = -1;
                }
                break;
            case 3307:
                b = !strU.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b = !strU.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b = !strU.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b = !strU.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b = !strU.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b = !strU.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b = !strU.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b = !strU.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b = !strU.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b = !strU.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b = !strU.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                cVarA = f.a(cVar, jVar, iM);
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
                cVarA = c0.a(cVar, jVar, iM);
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
                pe.e.c("Unknown shape type " + strU);
                break;
        }
        while (cVar.F()) {
            cVar.j0();
        }
        cVar.E();
        return cVarA;
    }
}
