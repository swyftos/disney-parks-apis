package ne;

import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes24.dex */
class q {
    private static final oe.c.a a = oe.c.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");
    private static final oe.c.a b = oe.c.a.a("p", "k");
    private static final oe.c.a c = oe.c.a.a("n", "v");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0027. Please report as an issue. */
    static ke.f a(oe.c cVar, be.j jVar) throws IOException {
        je.d dVar;
        ArrayList arrayList = new ArrayList();
        ke.g gVar = null;
        String strU = null;
        je.c cVarG = null;
        je.f fVarI = null;
        je.f fVarI2 = null;
        je.b bVarE = null;
        ke.s.a aVar = null;
        ke.s.b bVar = null;
        je.b bVar2 = null;
        float fK = 0.0f;
        boolean zH = false;
        je.d dVarH = null;
        while (cVar.F()) {
            ke.g gVar2 = gVar;
            switch (cVar.d0(a)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    strU = cVar.U();
                    gVar = gVar2;
                    break;
                case 1:
                    dVar = dVarH;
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
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 2:
                    dVarH = d.h(cVar, jVar);
                    gVar = gVar2;
                    break;
                case 3:
                    dVar = dVarH;
                    gVar = cVar.M() == 1 ? ke.g.LINEAR : ke.g.RADIAL;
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
                    aVar = ke.s.a.values()[cVar.M() - 1];
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 8:
                    dVar = dVarH;
                    bVar = ke.s.b.values()[cVar.M() - 1];
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 9:
                    dVar = dVarH;
                    fK = (float) cVar.K();
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 10:
                    zH = cVar.H();
                    gVar = gVar2;
                    break;
                case 11:
                    cVar.b();
                    while (cVar.F()) {
                        cVar.n();
                        String strU2 = null;
                        je.b bVarE2 = null;
                        while (cVar.F()) {
                            int iD1 = cVar.d0(c);
                            if (iD1 != 0) {
                                je.d dVar2 = dVarH;
                                if (iD1 != 1) {
                                    cVar.i0();
                                    cVar.j0();
                                } else {
                                    bVarE2 = d.e(cVar, jVar);
                                }
                                dVarH = dVar2;
                            } else {
                                strU2 = cVar.U();
                            }
                        }
                        je.d dVar3 = dVarH;
                        cVar.E();
                        if (strU2.equals("o")) {
                            bVar2 = bVarE2;
                        } else {
                            if (strU2.equals("d") || strU2.equals("g")) {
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
                    cVar.i0();
                    cVar.j0();
                    gVar = gVar2;
                    break;
            }
        }
        je.d dVar4 = dVarH;
        return new ke.f(strU, gVar, cVarG, dVar4 == null ? new je.d(Collections.singletonList(new qe.a(100))) : dVar4, fVarI, fVarI2, bVarE, aVar, bVar, fK, arrayList, bVar2, zH);
    }
}
