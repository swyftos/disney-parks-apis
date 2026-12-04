package p120y2;

import java.io.IOException;
import p072o2.d;
import p106v2.b;
import p123z0.e;
import p125z2.c;

/* JADX INFO: renamed from: y2.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentModelParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C1471g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f21695a = c.a.a("ty", "d");

    static b a(c cVar, d dVar) throws IOException {
        b bVarA;
        String strR;
        byte b5 = 1;
        cVar.h();
        int iP = 2;
        while (true) {
            bVarA = null;
            if (!cVar.E()) {
                strR = null;
                break;
            }
            int iZ = cVar.Z(f21695a);
            if (iZ == 0) {
                strR = cVar.R();
                break;
            }
            if (iZ != 1) {
                cVar.b0();
                cVar.j0();
            } else {
                iP = cVar.P();
            }
        }
        if (strR == null) {
            return null;
        }
        switch (strR.hashCode()) {
            case 3239:
                b5 = !strR.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                if (!strR.equals("fl")) {
                    b5 = -1;
                }
                break;
            case 3295:
                b5 = !strR.equals("gf") ? (byte) -1 : (byte) 2;
                break;
            case 3307:
                b5 = !strR.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b5 = !strR.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b5 = !strR.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b5 = !strR.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3646:
                b5 = !strR.equals("rp") ? (byte) -1 : (byte) 7;
                break;
            case 3669:
                b5 = !strR.equals("sh") ? (byte) -1 : (byte) 8;
                break;
            case 3679:
                b5 = !strR.equals("sr") ? (byte) -1 : (byte) 9;
                break;
            case 3681:
                b5 = !strR.equals("st") ? (byte) -1 : (byte) 10;
                break;
            case 3705:
                b5 = !strR.equals("tm") ? (byte) -1 : (byte) 11;
                break;
            case 3710:
                b5 = !strR.equals("tr") ? (byte) -1 : (byte) 12;
                break;
            default:
                b5 = -1;
                break;
        }
        switch (b5) {
            case 0:
                bVarA = C1469e.a(cVar, dVar, iP);
                break;
            case 1:
                bVarA = E.a(cVar, dVar);
                break;
            case 2:
                bVarA = m.a(cVar, dVar);
                break;
            case 3:
                bVarA = F.a(cVar, dVar);
                break;
            case 4:
                bVarA = n.a(cVar, dVar);
                break;
            case 5:
                bVarA = v.a(cVar);
                dVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                bVarA = A.a(cVar, dVar);
                break;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                bVarA = B.a(cVar, dVar);
                break;
            case e.BYTES_FIELD_NUMBER /* 8 */:
                bVarA = G.a(cVar, dVar);
                break;
            case 9:
                bVarA = z.a(cVar, dVar);
                break;
            case 10:
                bVarA = H.a(cVar, dVar);
                break;
            case 11:
                bVarA = I.a(cVar, dVar);
                break;
            case 12:
                bVarA = C1467c.g(cVar, dVar);
                break;
            default:
                A2.d.c("Unknown shape type " + strR);
                break;
        }
        while (cVar.E()) {
            cVar.j0();
        }
        cVar.k();
        return bVarA;
    }
}
