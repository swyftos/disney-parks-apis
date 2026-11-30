package ne;

import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class l0 {
    private static final oe.c.a a = oe.c.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");
    private static final oe.c.a b = oe.c.a.a("n", "v");

    /* JADX WARN: Multi-variable type inference failed */
    static ke.s a(oe.c cVar, be.j jVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strP = null;
        ke.s.a aVar = null;
        ke.s.b bVar = null;
        Object obj = null;
        je.a aVarC = null;
        je.b bVarE = null;
        String str = null;
        float fH = 0.0f;
        boolean zD = false;
        je.d dVar = null;
        while (cVar.w()) {
            switch (cVar.Y(a)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    strP = cVar.P();
                    break;
                case 1:
                    aVarC = d.c(cVar, jVar);
                    break;
                case 2:
                    bVarE = d.e(cVar, jVar);
                    break;
                case 3:
                    dVar = d.h(cVar, jVar);
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    aVar = ke.s.a.values()[cVar.K() - 1];
                    break;
                case 5:
                    bVar = ke.s.b.values()[cVar.K() - 1];
                    break;
                case 6:
                    fH = (float) cVar.H();
                    break;
                case 7:
                    zD = cVar.D();
                    break;
                case 8:
                    cVar.b();
                    while (cVar.w()) {
                        cVar.n();
                        String strP2 = str;
                        Object objE = strP2;
                        while (cVar.w()) {
                            int iY = cVar.Y(b);
                            if (iY == 0) {
                                strP2 = cVar.P();
                            } else if (iY != 1) {
                                cVar.b0();
                                cVar.c0();
                            } else {
                                objE = d.e(cVar, jVar);
                            }
                        }
                        cVar.u();
                        strP2.getClass();
                        switch (strP2) {
                            case "d":
                            case "g":
                                jVar.w(true);
                                arrayList.add(objE);
                                break;
                            case "o":
                                obj = objE;
                                break;
                        }
                        str = null;
                    }
                    cVar.q();
                    if (arrayList.size() == 1) {
                        arrayList.add((je.b) arrayList.get(0));
                    }
                    break;
                default:
                    cVar.c0();
                    continue;
            }
            str = null;
        }
        if (dVar == null) {
            dVar = new je.d(Collections.singletonList(new qe.a(100)));
        }
        if (aVar == null) {
            aVar = ke.s.a.BUTT;
        }
        if (bVar == null) {
            bVar = ke.s.b.MITER;
        }
        return new ke.s(strP, obj, arrayList, aVarC, dVar, bVarE, aVar, bVar, fH, zD);
    }
}
