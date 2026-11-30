package ne;

import android.graphics.Rect;
import androidx.collection.m1;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes24.dex */
public class w {
    private static final oe.c.a a = oe.c.a.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    static oe.c.a b = oe.c.a.a("id", "layers", "w", "h", "p", "u");
    private static final oe.c.a c = oe.c.a.a("list");
    private static final oe.c.a d = oe.c.a.a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    public static be.j a(oe.c cVar) throws IOException {
        cVar = cVar;
        float fE = pe.l.e();
        androidx.collection.b0<le.e> b0Var = new androidx.collection.b0<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        m1<ie.d> m1Var = new m1<>();
        be.j jVar = new be.j();
        cVar.n();
        float fK = 0.0f;
        float fK2 = 0.0f;
        float fK3 = 0.0f;
        int iK = 0;
        int iK2 = 0;
        while (cVar.F()) {
            switch (cVar.d0(a)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    iK2 = (int) cVar.K();
                    fE = fE;
                    break;
                case 1:
                    iK = (int) cVar.K();
                    fE = fE;
                    break;
                case 2:
                    fK = (float) cVar.K();
                    fE = fE;
                    break;
                case 3:
                    fK2 = ((float) cVar.K()) - 0.01f;
                    fE = fE;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    fK3 = (float) cVar.K();
                    fE = fE;
                    break;
                case 5:
                    String[] strArrSplit = cVar.U().split("\\.");
                    if (!pe.l.j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        jVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case 6:
                    e(cVar, jVar, arrayList, b0Var);
                    break;
                case 7:
                    b(cVar, jVar, map, map2);
                    break;
                case 8:
                    d(cVar, map3);
                    break;
                case 9:
                    c(cVar, jVar, m1Var);
                    break;
                case 10:
                    f(cVar, arrayList2);
                    break;
                default:
                    cVar.i0();
                    cVar.j0();
                    break;
            }
        }
        float f = fE;
        jVar.u(new Rect(0, 0, (int) (iK2 * f), (int) (iK * f)), fK, fK2, fK3, arrayList, b0Var, map, map2, pe.l.e(), m1Var, map3, arrayList2, iK2, iK);
        return jVar;
    }

    private static void b(oe.c cVar, be.j jVar, Map<String, List<le.e>> map, Map<String, be.a0> map2) throws IOException {
        cVar.b();
        while (cVar.F()) {
            ArrayList arrayList = new ArrayList();
            androidx.collection.b0 b0Var = new androidx.collection.b0();
            cVar.n();
            int iM = 0;
            int iM2 = 0;
            String strU = null;
            String strU2 = null;
            String strU3 = null;
            while (cVar.F()) {
                int iD0 = cVar.d0(b);
                if (iD0 == 0) {
                    strU = cVar.U();
                } else if (iD0 == 1) {
                    cVar.b();
                    while (cVar.F()) {
                        le.e eVarB = v.b(cVar, jVar);
                        b0Var.h(eVarB.e(), eVarB);
                        arrayList.add(eVarB);
                    }
                    cVar.q();
                } else if (iD0 == 2) {
                    iM = cVar.M();
                } else if (iD0 == 3) {
                    iM2 = cVar.M();
                } else if (iD0 == 4) {
                    strU2 = cVar.U();
                } else if (iD0 != 5) {
                    cVar.i0();
                    cVar.j0();
                } else {
                    strU3 = cVar.U();
                }
            }
            cVar.E();
            if (strU2 != null) {
                be.a0 a0Var = new be.a0(iM, iM2, strU, strU2, strU3);
                map2.put(a0Var.e(), a0Var);
            } else {
                map.put(strU, arrayList);
            }
        }
        cVar.q();
    }

    private static void c(oe.c cVar, be.j jVar, m1<ie.d> m1Var) throws IOException {
        cVar.b();
        while (cVar.F()) {
            ie.d dVarA = m.a(cVar, jVar);
            m1Var.k(dVarA.hashCode(), dVarA);
        }
        cVar.q();
    }

    private static void d(oe.c cVar, Map<String, ie.c> map) throws IOException {
        cVar.n();
        while (cVar.F()) {
            if (cVar.d0(c) != 0) {
                cVar.i0();
                cVar.j0();
            } else {
                cVar.b();
                while (cVar.F()) {
                    ie.c cVarA = n.a(cVar);
                    map.put(cVarA.b(), cVarA);
                }
                cVar.q();
            }
        }
        cVar.E();
    }

    private static void e(oe.c cVar, be.j jVar, List<le.e> list, androidx.collection.b0<le.e> b0Var) throws IOException {
        cVar.b();
        int i = 0;
        while (cVar.F()) {
            le.e eVarB = v.b(cVar, jVar);
            if (eVarB.g() == le.e.a.IMAGE) {
                i++;
            }
            list.add(eVarB);
            b0Var.h(eVarB.e(), eVarB);
            if (i > 4) {
                pe.e.c("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        cVar.q();
    }

    private static void f(oe.c cVar, List<ie.h> list) throws IOException {
        cVar.b();
        while (cVar.F()) {
            cVar.n();
            float fK = 0.0f;
            String strU = null;
            float fK2 = 0.0f;
            while (cVar.F()) {
                int iD0 = cVar.d0(d);
                if (iD0 == 0) {
                    strU = cVar.U();
                } else if (iD0 == 1) {
                    fK = (float) cVar.K();
                } else if (iD0 != 2) {
                    cVar.i0();
                    cVar.j0();
                } else {
                    fK2 = (float) cVar.K();
                }
            }
            cVar.E();
            list.add(new ie.h(strU, fK, fK2));
        }
        cVar.q();
    }
}
