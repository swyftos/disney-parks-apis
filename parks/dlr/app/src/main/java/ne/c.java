package ne;

import android.graphics.PointF;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class c {
    private static final oe.c.a a = oe.c.a.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");
    private static final oe.c.a b = oe.c.a.a("k");

    private static boolean a(je.e eVar) {
        if (eVar != null) {
            return eVar.isStatic() && eVar.q().get(0).b.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean b(je.o<PointF, PointF> oVar) {
        if (oVar != null) {
            return !(oVar instanceof je.i) && oVar.isStatic() && oVar.q().get(0).b.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean c(je.b bVar) {
        if (bVar != null) {
            return bVar.isStatic() && ((Float) ((qe.a) bVar.q().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean d(je.g gVar) {
        if (gVar != null) {
            return gVar.isStatic() && ((qe.d) ((qe.a) gVar.q().get(0)).b).a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean e(je.b bVar) {
        if (bVar != null) {
            return bVar.isStatic() && ((Float) ((qe.a) bVar.q().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean f(je.b bVar) {
        if (bVar != null) {
            return bVar.isStatic() && ((Float) ((qe.a) bVar.q().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x0086  */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    public static je.n g(oe.c cVar, be.j jVar) throws IOException {
        je.b bVarF;
        be.j jVar2 = jVar;
        Float fValueOf = Float.valueOf(0.0f);
        boolean z = cVar.V() == oe.c.b.BEGIN_OBJECT;
        if (z) {
            cVar.n();
        }
        je.b bVar = null;
        je.e eVarA = null;
        je.o<PointF, PointF> oVarB = null;
        je.g gVarJ = null;
        je.b bVarF2 = null;
        je.b bVarF3 = null;
        je.d dVarH = null;
        je.b bVarF4 = null;
        je.b bVarF5 = null;
        while (cVar.w()) {
            switch (cVar.Y(a)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    cVar.n();
                    while (cVar.w()) {
                        if (cVar.Y(b) != 0) {
                            cVar.b0();
                            cVar.c0();
                        } else {
                            eVarA = a.a(cVar, jVar);
                        }
                    }
                    cVar.u();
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
                    if (bVarF.q().isEmpty()) {
                        bVarF.q().add(new qe.a(jVar2, fValueOf, fValueOf, null, 0.0f, Float.valueOf(jVar2.f())));
                    } else if (((qe.a) bVarF.q().get(0)).b == 0) {
                        bVarF.q().set(0, new qe.a(jVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(jVar.f())));
                    }
                    jVar2 = jVar;
                    bVar = bVarF;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    bVarF = d.f(cVar, jVar2, false);
                    if (bVarF.q().isEmpty()) {
                        bVarF.q().add(new qe.a(jVar2, fValueOf, fValueOf, null, 0.0f, Float.valueOf(jVar2.f())));
                    } else if (((qe.a) bVarF.q().get(0)).b == 0) {
                        bVarF.q().set(0, new qe.a(jVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(jVar.f())));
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
                    cVar.b0();
                    cVar.c0();
                    break;
            }
        }
        if (z) {
            cVar.u();
        }
        je.e eVar = a(eVarA) ? null : eVarA;
        if (b(oVarB)) {
            oVarB = null;
        }
        return new je.n(eVar, oVarB, d(gVarJ) ? null : gVarJ, c(bVar) ? null : bVar, dVarH, bVarF4, bVarF5, f(bVarF2) ? null : bVarF2, e(bVarF3) ? null : bVarF3);
    }
}
