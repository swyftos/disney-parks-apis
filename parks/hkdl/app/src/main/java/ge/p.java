package ge;

import android.graphics.Path;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class p {
    private static final he.c.a a = he.c.a.a("nm", "g", "o", "t", "s", "e", "r", "hd");
    private static final he.c.a b = he.c.a.a("p", "k");

    static de.e a(he.c cVar, ud.j jVar) throws IOException {
        ce.d dVar = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strB = null;
        de.g gVar = null;
        ce.c cVarG = null;
        ce.f fVarI = null;
        ce.f fVarI2 = null;
        boolean zQ = false;
        while (cVar.l()) {
            switch (cVar.S(a)) {
                case 0:
                    strB = cVar.B();
                    break;
                case 1:
                    cVar.f();
                    int iY = -1;
                    while (cVar.l()) {
                        int iS = cVar.S(b);
                        if (iS == 0) {
                            iY = cVar.y();
                        } else if (iS != 1) {
                            cVar.T();
                            cVar.V();
                        } else {
                            cVarG = d.g(cVar, jVar, iY);
                        }
                    }
                    cVar.k();
                    break;
                case 2:
                    dVar = d.h(cVar, jVar);
                    break;
                case 3:
                    gVar = cVar.y() == 1 ? de.g.LINEAR : de.g.RADIAL;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    fVarI = d.i(cVar, jVar);
                    break;
                case 5:
                    fVarI2 = d.i(cVar, jVar);
                    break;
                case 6:
                    fillType = cVar.y() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zQ = cVar.q();
                    break;
                default:
                    cVar.T();
                    cVar.V();
                    break;
            }
        }
        if (dVar == null) {
            dVar = new ce.d(Collections.singletonList(new je.a(100)));
        }
        return new de.e(strB, gVar, fillType, cVarG, dVar, fVarI, fVarI2, null, null, zQ);
    }
}
