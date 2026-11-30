package ne;

import android.graphics.Color;
import android.graphics.Rect;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class v {
    private static final oe.c.a a = oe.c.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");
    private static final oe.c.a b = oe.c.a.a("d", "a");
    private static final oe.c.a c = oe.c.a.a("ty", "nm");

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[le.e.b.values().length];
            a = iArr;
            try {
                iArr[le.e.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[le.e.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static le.e a(be.j jVar) {
        Rect rectB = jVar.b();
        List list = Collections.EMPTY_LIST;
        return new le.e(list, jVar, "__container", -1L, le.e.a.PRE_COMP, -1L, null, list, new je.n(), 0, 0, 0, 0.0f, 0.0f, rectB.width(), rectB.height(), null, null, list, le.e.b.NONE, null, false, null, null, ke.h.NORMAL);
    }

    public static le.e b(oe.c cVar, be.j jVar) throws IOException {
        float f;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        le.e.b bVar = le.e.b.NONE;
        ke.h hVar = ke.h.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        cVar.n();
        boolean z = false;
        le.e.b bVar2 = bVar;
        ke.h hVar2 = hVar;
        float fK = 0.0f;
        float f2 = 0.0f;
        float fK2 = 0.0f;
        float fK3 = 0.0f;
        float fK4 = 0.0f;
        String strU = null;
        je.j jVarD = null;
        je.k kVarA = null;
        je.b bVarF = null;
        ke.a aVarB = null;
        j jVarB = null;
        long jM = 0;
        int iM = 0;
        int iM2 = 0;
        int color = 0;
        boolean zH = false;
        long jM2 = -1;
        float fK5 = 1.0f;
        String strU2 = "UNSET";
        String strU3 = null;
        je.n nVar = null;
        le.e.a aVar = null;
        boolean z2 = false;
        while (cVar.F()) {
            switch (cVar.d0(a)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    strU2 = cVar.U();
                    z = false;
                    break;
                case 1:
                    jM = cVar.M();
                    z = false;
                    break;
                case 2:
                    strU = cVar.U();
                    z = false;
                    break;
                case 3:
                    f = fK5;
                    int iM3 = cVar.M();
                    aVar = le.e.a.UNKNOWN;
                    if (iM3 < aVar.ordinal()) {
                        aVar = le.e.a.values()[iM3];
                    }
                    fK5 = f;
                    z = false;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    jM2 = cVar.M();
                    z = false;
                    break;
                case 5:
                    iM = (int) (cVar.M() * pe.l.e());
                    z = false;
                    break;
                case 6:
                    iM2 = (int) (cVar.M() * pe.l.e());
                    z = false;
                    break;
                case 7:
                    color = Color.parseColor(cVar.U());
                    z = false;
                    break;
                case 8:
                    nVar = c.g(cVar, jVar);
                    z = false;
                    break;
                case 9:
                    f = fK5;
                    int iM4 = cVar.M();
                    if (iM4 >= le.e.b.values().length) {
                        jVar.a("Unsupported matte type: " + iM4);
                    } else {
                        bVar2 = le.e.b.values()[iM4];
                        int i = a.a[bVar2.ordinal()];
                        if (i == 1) {
                            jVar.a("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            jVar.a("Unsupported matte type: Luma Inverted");
                        }
                        jVar.t(1);
                    }
                    fK5 = f;
                    z = false;
                    break;
                case 10:
                    f = fK5;
                    cVar.b();
                    while (cVar.F()) {
                        arrayList.add(x.a(cVar, jVar));
                    }
                    jVar.t(arrayList.size());
                    cVar.q();
                    fK5 = f;
                    z = false;
                    break;
                case 11:
                    f = fK5;
                    cVar.b();
                    while (cVar.F()) {
                        ke.c cVarA = h.a(cVar, jVar);
                        if (cVarA != null) {
                            arrayList2.add(cVarA);
                        }
                    }
                    cVar.q();
                    fK5 = f;
                    z = false;
                    break;
                case 12:
                    f = fK5;
                    cVar.n();
                    while (cVar.F()) {
                        int iD0 = cVar.d0(b);
                        if (iD0 == 0) {
                            jVarD = d.d(cVar, jVar);
                        } else if (iD0 != 1) {
                            cVar.i0();
                            cVar.j0();
                        } else {
                            cVar.b();
                            if (cVar.F()) {
                                kVarA = b.a(cVar, jVar);
                            }
                            while (cVar.F()) {
                                cVar.j0();
                            }
                            cVar.q();
                        }
                    }
                    cVar.E();
                    fK5 = f;
                    z = false;
                    break;
                case 13:
                    f = fK5;
                    cVar.b();
                    ArrayList arrayList3 = new ArrayList();
                    while (cVar.F()) {
                        cVar.n();
                        while (cVar.F()) {
                            int iD1 = cVar.d0(c);
                            if (iD1 == 0) {
                                int iM5 = cVar.M();
                                if (iM5 == 29) {
                                    aVarB = e.b(cVar, jVar);
                                } else if (iM5 == 25) {
                                    jVarB = new k().b(cVar, jVar);
                                }
                            } else if (iD1 != 1) {
                                cVar.i0();
                                cVar.j0();
                            } else {
                                arrayList3.add(cVar.U());
                            }
                        }
                        cVar.E();
                    }
                    cVar.q();
                    jVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fK5 = f;
                    z = false;
                    break;
                case 14:
                    fK5 = (float) cVar.K();
                    z = false;
                    break;
                case Constants.API_VERSION /* 15 */:
                    fK4 = (float) cVar.K();
                    z = false;
                    break;
                case 16:
                    f = fK5;
                    fK2 = (float) (cVar.K() * ((double) pe.l.e()));
                    fK5 = f;
                    z = false;
                    break;
                case 17:
                    f = fK5;
                    fK3 = (float) (cVar.K() * ((double) pe.l.e()));
                    fK5 = f;
                    z = false;
                    break;
                case 18:
                    fK = (float) cVar.K();
                    break;
                case 19:
                    f2 = (float) cVar.K();
                    break;
                case 20:
                    bVarF = d.f(cVar, jVar, z);
                    break;
                case 21:
                    strU3 = cVar.U();
                    break;
                case 22:
                    zH = cVar.H();
                    break;
                case 23:
                    z2 = cVar.M() != 1 ? z : true;
                    break;
                case 24:
                    int iM6 = cVar.M();
                    if (iM6 < ke.h.values().length) {
                        hVar2 = ke.h.values()[iM6];
                    } else {
                        jVar.a("Unsupported Blend Mode: " + iM6);
                        hVar2 = ke.h.NORMAL;
                    }
                    break;
                default:
                    cVar.i0();
                    cVar.j0();
                    f = fK5;
                    fK5 = f;
                    z = false;
                    break;
            }
        }
        float f3 = fK5;
        cVar.E();
        ArrayList arrayList4 = new ArrayList();
        if (fK > 0.0f) {
            arrayList4.add(new qe.a(jVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fK)));
        }
        if (f2 <= 0.0f) {
            f2 = jVar.f();
        }
        arrayList4.add(new qe.a(jVar, fValueOf2, fValueOf2, null, fK, Float.valueOf(f2)));
        arrayList4.add(new qe.a(jVar, fValueOf, fValueOf, null, f2, Float.valueOf(Float.MAX_VALUE)));
        if (strU2.endsWith(".ai") || "ai".equals(strU3)) {
            jVar.a("Convert your Illustrator layers to shape layers.");
        }
        if (z2 != 0) {
            if (nVar == null) {
                nVar = new je.n();
            }
            nVar.m(z2);
        }
        return new le.e(arrayList2, jVar, strU2, jM, aVar, jM2, strU, arrayList, nVar, iM, iM2, color, f3, fK4, fK2, fK3, jVarD, kVarA, arrayList4, bVar2, bVarF, zH, aVarB, jVarB, hVar2);
    }
}
