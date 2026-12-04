package p120y2;

import A2.h;
import S.l;
import android.graphics.Rect;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p072o2.d;
import p072o2.f;
import p123z0.e;
import p125z2.c;

/* JADX INFO: compiled from: LottieCompositionMoshiParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f21720a = c.a.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static c.a f21721b = c.a.a("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f21722c = c.a.a("list");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c.a f21723d = c.a.a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    public static d a(c cVar) throws IOException {
        cVar = cVar;
        float fE = h.e();
        S.h<p110w2.d> hVar = new S.h<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        l<p097t2.d> lVar = new l<>();
        d dVar = new d();
        cVar.h();
        float fO = 0.0f;
        float fO2 = 0.0f;
        float fO3 = 0.0f;
        int iP = 0;
        int iP2 = 0;
        while (cVar.E()) {
            switch (cVar.Z(f21720a)) {
                case 0:
                    iP = cVar.P();
                    break;
                case 1:
                    iP2 = cVar.P();
                    break;
                case 2:
                    fO = (float) cVar.O();
                    fE = fE;
                    break;
                case 3:
                    fO2 = ((float) cVar.O()) - 0.01f;
                    fE = fE;
                    break;
                case 4:
                    fO3 = (float) cVar.O();
                    fE = fE;
                    break;
                case 5:
                    String[] strArrSplit = cVar.R().split("\\.");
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
                    cVar.j0();
                    break;
            }
        }
        float f5 = fE;
        dVar.s(new Rect(0, 0, (int) (iP * f5), (int) (iP2 * f5)), fO, fO2, fO3, arrayList, hVar, map, map2, lVar, map3, arrayList2);
        return dVar;
    }

    private static void b(c cVar, d dVar, Map<String, List<p110w2.d>> map, Map<String, f> map2) throws IOException {
        cVar.c();
        while (cVar.E()) {
            ArrayList arrayList = new ArrayList();
            S.h hVar = new S.h();
            cVar.h();
            int iP = 0;
            int iP2 = 0;
            String strR = null;
            String strR2 = null;
            String strR3 = null;
            while (cVar.E()) {
                int iZ = cVar.Z(f21721b);
                if (iZ == 0) {
                    strR = cVar.R();
                } else if (iZ == 1) {
                    cVar.c();
                    while (cVar.E()) {
                        p110w2.d dVarB = s.b(cVar, dVar);
                        hVar.l(dVarB.b(), dVarB);
                        arrayList.add(dVarB);
                    }
                    cVar.i();
                } else if (iZ == 2) {
                    iP = cVar.P();
                } else if (iZ == 3) {
                    iP2 = cVar.P();
                } else if (iZ == 4) {
                    strR2 = cVar.R();
                } else if (iZ != 5) {
                    cVar.b0();
                    cVar.j0();
                } else {
                    strR3 = cVar.R();
                }
            }
            cVar.k();
            if (strR2 != null) {
                f fVar = new f(iP, iP2, strR, strR2, strR3);
                map2.put(fVar.d(), fVar);
            } else {
                map.put(strR, arrayList);
            }
        }
        cVar.i();
    }

    private static void c(c cVar, d dVar, l<p097t2.d> lVar) throws IOException {
        cVar.c();
        while (cVar.E()) {
            p097t2.d dVarA = C1474j.a(cVar, dVar);
            lVar.o(dVarA.hashCode(), dVarA);
        }
        cVar.i();
    }

    private static void d(c cVar, Map<String, p097t2.c> map) throws IOException {
        cVar.h();
        while (cVar.E()) {
            if (cVar.Z(f21722c) != 0) {
                cVar.b0();
                cVar.j0();
            } else {
                cVar.c();
                while (cVar.E()) {
                    p097t2.c cVarA = k.a(cVar);
                    map.put(cVarA.b(), cVarA);
                }
                cVar.i();
            }
        }
        cVar.k();
    }

    private static void e(c cVar, d dVar, List<p110w2.d> list, S.h<p110w2.d> hVar) throws IOException {
        cVar.c();
        int i5 = 0;
        while (cVar.E()) {
            p110w2.d dVarB = s.b(cVar, dVar);
            if (dVarB.d() == w2.d.a.IMAGE) {
                i5++;
            }
            list.add(dVarB);
            hVar.l(dVarB.b(), dVarB);
            if (i5 > 4) {
                A2.d.c("You have " + i5 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        cVar.i();
    }

    private static void f(c cVar, d dVar, List<p097t2.h> list) throws IOException {
        cVar.c();
        while (cVar.E()) {
            cVar.h();
            float fO = 0.0f;
            String strR = null;
            float fO2 = 0.0f;
            while (cVar.E()) {
                int iZ = cVar.Z(f21723d);
                if (iZ == 0) {
                    strR = cVar.R();
                } else if (iZ == 1) {
                    fO = (float) cVar.O();
                } else if (iZ != 2) {
                    cVar.b0();
                    cVar.j0();
                } else {
                    fO2 = (float) cVar.O();
                }
            }
            cVar.k();
            list.add(new p097t2.h(strR, fO, fO2));
        }
        cVar.i();
    }
}
