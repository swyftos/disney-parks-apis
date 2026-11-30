package ge;

import android.graphics.PointF;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class c {
    private static final he.c.a a = he.c.a.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");
    private static final he.c.a b = he.c.a.a("k");

    private static boolean a(ce.e eVar) {
        if (eVar != null) {
            return eVar.isStatic() && eVar.i().get(0).b.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean b(ce.o<PointF, PointF> oVar) {
        if (oVar != null) {
            return !(oVar instanceof ce.i) && oVar.isStatic() && oVar.i().get(0).b.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean c(ce.b bVar) {
        if (bVar != null) {
            return bVar.isStatic() && ((Float) ((je.a) bVar.i().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean d(ce.g gVar) {
        if (gVar != null) {
            return gVar.isStatic() && ((je.d) ((je.a) gVar.i().get(0)).b).a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean e(ce.b bVar) {
        if (bVar != null) {
            return bVar.isStatic() && ((Float) ((je.a) bVar.i().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean f(ce.b bVar) {
        if (bVar != null) {
            return bVar.isStatic() && ((Float) ((je.a) bVar.i().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x0086  */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    public static ce.n g(he.c cVar, ud.j jVar) throws IOException {
        ce.b bVarF;
        ud.j jVar2 = jVar;
        Float fValueOf = Float.valueOf(0.0f);
        boolean z = cVar.M() == he.c.b.BEGIN_OBJECT;
        if (z) {
            cVar.f();
        }
        ce.b bVar = null;
        ce.e eVarA = null;
        ce.o<PointF, PointF> oVarB = null;
        ce.g gVarJ = null;
        ce.b bVarF2 = null;
        ce.b bVarF3 = null;
        ce.d dVarH = null;
        ce.b bVarF4 = null;
        ce.b bVarF5 = null;
        while (cVar.l()) {
            switch (cVar.S(a)) {
                case 0:
                    cVar.f();
                    while (cVar.l()) {
                        if (cVar.S(b) != 0) {
                            cVar.T();
                            cVar.V();
                        } else {
                            eVarA = a.a(cVar, jVar);
                        }
                    }
                    cVar.k();
                    jVar2 = jVar;
                    break;
                case 1:
                    oVarB = a.b(cVar, jVar);
                    jVar2 = jVar;
                    break;
                case 2:
                    gVarJ = d.j(cVar, jVar);
                    jVar2 = jVar;
                    break;
                case 3:
                    jVar2.a("Lottie doesn't support 3D layers.");
                    bVarF = d.f(cVar, jVar2, false);
                    if (bVarF.i().isEmpty()) {
                        bVarF.i().add(new je.a(jVar2, fValueOf, fValueOf, null, 0.0f, Float.valueOf(jVar2.f())));
                    } else if (((je.a) bVarF.i().get(0)).b == 0) {
                        bVarF.i().set(0, new je.a(jVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(jVar.f())));
                    }
                    jVar2 = jVar;
                    bVar = bVarF;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    bVarF = d.f(cVar, jVar2, false);
                    if (bVarF.i().isEmpty()) {
                        bVarF.i().add(new je.a(jVar2, fValueOf, fValueOf, null, 0.0f, Float.valueOf(jVar2.f())));
                    } else if (((je.a) bVarF.i().get(0)).b == 0) {
                        bVarF.i().set(0, new je.a(jVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(jVar.f())));
                    }
                    jVar2 = jVar;
                    bVar = bVarF;
                    break;
                case 5:
                    dVarH = d.h(cVar, jVar);
                    break;
                case 6:
                    bVarF4 = d.f(cVar, jVar2, false);
                    break;
                case 7:
                    bVarF5 = d.f(cVar, jVar2, false);
                    break;
                case 8:
                    bVarF2 = d.f(cVar, jVar2, false);
                    break;
                case 9:
                    bVarF3 = d.f(cVar, jVar2, false);
                    break;
                default:
                    cVar.T();
                    cVar.V();
                    break;
            }
        }
        if (z) {
            cVar.k();
        }
        ce.e eVar = a(eVarA) ? null : eVarA;
        if (b(oVarB)) {
            oVarB = null;
        }
        return new ce.n(eVar, oVarB, d(gVarJ) ? null : gVarJ, c(bVar) ? null : bVar, dVarH, bVarF4, bVarF5, f(bVarF2) ? null : bVarF2, e(bVarF3) ? null : bVarF3);
    }
}
