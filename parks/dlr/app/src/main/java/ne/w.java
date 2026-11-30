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

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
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
        float fH = 0.0f;
        float fH2 = 0.0f;
        float fH3 = 0.0f;
        int iH = 0;
        int iH2 = 0;
        while (cVar.w()) {
            switch (cVar.Y(a)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    iH2 = (int) cVar.H();
                    fE = fE;
                    break;
                case 1:
                    iH = (int) cVar.H();
                    fE = fE;
                    break;
                case 2:
                    fH = (float) cVar.H();
                    fE = fE;
                    break;
                case 3:
                    fH2 = ((float) cVar.H()) - 0.01f;
                    fE = fE;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    fH3 = (float) cVar.H();
                    fE = fE;
                    break;
                case 5:
                    String[] strArrSplit = cVar.P().split("\\.");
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
                    cVar.b0();
                    cVar.c0();
                    break;
            }
        }
        float f = fE;
        jVar.u(new Rect(0, 0, (int) (iH2 * f), (int) (iH * f)), fH, fH2, fH3, arrayList, b0Var, map, map2, pe.l.e(), m1Var, map3, arrayList2, iH2, iH);
        return jVar;
    }

    private static void b(oe.c cVar, be.j jVar, Map<String, List<le.e>> map, Map<String, be.a0> map2) throws IOException {
        cVar.b();
        while (cVar.w()) {
            ArrayList arrayList = new ArrayList();
            androidx.collection.b0 b0Var = new androidx.collection.b0();
            cVar.n();
            int iK = 0;
            int iK2 = 0;
            String strP = null;
            String strP2 = null;
            String strP3 = null;
            while (cVar.w()) {
                int iY = cVar.Y(b);
                if (iY == 0) {
                    strP = cVar.P();
                } else if (iY == 1) {
                    cVar.b();
                    while (cVar.w()) {
                        le.e eVarB = v.b(cVar, jVar);
                        b0Var.h(eVarB.e(), eVarB);
                        arrayList.add(eVarB);
                    }
                    cVar.q();
                } else if (iY == 2) {
                    iK = cVar.K();
                } else if (iY == 3) {
                    iK2 = cVar.K();
                } else if (iY == 4) {
                    strP2 = cVar.P();
                } else if (iY != 5) {
                    cVar.b0();
                    cVar.c0();
                } else {
                    strP3 = cVar.P();
                }
            }
            cVar.u();
            if (strP2 != null) {
                be.a0 a0Var = new be.a0(iK, iK2, strP, strP2, strP3);
                map2.put(a0Var.e(), a0Var);
            } else {
                map.put(strP, arrayList);
            }
        }
        cVar.q();
    }

    private static void c(oe.c cVar, be.j jVar, m1<ie.d> m1Var) throws IOException {
        cVar.b();
        while (cVar.w()) {
            ie.d dVarA = m.a(cVar, jVar);
            m1Var.k(dVarA.hashCode(), dVarA);
        }
        cVar.q();
    }

    private static void d(oe.c cVar, Map<String, ie.c> map) throws IOException {
        cVar.n();
        while (cVar.w()) {
            if (cVar.Y(c) != 0) {
                cVar.b0();
                cVar.c0();
            } else {
                cVar.b();
                while (cVar.w()) {
                    ie.c cVarA = n.a(cVar);
                    map.put(cVarA.b(), cVarA);
                }
                cVar.q();
            }
        }
        cVar.u();
    }

    private static void e(oe.c cVar, be.j jVar, List<le.e> list, androidx.collection.b0<le.e> b0Var) throws IOException {
        cVar.b();
        int i = 0;
        while (cVar.w()) {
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
        while (cVar.w()) {
            cVar.n();
            float fH = 0.0f;
            String strP = null;
            float fH2 = 0.0f;
            while (cVar.w()) {
                int iY = cVar.Y(d);
                if (iY == 0) {
                    strP = cVar.P();
                } else if (iY == 1) {
                    fH = (float) cVar.H();
                } else if (iY != 2) {
                    cVar.b0();
                    cVar.c0();
                } else {
                    fH2 = (float) cVar.H();
                }
            }
            cVar.u();
            list.add(new ie.h(strP, fH, fH2));
        }
        cVar.q();
    }
}
