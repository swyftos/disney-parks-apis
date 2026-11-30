package ge;

import android.graphics.Rect;
import androidx.collection.m1;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class w {
    private static final he.c.a a = he.c.a.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    static he.c.a b = he.c.a.a("id", "layers", "w", "h", "p", "u");
    private static final he.c.a c = he.c.a.a("list");
    private static final he.c.a d = he.c.a.a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    public static ud.j a(he.c cVar) throws IOException {
        cVar = cVar;
        float fE = ie.l.e();
        androidx.collection.b0<ee.e> b0Var = new androidx.collection.b0<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        m1<be.d> m1Var = new m1<>();
        ud.j jVar = new ud.j();
        cVar.f();
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        int iS = 0;
        int iS2 = 0;
        while (cVar.l()) {
            switch (cVar.S(a)) {
                case 0:
                    iS2 = (int) cVar.s();
                    fE = fE;
                    break;
                case 1:
                    iS = (int) cVar.s();
                    fE = fE;
                    break;
                case 2:
                    fS = (float) cVar.s();
                    fE = fE;
                    break;
                case 3:
                    fS2 = ((float) cVar.s()) - 0.01f;
                    fE = fE;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    fS3 = (float) cVar.s();
                    fE = fE;
                    break;
                case 5:
                    String[] strArrSplit = cVar.B().split("\\.");
                    if (!ie.l.j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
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
                    cVar.T();
                    cVar.V();
                    break;
            }
        }
        float f = fE;
        jVar.u(new Rect(0, 0, (int) (iS2 * f), (int) (iS * f)), fS, fS2, fS3, arrayList, b0Var, map, map2, ie.l.e(), m1Var, map3, arrayList2, iS2, iS);
        return jVar;
    }

    private static void b(he.c cVar, ud.j jVar, Map<String, List<ee.e>> map, Map<String, ud.a0> map2) throws IOException {
        cVar.b();
        while (cVar.l()) {
            ArrayList arrayList = new ArrayList();
            androidx.collection.b0 b0Var = new androidx.collection.b0();
            cVar.f();
            int iY = 0;
            int iY2 = 0;
            String strB = null;
            String strB2 = null;
            String strB3 = null;
            while (cVar.l()) {
                int iS = cVar.S(b);
                if (iS == 0) {
                    strB = cVar.B();
                } else if (iS == 1) {
                    cVar.b();
                    while (cVar.l()) {
                        ee.e eVarA = v.a(cVar, jVar);
                        b0Var.j(eVarA.e(), eVarA);
                        arrayList.add(eVarA);
                    }
                    cVar.i();
                } else if (iS == 2) {
                    iY = cVar.y();
                } else if (iS == 3) {
                    iY2 = cVar.y();
                } else if (iS == 4) {
                    strB2 = cVar.B();
                } else if (iS != 5) {
                    cVar.T();
                    cVar.V();
                } else {
                    strB3 = cVar.B();
                }
            }
            cVar.k();
            if (strB2 != null) {
                ud.a0 a0Var = new ud.a0(iY, iY2, strB, strB2, strB3);
                map2.put(a0Var.e(), a0Var);
            } else {
                map.put(strB, arrayList);
            }
        }
        cVar.i();
    }

    private static void c(he.c cVar, ud.j jVar, m1<be.d> m1Var) throws IOException {
        cVar.b();
        while (cVar.l()) {
            be.d dVarA = m.a(cVar, jVar);
            m1Var.m(dVarA.hashCode(), dVarA);
        }
        cVar.i();
    }

    private static void d(he.c cVar, Map<String, be.c> map) throws IOException {
        cVar.f();
        while (cVar.l()) {
            if (cVar.S(c) != 0) {
                cVar.T();
                cVar.V();
            } else {
                cVar.b();
                while (cVar.l()) {
                    be.c cVarA = n.a(cVar);
                    map.put(cVarA.b(), cVarA);
                }
                cVar.i();
            }
        }
        cVar.k();
    }

    private static void e(he.c cVar, ud.j jVar, List<ee.e> list, androidx.collection.b0<ee.e> b0Var) throws IOException {
        cVar.b();
        int i = 0;
        while (cVar.l()) {
            ee.e eVarA = v.a(cVar, jVar);
            if (eVarA.g() == ee.e.a.IMAGE) {
                i++;
            }
            list.add(eVarA);
            b0Var.j(eVarA.e(), eVarA);
            if (i > 4) {
                ie.e.c("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        cVar.i();
    }

    private static void f(he.c cVar, List<be.h> list) throws IOException {
        cVar.b();
        while (cVar.l()) {
            cVar.f();
            float fS = 0.0f;
            String strB = null;
            float fS2 = 0.0f;
            while (cVar.l()) {
                int iS = cVar.S(d);
                if (iS == 0) {
                    strB = cVar.B();
                } else if (iS == 1) {
                    fS = (float) cVar.s();
                } else if (iS != 2) {
                    cVar.T();
                    cVar.V();
                } else {
                    fS2 = (float) cVar.s();
                }
            }
            cVar.k();
            list.add(new be.h(strB, fS, fS2));
        }
        cVar.i();
    }
}
