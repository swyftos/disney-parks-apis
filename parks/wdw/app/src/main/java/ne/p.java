package ne;

import android.graphics.Path;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes24.dex */
class p {
    private static final oe.c.a a = oe.c.a.a("nm", "g", "o", "t", "s", "e", "r", "hd");
    private static final oe.c.a b = oe.c.a.a("p", "k");

    static ke.e a(oe.c cVar, be.j jVar) throws IOException {
        je.d dVar = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strU = null;
        ke.g gVar = null;
        je.c cVarG = null;
        je.f fVarI = null;
        je.f fVarI2 = null;
        boolean zH = false;
        while (cVar.F()) {
            switch (cVar.d0(a)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    strU = cVar.U();
                    break;
                case 1:
                    cVar.n();
                    int iM = -1;
                    while (cVar.F()) {
                        int iD0 = cVar.d0(b);
                        if (iD0 == 0) {
                            iM = cVar.M();
                        } else if (iD0 != 1) {
                            cVar.i0();
                            cVar.j0();
                        } else {
                            cVarG = d.g(cVar, jVar, iM);
                        }
                    }
                    cVar.E();
                    break;
                case 2:
                    dVar = d.h(cVar, jVar);
                    break;
                case 3:
                    gVar = cVar.M() == 1 ? ke.g.LINEAR : ke.g.RADIAL;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    fVarI = d.i(cVar, jVar);
                    break;
                case 5:
                    fVarI2 = d.i(cVar, jVar);
                    break;
                case 6:
                    fillType = cVar.M() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zH = cVar.H();
                    break;
                default:
                    cVar.i0();
                    cVar.j0();
                    break;
            }
        }
        if (dVar == null) {
            dVar = new je.d(Collections.singletonList(new qe.a(100)));
        }
        return new ke.e(strU, gVar, fillType, cVarG, dVar, fVarI, fVarI2, null, null, zH);
    }
}
