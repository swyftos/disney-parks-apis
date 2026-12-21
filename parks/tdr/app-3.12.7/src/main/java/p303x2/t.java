package p303x2;

import S.l;
import android.graphics.Rect;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p173n2.d;
import p173n2.f;
import p314y0.e;
import p316y2.c;
import p329z2.h;

/* JADX INFO: compiled from: LottieCompositionMoshiParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f60364a = c.a.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static c.a f60365b = c.a.a("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f60366c = c.a.a("list");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c.a f60367d = c.a.a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    public static d a(c cVar) throws IOException {
        cVar = cVar;
        float fE = h.e();
        S.h<p277v2.d> hVar = new S.h<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        l<p238s2.d> lVar = new l<>();
        d dVar = new d();
        cVar.h();
        float fI = 0.0f;
        float fI2 = 0.0f;
        float fI3 = 0.0f;
        int iK = 0;
        int iK2 = 0;
        while (cVar.D()) {
            switch (cVar.X(f60364a)) {
                case 0:
                    iK = cVar.K();
                    break;
                case 1:
                    iK2 = cVar.K();
                    break;
                case 2:
                    fI = (float) cVar.I();
                    fE = fE;
                    break;
                case 3:
                    fI2 = ((float) cVar.I()) - 0.01f;
                    fE = fE;
                    break;
                case 4:
                    fI3 = (float) cVar.I();
                    fE = fE;
                    break;
                case 5:
                    String[] strArrSplit = cVar.S().split("\\.");
                    if (!h.j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        dVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    e(cVar, dVar, arrayList, hVar);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    b(cVar, dVar, map, map2);
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    d(cVar, map3);
                    break;
                case 9:
                    c(cVar, dVar, lVar);
                    break;
                case 10:
                    f(cVar, dVar, arrayList2);
                    break;
                default:
                    cVar.b0();
                    cVar.c0();
                    break;
            }
        }
        float f10 = fE;
        dVar.s(new Rect(0, 0, (int) (iK * f10), (int) (iK2 * f10)), fI, fI2, fI3, arrayList, hVar, map, map2, lVar, map3, arrayList2);
        return dVar;
    }

    private static void b(c cVar, d dVar, Map<String, List<p277v2.d>> map, Map<String, f> map2) throws IOException {
        cVar.c();
        while (cVar.D()) {
            ArrayList arrayList = new ArrayList();
            S.h hVar = new S.h();
            cVar.h();
            int iK = 0;
            int iK2 = 0;
            String strS = null;
            String strS2 = null;
            String strS3 = null;
            while (cVar.D()) {
                int iX = cVar.X(f60365b);
                if (iX == 0) {
                    strS = cVar.S();
                } else if (iX == 1) {
                    cVar.c();
                    while (cVar.D()) {
                        p277v2.d dVarB = s.b(cVar, dVar);
                        hVar.l(dVarB.b(), dVarB);
                        arrayList.add(dVarB);
                    }
                    cVar.i();
                } else if (iX == 2) {
                    iK = cVar.K();
                } else if (iX == 3) {
                    iK2 = cVar.K();
                } else if (iX == 4) {
                    strS2 = cVar.S();
                } else if (iX != 5) {
                    cVar.b0();
                    cVar.c0();
                } else {
                    strS3 = cVar.S();
                }
            }
            cVar.k();
            if (strS2 != null) {
                f fVar = new f(iK, iK2, strS, strS2, strS3);
                map2.put(fVar.d(), fVar);
            } else {
                map.put(strS, arrayList);
            }
        }
        cVar.i();
    }

    private static void c(c cVar, d dVar, l<p238s2.d> lVar) throws IOException {
        cVar.c();
        while (cVar.D()) {
            p238s2.d dVarA = C5687j.a(cVar, dVar);
            lVar.o(dVarA.hashCode(), dVarA);
        }
        cVar.i();
    }

    private static void d(c cVar, Map<String, p238s2.c> map) throws IOException {
        cVar.h();
        while (cVar.D()) {
            if (cVar.X(f60366c) != 0) {
                cVar.b0();
                cVar.c0();
            } else {
                cVar.c();
                while (cVar.D()) {
                    p238s2.c cVarA = k.a(cVar);
                    map.put(cVarA.b(), cVarA);
                }
                cVar.i();
            }
        }
        cVar.k();
    }

    private static void e(c cVar, d dVar, List<p277v2.d> list, S.h<p277v2.d> hVar) throws IOException {
        cVar.c();
        int i10 = 0;
        while (cVar.D()) {
            p277v2.d dVarB = s.b(cVar, dVar);
            if (dVarB.d() == v2.d.a.IMAGE) {
                i10++;
            }
            list.add(dVarB);
            hVar.l(dVarB.b(), dVarB);
            if (i10 > 4) {
                p329z2.d.c("You have " + i10 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        cVar.i();
    }

    private static void f(c cVar, d dVar, List<p238s2.h> list) throws IOException {
        cVar.c();
        while (cVar.D()) {
            cVar.h();
            float fI = 0.0f;
            String strS = null;
            float fI2 = 0.0f;
            while (cVar.D()) {
                int iX = cVar.X(f60367d);
                if (iX == 0) {
                    strS = cVar.S();
                } else if (iX == 1) {
                    fI = (float) cVar.I();
                } else if (iX != 2) {
                    cVar.b0();
                    cVar.c0();
                } else {
                    fI2 = (float) cVar.I();
                }
            }
            cVar.k();
            list.add(new p238s2.h(strS, fI, fI2));
        }
        cVar.i();
    }
}
