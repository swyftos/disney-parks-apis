package p120y2;

import A2.h;
import android.graphics.Color;
import android.graphics.Rect;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p101u2.b;
import p101u2.j;
import p101u2.k;
import p101u2.l;
import p110w2.d;
import p123z0.e;
import p125z2.c;

/* JADX INFO: compiled from: LayerParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f21716a = c.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f21717b = c.a.a("d", "a");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f21718c = c.a.a("nm");

    /* JADX INFO: compiled from: LayerParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21719a;

        static {
            int[] iArr = new int[d.b.values().length];
            f21719a = iArr;
            try {
                iArr[d.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21719a[d.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static d a(p072o2.d dVar) {
        Rect rectB = dVar.b();
        List list = Collections.EMPTY_LIST;
        return new d(list, dVar, "__container", -1L, d.a.PRE_COMP, -1L, null, list, new l(), 0, 0, 0, 0.0f, 0.0f, rectB.width(), rectB.height(), null, null, list, d.b.NONE, null, false);
    }

    public static d b(c cVar, p072o2.d dVar) throws IOException {
        d.b bVar = d.b.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        cVar.h();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        l lVarG = null;
        j jVarD = null;
        k kVarA = null;
        b bVarF = null;
        long jP = 0;
        int iP = 0;
        int iP2 = 0;
        int iP3 = 0;
        boolean zG = false;
        float fO = 1.0f;
        long jP2 = -1;
        float fO2 = 0.0f;
        float f5 = 0.0f;
        float fO3 = 0.0f;
        d.b bVar2 = bVar;
        String strR = "UNSET";
        String strR2 = null;
        d.a aVar = null;
        String strR3 = null;
        int iP4 = 0;
        int color = 0;
        while (cVar.E()) {
            switch (cVar.Z(f21716a)) {
                case 0:
                    strR = cVar.R();
                    break;
                case 1:
                    jP = cVar.P();
                    break;
                case 2:
                    strR3 = cVar.R();
                    break;
                case 3:
                    int iP5 = cVar.P();
                    aVar = d.a.UNKNOWN;
                    if (iP5 < aVar.ordinal()) {
                        aVar = d.a.values()[iP5];
                    }
                    break;
                case 4:
                    jP2 = cVar.P();
                    break;
                case 5:
                    iP = (int) (cVar.P() * h.e());
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    iP4 = (int) (cVar.P() * h.e());
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    color = Color.parseColor(cVar.R());
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    lVarG = C1467c.g(cVar, dVar);
                    break;
                case 9:
                    int iP6 = cVar.P();
                    if (iP6 < d.b.values().length) {
                        bVar2 = d.b.values()[iP6];
                        int i5 = a.f21719a[bVar2.ordinal()];
                        if (i5 == 1) {
                            dVar.a("Unsupported matte type: Luma");
                        } else if (i5 == 2) {
                            dVar.a("Unsupported matte type: Luma Inverted");
                        }
                        dVar.r(1);
                    } else {
                        dVar.a("Unsupported matte type: " + iP6);
                    }
                    break;
                case 10:
                    cVar.c();
                    while (cVar.E()) {
                        arrayList.add(u.a(cVar, dVar));
                    }
                    dVar.r(arrayList.size());
                    cVar.i();
                    break;
                case 11:
                    cVar.c();
                    while (cVar.E()) {
                        p106v2.b bVarA = C1471g.a(cVar, dVar);
                        if (bVarA != null) {
                            arrayList2.add(bVarA);
                        }
                    }
                    cVar.i();
                    break;
                case 12:
                    cVar.h();
                    while (cVar.E()) {
                        int iZ = cVar.Z(f21717b);
                        if (iZ == 0) {
                            jVarD = C1468d.d(cVar, dVar);
                        } else if (iZ != 1) {
                            cVar.b0();
                            cVar.j0();
                        } else {
                            cVar.c();
                            if (cVar.E()) {
                                kVarA = C1466b.a(cVar, dVar);
                            }
                            while (cVar.E()) {
                                cVar.j0();
                            }
                            cVar.i();
                        }
                    }
                    cVar.k();
                    break;
                case 13:
                    cVar.c();
                    ArrayList arrayList3 = new ArrayList();
                    while (cVar.E()) {
                        cVar.h();
                        while (cVar.E()) {
                            if (cVar.Z(f21718c) != 0) {
                                cVar.b0();
                                cVar.j0();
                            } else {
                                arrayList3.add(cVar.R());
                            }
                        }
                        cVar.k();
                    }
                    cVar.i();
                    dVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    break;
                case 14:
                    fO = (float) cVar.O();
                    break;
                case 15:
                    fO3 = (float) cVar.O();
                    break;
                case 16:
                    iP2 = (int) (cVar.P() * h.e());
                    break;
                case 17:
                    iP3 = (int) (cVar.P() * h.e());
                    break;
                case 18:
                    fO2 = (float) cVar.O();
                    break;
                case 19:
                    f5 = (float) cVar.O();
                    break;
                case 20:
                    bVarF = C1468d.f(cVar, dVar, false);
                    break;
                case 21:
                    strR2 = cVar.R();
                    break;
                case 22:
                    zG = cVar.G();
                    break;
                default:
                    cVar.b0();
                    cVar.j0();
                    break;
            }
        }
        cVar.k();
        ArrayList arrayList4 = new ArrayList();
        if (fO2 > 0.0f) {
            arrayList4.add(new B2.a(dVar, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(fO2)));
        }
        if (f5 <= 0.0f) {
            f5 = dVar.f();
        }
        arrayList4.add(new B2.a(dVar, fValueOf, fValueOf, null, fO2, Float.valueOf(f5)));
        arrayList4.add(new B2.a(dVar, fValueOf2, fValueOf2, null, f5, Float.valueOf(Float.MAX_VALUE)));
        if (strR.endsWith(".ai") || "ai".equals(strR2)) {
            dVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new d(arrayList2, dVar, strR, jP, aVar, jP2, strR3, arrayList, lVarG, iP, iP4, color, fO, fO3, iP2, iP3, jVarD, kVarA, arrayList4, bVar2, bVarF, zG);
    }
}
