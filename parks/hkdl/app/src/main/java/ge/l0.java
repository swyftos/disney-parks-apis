package ge;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class l0 {
    private static final he.c.a a = he.c.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");
    private static final he.c.a b = he.c.a.a("n", "v");

    /* JADX WARN: Multi-variable type inference failed */
    static de.s a(he.c cVar, ud.j jVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strB = null;
        de.s.a aVar = null;
        de.s.b bVar = null;
        Object obj = null;
        ce.a aVarC = null;
        ce.b bVarE = null;
        String str = null;
        float fS = 0.0f;
        boolean zQ = false;
        ce.d dVar = null;
        while (cVar.l()) {
            switch (cVar.S(a)) {
                case 0:
                    strB = cVar.B();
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
                    aVar = de.s.a.values()[cVar.y() - 1];
                    break;
                case 5:
                    bVar = de.s.b.values()[cVar.y() - 1];
                    break;
                case 6:
                    fS = (float) cVar.s();
                    break;
                case 7:
                    zQ = cVar.q();
                    break;
                case 8:
                    cVar.b();
                    while (cVar.l()) {
                        cVar.f();
                        String strB2 = str;
                        Object objE = strB2;
                        while (cVar.l()) {
                            int iS = cVar.S(b);
                            if (iS == 0) {
                                strB2 = cVar.B();
                            } else if (iS != 1) {
                                cVar.T();
                                cVar.V();
                            } else {
                                objE = d.e(cVar, jVar);
                            }
                        }
                        cVar.k();
                        strB2.getClass();
                        switch (strB2) {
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
                    cVar.i();
                    if (arrayList.size() == 1) {
                        arrayList.add((ce.b) arrayList.get(0));
                    }
                    break;
                default:
                    cVar.V();
                    continue;
            }
            str = null;
        }
        if (dVar == null) {
            dVar = new ce.d(Collections.singletonList(new je.a(100)));
        }
        if (aVar == null) {
            aVar = de.s.a.BUTT;
        }
        if (bVar == null) {
            bVar = de.s.b.MITER;
        }
        return new de.s(strB, obj, arrayList, aVarC, dVar, bVarE, aVar, bVar, fS, zQ);
    }
}
