package p303x2;

import android.graphics.Color;
import android.graphics.Rect;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p251t2.b;
import p251t2.j;
import p251t2.k;
import p251t2.l;
import p277v2.d;
import p314y0.e;
import p316y2.c;
import p329z2.h;

/* JADX INFO: compiled from: LayerParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f60360a = c.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f60361b = c.a.a("d", "a");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f60362c = c.a.a("nm");

    /* JADX INFO: compiled from: LayerParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f60363a;

        static {
            int[] iArr = new int[d.b.values().length];
            f60363a = iArr;
            try {
                iArr[d.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f60363a[d.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static d a(p173n2.d dVar) {
        Rect rectB = dVar.b();
        List list = Collections.EMPTY_LIST;
        return new d(list, dVar, "__container", -1L, d.a.PRE_COMP, -1L, null, list, new l(), 0, 0, 0, 0.0f, 0.0f, rectB.width(), rectB.height(), null, null, list, d.b.NONE, null, false);
    }

    public static d b(c cVar, p173n2.d dVar) throws IOException {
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
        long jK = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        boolean zH = false;
        float fI = 1.0f;
        long jK2 = -1;
        float fI2 = 0.0f;
        float f10 = 0.0f;
        float fI3 = 0.0f;
        d.b bVar2 = bVar;
        String strS = "UNSET";
        String strS2 = null;
        d.a aVar = null;
        String strS3 = null;
        int iK4 = 0;
        int color = 0;
        while (cVar.D()) {
            switch (cVar.X(f60360a)) {
                case 0:
                    strS = cVar.S();
                    break;
                case 1:
                    jK = cVar.K();
                    break;
                case 2:
                    strS3 = cVar.S();
                    break;
                case 3:
                    int iK5 = cVar.K();
                    aVar = d.a.UNKNOWN;
                    if (iK5 < aVar.ordinal()) {
                        aVar = d.a.values()[iK5];
                    }
                    break;
                case 4:
                    jK2 = cVar.K();
                    break;
                case 5:
                    iK = (int) (cVar.K() * h.e());
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    iK4 = (int) (cVar.K() * h.e());
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    color = Color.parseColor(cVar.S());
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    lVarG = C5680c.g(cVar, dVar);
                    break;
                case 9:
                    int iK6 = cVar.K();
                    if (iK6 < d.b.values().length) {
                        bVar2 = d.b.values()[iK6];
                        int i10 = a.f60363a[bVar2.ordinal()];
                        if (i10 == 1) {
                            dVar.a("Unsupported matte type: Luma");
                        } else if (i10 == 2) {
                            dVar.a("Unsupported matte type: Luma Inverted");
                        }
                        dVar.r(1);
                    } else {
                        dVar.a("Unsupported matte type: " + iK6);
                    }
                    break;
                case 10:
                    cVar.c();
                    while (cVar.D()) {
                        arrayList.add(u.a(cVar, dVar));
                    }
                    dVar.r(arrayList.size());
                    cVar.i();
                    break;
                case 11:
                    cVar.c();
                    while (cVar.D()) {
                        p264u2.b bVarA = C5684g.a(cVar, dVar);
                        if (bVarA != null) {
                            arrayList2.add(bVarA);
                        }
                    }
                    cVar.i();
                    break;
                case 12:
                    cVar.h();
                    while (cVar.D()) {
                        int iX = cVar.X(f60361b);
                        if (iX == 0) {
                            jVarD = C5681d.d(cVar, dVar);
                        } else if (iX != 1) {
                            cVar.b0();
                            cVar.c0();
                        } else {
                            cVar.c();
                            if (cVar.D()) {
                                kVarA = C5679b.a(cVar, dVar);
                            }
                            while (cVar.D()) {
                                cVar.c0();
                            }
                            cVar.i();
                        }
                    }
                    cVar.k();
                    break;
                case 13:
                    cVar.c();
                    ArrayList arrayList3 = new ArrayList();
                    while (cVar.D()) {
                        cVar.h();
                        while (cVar.D()) {
                            if (cVar.X(f60362c) != 0) {
                                cVar.b0();
                                cVar.c0();
                            } else {
                                arrayList3.add(cVar.S());
                            }
                        }
                        cVar.k();
                    }
                    cVar.i();
                    dVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    break;
                case 14:
                    fI = (float) cVar.I();
                    break;
                case 15:
                    fI3 = (float) cVar.I();
                    break;
                case 16:
                    iK2 = (int) (cVar.K() * h.e());
                    break;
                case 17:
                    iK3 = (int) (cVar.K() * h.e());
                    break;
                case 18:
                    fI2 = (float) cVar.I();
                    break;
                case 19:
                    f10 = (float) cVar.I();
                    break;
                case 20:
                    bVarF = C5681d.f(cVar, dVar, false);
                    break;
                case 21:
                    strS2 = cVar.S();
                    break;
                case 22:
                    zH = cVar.H();
                    break;
                default:
                    cVar.b0();
                    cVar.c0();
                    break;
            }
        }
        cVar.k();
        ArrayList arrayList4 = new ArrayList();
        if (fI2 > 0.0f) {
            arrayList4.add(new A2.a(dVar, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(fI2)));
        }
        if (f10 <= 0.0f) {
            f10 = dVar.f();
        }
        arrayList4.add(new A2.a(dVar, fValueOf, fValueOf, null, fI2, Float.valueOf(f10)));
        arrayList4.add(new A2.a(dVar, fValueOf2, fValueOf2, null, f10, Float.valueOf(Float.MAX_VALUE)));
        if (strS.endsWith(".ai") || "ai".equals(strS2)) {
            dVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new d(arrayList2, dVar, strS, jK, aVar, jK2, strS3, arrayList, lVarG, iK, iK4, color, fI, fI3, iK2, iK3, jVarD, kVarA, arrayList4, bVar2, bVarF, zH);
    }
}
