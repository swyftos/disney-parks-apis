package ne;

import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes24.dex */
class l0 {
    private static final oe.c.a a = oe.c.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");
    private static final oe.c.a b = oe.c.a.a("n", "v");

    /* JADX WARN: Multi-variable type inference failed */
    static ke.s a(oe.c cVar, be.j jVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strU = null;
        ke.s.a aVar = null;
        ke.s.b bVar = null;
        Object obj = null;
        je.a aVarC = null;
        je.b bVarE = null;
        String str = null;
        float fK = 0.0f;
        boolean zH = false;
        je.d dVar = null;
        while (cVar.F()) {
            switch (cVar.d0(a)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    strU = cVar.U();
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
                    aVar = ke.s.a.values()[cVar.M() - 1];
                    break;
                case 5:
                    bVar = ke.s.b.values()[cVar.M() - 1];
                    break;
                case 6:
                    fK = (float) cVar.K();
                    break;
                case 7:
                    zH = cVar.H();
                    break;
                case 8:
                    cVar.b();
                    while (cVar.F()) {
                        cVar.n();
                        String strU2 = str;
                        Object objE = strU2;
                        while (cVar.F()) {
                            int iD0 = cVar.d0(b);
                            if (iD0 == 0) {
                                strU2 = cVar.U();
                            } else if (iD0 != 1) {
                                cVar.i0();
                                cVar.j0();
                            } else {
                                objE = d.e(cVar, jVar);
                            }
                        }
                        cVar.E();
                        strU2.getClass();
                        switch (strU2) {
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
                    cVar.j0();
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
        return new ke.s(strU, obj, arrayList, aVarC, dVar, bVarE, aVar, bVar, fK, zH);
    }
}
