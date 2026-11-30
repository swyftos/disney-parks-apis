package ne;

import android.graphics.PointF;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
class c0 {
    private static final oe.c.a a = oe.c.a.a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d");

    static ke.k a(oe.c cVar, be.j jVar, int i) throws IOException {
        boolean zH = false;
        boolean z = i == 3;
        String strU = null;
        ke.k.a aVarForValue = null;
        je.b bVarF = null;
        je.o<PointF, PointF> oVarB = null;
        je.b bVarF2 = null;
        je.b bVarE = null;
        je.b bVarE2 = null;
        je.b bVarF3 = null;
        je.b bVarF4 = null;
        while (cVar.F()) {
            switch (cVar.d0(a)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    strU = cVar.U();
                    break;
                case 1:
                    aVarForValue = ke.k.a.forValue(cVar.M());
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
                    zH = cVar.H();
                    break;
                case 10:
                    z = cVar.M() == 3;
                    break;
                default:
                    cVar.i0();
                    cVar.j0();
                    break;
            }
        }
        return new ke.k(strU, aVarForValue, bVarF, oVarB, bVarF2, bVarE, bVarE2, bVarF3, bVarF4, zH, z);
    }
}
