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

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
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
        float fH = 0.0f;
        float f2 = 0.0f;
        float fH2 = 0.0f;
        float fH3 = 0.0f;
        float fH4 = 0.0f;
        String strP = null;
        je.j jVarD = null;
        je.k kVarA = null;
        je.b bVarF = null;
        ke.a aVarB = null;
        j jVarB = null;
        long jK = 0;
        int iK = 0;
        int iK2 = 0;
        int color = 0;
        boolean zD = false;
        long jK2 = -1;
        float fH5 = 1.0f;
        String strP2 = "UNSET";
        String strP3 = null;
        je.n nVar = null;
        le.e.a aVar = null;
        boolean z2 = false;
        while (cVar.w()) {
            switch (cVar.Y(a)) {
                case Apptentive.PUSH_PROVIDER_APPTENTIVE /* 0 */:
                    strP2 = cVar.P();
                    z = false;
                    break;
                case 1:
                    jK = cVar.K();
                    z = false;
                    break;
                case 2:
                    strP = cVar.P();
                    z = false;
                    break;
                case 3:
                    f = fH5;
                    int iK3 = cVar.K();
                    aVar = le.e.a.UNKNOWN;
                    if (iK3 < aVar.ordinal()) {
                        aVar = le.e.a.values()[iK3];
                    }
                    fH5 = f;
                    z = false;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    jK2 = cVar.K();
                    z = false;
                    break;
                case 5:
                    iK = (int) (cVar.K() * pe.l.e());
                    z = false;
                    break;
                case 6:
                    iK2 = (int) (cVar.K() * pe.l.e());
                    z = false;
                    break;
                case 7:
                    color = Color.parseColor(cVar.P());
                    z = false;
                    break;
                case 8:
                    nVar = c.g(cVar, jVar);
                    z = false;
                    break;
                case 9:
                    f = fH5;
                    int iK4 = cVar.K();
                    if (iK4 >= le.e.b.values().length) {
                        jVar.a("Unsupported matte type: " + iK4);
                    } else {
                        bVar2 = le.e.b.values()[iK4];
                        int i = a.a[bVar2.ordinal()];
                        if (i == 1) {
                            jVar.a("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            jVar.a("Unsupported matte type: Luma Inverted");
                        }
                        jVar.t(1);
                    }
                    fH5 = f;
                    z = false;
                    break;
                case 10:
                    f = fH5;
                    cVar.b();
                    while (cVar.w()) {
                        arrayList.add(x.a(cVar, jVar));
                    }
                    jVar.t(arrayList.size());
                    cVar.q();
                    fH5 = f;
                    z = false;
                    break;
                case 11:
                    f = fH5;
                    cVar.b();
                    while (cVar.w()) {
                        ke.c cVarA = h.a(cVar, jVar);
                        if (cVarA != null) {
                            arrayList2.add(cVarA);
                        }
                    }
                    cVar.q();
                    fH5 = f;
                    z = false;
                    break;
                case 12:
                    f = fH5;
                    cVar.n();
                    while (cVar.w()) {
                        int iY = cVar.Y(b);
                        if (iY == 0) {
                            jVarD = d.d(cVar, jVar);
                        } else if (iY != 1) {
                            cVar.b0();
                            cVar.c0();
                        } else {
                            cVar.b();
                            if (cVar.w()) {
                                kVarA = b.a(cVar, jVar);
                            }
                            while (cVar.w()) {
                                cVar.c0();
                            }
                            cVar.q();
                        }
                    }
                    cVar.u();
                    fH5 = f;
                    z = false;
                    break;
                case 13:
                    f = fH5;
                    cVar.b();
                    ArrayList arrayList3 = new ArrayList();
                    while (cVar.w()) {
                        cVar.n();
                        while (cVar.w()) {
                            int iY2 = cVar.Y(c);
                            if (iY2 == 0) {
                                int iK5 = cVar.K();
                                if (iK5 == 29) {
                                    aVarB = e.b(cVar, jVar);
                                } else if (iK5 == 25) {
                                    jVarB = new k().b(cVar, jVar);
                                }
                            } else if (iY2 != 1) {
                                cVar.b0();
                                cVar.c0();
                            } else {
                                arrayList3.add(cVar.P());
                            }
                        }
                        cVar.u();
                    }
                    cVar.q();
                    jVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fH5 = f;
                    z = false;
                    break;
                case 14:
                    fH5 = (float) cVar.H();
                    z = false;
                    break;
                case Constants.API_VERSION /* 15 */:
                    fH4 = (float) cVar.H();
                    z = false;
                    break;
                case 16:
                    f = fH5;
                    fH2 = (float) (cVar.H() * ((double) pe.l.e()));
                    fH5 = f;
                    z = false;
                    break;
                case 17:
                    f = fH5;
                    fH3 = (float) (cVar.H() * ((double) pe.l.e()));
                    fH5 = f;
                    z = false;
                    break;
                case 18:
                    fH = (float) cVar.H();
                    break;
                case 19:
                    f2 = (float) cVar.H();
                    break;
                case 20:
                    bVarF = d.f(cVar, jVar, z);
                    break;
                case 21:
                    strP3 = cVar.P();
                    break;
                case 22:
                    zD = cVar.D();
                    break;
                case 23:
                    z2 = cVar.K() != 1 ? z : true;
                    break;
                case 24:
                    int iK6 = cVar.K();
                    if (iK6 < ke.h.values().length) {
                        hVar2 = ke.h.values()[iK6];
                    } else {
                        jVar.a("Unsupported Blend Mode: " + iK6);
                        hVar2 = ke.h.NORMAL;
                    }
                    break;
                default:
                    cVar.b0();
                    cVar.c0();
                    f = fH5;
                    fH5 = f;
                    z = false;
                    break;
            }
        }
        float f3 = fH5;
        cVar.u();
        ArrayList arrayList4 = new ArrayList();
        if (fH > 0.0f) {
            arrayList4.add(new qe.a(jVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fH)));
        }
        if (f2 <= 0.0f) {
            f2 = jVar.f();
        }
        arrayList4.add(new qe.a(jVar, fValueOf2, fValueOf2, null, fH, Float.valueOf(f2)));
        arrayList4.add(new qe.a(jVar, fValueOf, fValueOf, null, f2, Float.valueOf(Float.MAX_VALUE)));
        if (strP2.endsWith(".ai") || "ai".equals(strP3)) {
            jVar.a("Convert your Illustrator layers to shape layers.");
        }
        if (z2 != 0) {
            if (nVar == null) {
                nVar = new je.n();
            }
            nVar.m(z2);
        }
        return new le.e(arrayList2, jVar, strP2, jK, aVar, jK2, strP, arrayList, nVar, iK, iK2, color, f3, fH4, fH2, fH3, jVarD, kVarA, arrayList4, bVar2, bVarF, zD, aVarB, jVarB, hVar2);
    }
}
