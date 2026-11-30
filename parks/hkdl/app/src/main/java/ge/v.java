package ge;

import android.graphics.Color;
import android.graphics.Rect;
import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class v {
    private static final he.c.a a = he.c.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");
    private static final he.c.a b = he.c.a.a("d", "a");
    private static final he.c.a c = he.c.a.a("ty", "nm");

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ee.e.b.values().length];
            a = iArr;
            try {
                iArr[ee.e.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ee.e.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static ee.e a(he.c cVar, ud.j jVar) throws IOException {
        float f;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        ee.e.b bVar = ee.e.b.NONE;
        de.h hVar = de.h.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        cVar.f();
        boolean z = false;
        ee.e.b bVar2 = bVar;
        de.h hVar2 = hVar;
        float fS = 0.0f;
        float f2 = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        String strB = null;
        ce.j jVarD = null;
        ce.k kVarA = null;
        ce.b bVarF = null;
        de.a aVarB = null;
        j jVarB = null;
        long jY = 0;
        int iY = 0;
        int iY2 = 0;
        int color = 0;
        boolean zQ = false;
        long jY2 = -1;
        float fS5 = 1.0f;
        String strB2 = "UNSET";
        String strB3 = null;
        ce.n nVar = null;
        ee.e.a aVar = null;
        boolean z2 = false;
        while (cVar.l()) {
            switch (cVar.S(a)) {
                case 0:
                    strB2 = cVar.B();
                    z = false;
                    break;
                case 1:
                    jY = cVar.y();
                    z = false;
                    break;
                case 2:
                    strB = cVar.B();
                    z = false;
                    break;
                case 3:
                    f = fS5;
                    int iY3 = cVar.y();
                    aVar = ee.e.a.UNKNOWN;
                    if (iY3 < aVar.ordinal()) {
                        aVar = ee.e.a.values()[iY3];
                    }
                    fS5 = f;
                    z = false;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    jY2 = cVar.y();
                    z = false;
                    break;
                case 5:
                    iY = (int) (cVar.y() * ie.l.e());
                    z = false;
                    break;
                case 6:
                    iY2 = (int) (cVar.y() * ie.l.e());
                    z = false;
                    break;
                case 7:
                    color = Color.parseColor(cVar.B());
                    z = false;
                    break;
                case 8:
                    nVar = c.g(cVar, jVar);
                    z = false;
                    break;
                case 9:
                    f = fS5;
                    int iY4 = cVar.y();
                    if (iY4 >= ee.e.b.values().length) {
                        jVar.a("Unsupported matte type: " + iY4);
                    } else {
                        bVar2 = ee.e.b.values()[iY4];
                        int i = a.a[bVar2.ordinal()];
                        if (i == 1) {
                            jVar.a("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            jVar.a("Unsupported matte type: Luma Inverted");
                        }
                        jVar.t(1);
                    }
                    fS5 = f;
                    z = false;
                    break;
                case 10:
                    f = fS5;
                    cVar.b();
                    while (cVar.l()) {
                        arrayList.add(x.a(cVar, jVar));
                    }
                    jVar.t(arrayList.size());
                    cVar.i();
                    fS5 = f;
                    z = false;
                    break;
                case 11:
                    f = fS5;
                    cVar.b();
                    while (cVar.l()) {
                        de.c cVarA = h.a(cVar, jVar);
                        if (cVarA != null) {
                            arrayList2.add(cVarA);
                        }
                    }
                    cVar.i();
                    fS5 = f;
                    z = false;
                    break;
                case 12:
                    f = fS5;
                    cVar.f();
                    while (cVar.l()) {
                        int iS = cVar.S(b);
                        if (iS == 0) {
                            jVarD = d.d(cVar, jVar);
                        } else if (iS != 1) {
                            cVar.T();
                            cVar.V();
                        } else {
                            cVar.b();
                            if (cVar.l()) {
                                kVarA = b.a(cVar, jVar);
                            }
                            while (cVar.l()) {
                                cVar.V();
                            }
                            cVar.i();
                        }
                    }
                    cVar.k();
                    fS5 = f;
                    z = false;
                    break;
                case 13:
                    f = fS5;
                    cVar.b();
                    ArrayList arrayList3 = new ArrayList();
                    while (cVar.l()) {
                        cVar.f();
                        while (cVar.l()) {
                            int iS2 = cVar.S(c);
                            if (iS2 == 0) {
                                int iY5 = cVar.y();
                                if (iY5 == 29) {
                                    aVarB = e.b(cVar, jVar);
                                } else if (iY5 == 25) {
                                    jVarB = new k().b(cVar, jVar);
                                }
                            } else if (iS2 != 1) {
                                cVar.T();
                                cVar.V();
                            } else {
                                arrayList3.add(cVar.B());
                            }
                        }
                        cVar.k();
                    }
                    cVar.i();
                    jVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fS5 = f;
                    z = false;
                    break;
                case 14:
                    fS5 = (float) cVar.s();
                    z = false;
                    break;
                case Constants.API_VERSION /* 15 */:
                    fS4 = (float) cVar.s();
                    z = false;
                    break;
                case 16:
                    f = fS5;
                    fS2 = (float) (cVar.s() * ((double) ie.l.e()));
                    fS5 = f;
                    z = false;
                    break;
                case 17:
                    f = fS5;
                    fS3 = (float) (cVar.s() * ((double) ie.l.e()));
                    fS5 = f;
                    z = false;
                    break;
                case 18:
                    fS = (float) cVar.s();
                    break;
                case 19:
                    f2 = (float) cVar.s();
                    break;
                case 20:
                    bVarF = d.f(cVar, jVar, z);
                    break;
                case 21:
                    strB3 = cVar.B();
                    break;
                case 22:
                    zQ = cVar.q();
                    break;
                case 23:
                    z2 = cVar.y() != 1 ? z : true;
                    break;
                case 24:
                    int iY6 = cVar.y();
                    if (iY6 < de.h.values().length) {
                        hVar2 = de.h.values()[iY6];
                    } else {
                        jVar.a("Unsupported Blend Mode: " + iY6);
                        hVar2 = de.h.NORMAL;
                    }
                    break;
                default:
                    cVar.T();
                    cVar.V();
                    f = fS5;
                    fS5 = f;
                    z = false;
                    break;
            }
        }
        float f3 = fS5;
        cVar.k();
        ArrayList arrayList4 = new ArrayList();
        if (fS > 0.0f) {
            arrayList4.add(new je.a(jVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fS)));
        }
        if (f2 <= 0.0f) {
            f2 = jVar.f();
        }
        arrayList4.add(new je.a(jVar, fValueOf2, fValueOf2, null, fS, Float.valueOf(f2)));
        arrayList4.add(new je.a(jVar, fValueOf, fValueOf, null, f2, Float.valueOf(Float.MAX_VALUE)));
        if (strB2.endsWith(".ai") || "ai".equals(strB3)) {
            jVar.a("Convert your Illustrator layers to shape layers.");
        }
        if (z2 != 0) {
            if (nVar == null) {
                nVar = new ce.n();
            }
            nVar.m(z2);
        }
        return new ee.e(arrayList2, jVar, strB2, jY, aVar, jY2, strB, arrayList, nVar, iY, iY2, color, f3, fS4, fS2, fS3, jVarD, kVarA, arrayList4, bVar2, bVarF, zQ, aVarB, jVarB, hVar2);
    }

    public static ee.e b(ud.j jVar) {
        Rect rectB = jVar.b();
        List list = Collections.EMPTY_LIST;
        return new ee.e(list, jVar, "__container", -1L, ee.e.a.PRE_COMP, -1L, null, list, new ce.n(), 0, 0, 0, 0.0f, 0.0f, rectB.width(), rectB.height(), null, null, list, ee.e.b.NONE, null, false, null, null, de.h.NORMAL);
    }
}
