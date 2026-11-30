package ne;

import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class q {
    private static final oe.c.a a = oe.c.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");
    private static final oe.c.a b = oe.c.a.a("p", "k");
    private static final oe.c.a c = oe.c.a.a("n", "v");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0027. Please report as an issue. */
    static ke.f a(oe.c cVar, be.j jVar) throws IOException {
        je.d dVar;
        ArrayList arrayList = new ArrayList();
        ke.g gVar = null;
        String strP = null;
        je.c cVarG = null;
        je.f fVarI = null;
        je.f fVarI2 = null;
        je.b bVarE = null;
        ke.s.a aVar = null;
        ke.s.b bVar = null;
        je.b bVar2 = null;
        float fH = 0.0f;
        boolean zD = false;
        je.d dVarH = null;
        while (cVar.w()) {
            ke.g gVar2 = gVar;
            switch (cVar.Y(a)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    strP = cVar.P();
                    gVar = gVar2;
                    break;
                case 1:
                    dVar = dVarH;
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
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 2:
                    dVarH = d.h(cVar, jVar);
                    gVar = gVar2;
                    break;
                case 3:
                    dVar = dVarH;
                    gVar = cVar.K() == 1 ? ke.g.LINEAR : ke.g.RADIAL;
                    dVarH = dVar;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    fVarI = d.i(cVar, jVar);
                    gVar = gVar2;
                    break;
                case 5:
                    fVarI2 = d.i(cVar, jVar);
                    gVar = gVar2;
                    break;
                case 6:
                    bVarE = d.e(cVar, jVar);
                    gVar = gVar2;
                    break;
                case 7:
                    dVar = dVarH;
                    aVar = ke.s.a.values()[cVar.K() - 1];
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 8:
                    dVar = dVarH;
                    bVar = ke.s.b.values()[cVar.K() - 1];
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 9:
                    dVar = dVarH;
                    fH = (float) cVar.H();
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 10:
                    zD = cVar.D();
                    gVar = gVar2;
                    break;
                case 11:
                    cVar.b();
                    while (cVar.w()) {
                        cVar.n();
                        String strP2 = null;
                        je.b bVarE2 = null;
                        while (cVar.w()) {
                            int iY2 = cVar.Y(c);
                            if (iY2 != 0) {
                                je.d dVar2 = dVarH;
                                if (iY2 != 1) {
                                    cVar.b0();
                                    cVar.c0();
                                } else {
                                    bVarE2 = d.e(cVar, jVar);
                                }
                                dVarH = dVar2;
                            } else {
                                strP2 = cVar.P();
                            }
                        }
                        je.d dVar3 = dVarH;
                        cVar.u();
                        if (strP2.equals("o")) {
                            bVar2 = bVarE2;
                        } else {
                            if (strP2.equals("d") || strP2.equals("g")) {
                                jVar.w(true);
                                arrayList.add(bVarE2);
                            }
                            dVarH = dVar3;
                        }
                        dVarH = dVar3;
                    }
                    dVar = dVarH;
                    cVar.q();
                    if (arrayList.size() == 1) {
                        arrayList.add((je.b) arrayList.get(0));
                    }
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                default:
                    cVar.b0();
                    cVar.c0();
                    gVar = gVar2;
                    break;
            }
        }
        je.d dVar4 = dVarH;
        return new ke.f(strP, gVar, cVarG, dVar4 == null ? new je.d(Collections.singletonList(new qe.a(100))) : dVar4, fVarI, fVarI2, bVarE, aVar, bVar, fH, arrayList, bVar2, zD);
    }
}
