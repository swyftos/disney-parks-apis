package ne;

import android.graphics.Path;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class p {
    private static final oe.c.a a = oe.c.a.a("nm", "g", "o", "t", "s", "e", "r", "hd");
    private static final oe.c.a b = oe.c.a.a("p", "k");

    static ke.e a(oe.c cVar, be.j jVar) throws IOException {
        je.d dVar = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strP = null;
        ke.g gVar = null;
        je.c cVarG = null;
        je.f fVarI = null;
        je.f fVarI2 = null;
        boolean zD = false;
        while (cVar.w()) {
            switch (cVar.Y(a)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    strP = cVar.P();
                    break;
                case 1:
                    cVar.n();
                    int iK = -1;
                    while (cVar.w()) {
                        int iY = cVar.Y(b);
                        if (iY == 0) {
                            iK = cVar.K();
                        } else if (iY != 1) {
                            cVar.b0();
                            cVar.c0();
                        } else {
                            cVarG = d.g(cVar, jVar, iK);
                        }
                    }
                    cVar.u();
                    break;
                case 2:
                    dVar = d.h(cVar, jVar);
                    break;
                case 3:
                    gVar = cVar.K() == 1 ? ke.g.LINEAR : ke.g.RADIAL;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    fVarI = d.i(cVar, jVar);
                    break;
                case 5:
                    fVarI2 = d.i(cVar, jVar);
                    break;
                case 6:
                    fillType = cVar.K() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zD = cVar.D();
                    break;
                default:
                    cVar.b0();
                    cVar.c0();
                    break;
            }
        }
        if (dVar == null) {
            dVar = new je.d(Collections.singletonList(new qe.a(100)));
        }
        return new ke.e(strP, gVar, fillType, cVarG, dVar, fVarI, fVarI2, null, null, zD);
    }
}
