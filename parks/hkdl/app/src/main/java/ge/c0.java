package ge;

import android.graphics.PointF;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class c0 {
    private static final he.c.a a = he.c.a.a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d");

    static de.k a(he.c cVar, ud.j jVar, int i) throws IOException {
        boolean zQ = false;
        boolean z = i == 3;
        String strB = null;
        de.k.a aVarForValue = null;
        ce.b bVarF = null;
        ce.o<PointF, PointF> oVarB = null;
        ce.b bVarF2 = null;
        ce.b bVarE = null;
        ce.b bVarE2 = null;
        ce.b bVarF3 = null;
        ce.b bVarF4 = null;
        while (cVar.l()) {
            switch (cVar.S(a)) {
                case 0:
                    strB = cVar.B();
                    break;
                case 1:
                    aVarForValue = de.k.a.forValue(cVar.y());
                    break;
                case 2:
                    bVarF = d.f(cVar, jVar, false);
                    break;
                case 3:
                    oVarB = a.b(cVar, jVar);
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    bVarF2 = d.f(cVar, jVar, false);
                    break;
                case 5:
                    bVarE2 = d.e(cVar, jVar);
                    break;
                case 6:
                    bVarF4 = d.f(cVar, jVar, false);
                    break;
                case 7:
                    bVarE = d.e(cVar, jVar);
                    break;
                case 8:
                    bVarF3 = d.f(cVar, jVar, false);
                    break;
                case 9:
                    zQ = cVar.q();
                    break;
                case 10:
                    z = cVar.y() == 3;
                    break;
                default:
                    cVar.T();
                    cVar.V();
                    break;
            }
        }
        return new de.k(strB, aVarForValue, bVarF, oVarB, bVarF2, bVarE, bVarE2, bVarF3, bVarF4, zQ, z);
    }
}
