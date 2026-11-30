package ge;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class q {
    private static final he.c.a a = he.c.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");
    private static final he.c.a b = he.c.a.a("p", "k");
    private static final he.c.a c = he.c.a.a("n", "v");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0027. Please report as an issue. */
    static de.f a(he.c cVar, ud.j jVar) throws IOException {
        ce.d dVar;
        ArrayList arrayList = new ArrayList();
        de.g gVar = null;
        String strB = null;
        ce.c cVarG = null;
        ce.f fVarI = null;
        ce.f fVarI2 = null;
        ce.b bVarE = null;
        de.s.a aVar = null;
        de.s.b bVar = null;
        ce.b bVar2 = null;
        float fS = 0.0f;
        boolean zQ = false;
        ce.d dVarH = null;
        while (cVar.l()) {
            de.g gVar2 = gVar;
            switch (cVar.S(a)) {
                case 0:
                    strB = cVar.B();
                    gVar = gVar2;
                    break;
                case 1:
                    dVar = dVarH;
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
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 2:
                    dVarH = d.h(cVar, jVar);
                    gVar = gVar2;
                    break;
                case 3:
                    dVar = dVarH;
                    gVar = cVar.y() == 1 ? de.g.LINEAR : de.g.RADIAL;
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
                    aVar = de.s.a.values()[cVar.y() - 1];
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 8:
                    dVar = dVarH;
                    bVar = de.s.b.values()[cVar.y() - 1];
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 9:
                    dVar = dVarH;
                    fS = (float) cVar.s();
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                case 10:
                    zQ = cVar.q();
                    gVar = gVar2;
                    break;
                case 11:
                    cVar.b();
                    while (cVar.l()) {
                        cVar.f();
                        String strB2 = null;
                        ce.b bVarE2 = null;
                        while (cVar.l()) {
                            int iS2 = cVar.S(c);
                            if (iS2 != 0) {
                                ce.d dVar2 = dVarH;
                                if (iS2 != 1) {
                                    cVar.T();
                                    cVar.V();
                                } else {
                                    bVarE2 = d.e(cVar, jVar);
                                }
                                dVarH = dVar2;
                            } else {
                                strB2 = cVar.B();
                            }
                        }
                        ce.d dVar3 = dVarH;
                        cVar.k();
                        if (strB2.equals("o")) {
                            bVar2 = bVarE2;
                        } else {
                            if (strB2.equals("d") || strB2.equals("g")) {
                                jVar.w(true);
                                arrayList.add(bVarE2);
                            }
                            dVarH = dVar3;
                        }
                        dVarH = dVar3;
                    }
                    dVar = dVarH;
                    cVar.i();
                    if (arrayList.size() == 1) {
                        arrayList.add((ce.b) arrayList.get(0));
                    }
                    gVar = gVar2;
                    dVarH = dVar;
                    break;
                default:
                    cVar.T();
                    cVar.V();
                    gVar = gVar2;
                    break;
            }
        }
        ce.d dVar4 = dVarH;
        return new de.f(strB, gVar, cVarG, dVar4 == null ? new ce.d(Collections.singletonList(new je.a(100))) : dVar4, fVarI, fVarI2, bVarE, aVar, bVar, fS, arrayList, bVar2, zQ);
    }
}
