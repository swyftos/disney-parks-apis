package p303x2;

import java.io.IOException;
import p173n2.d;
import p264u2.b;
import p314y0.e;
import p316y2.c;

/* JADX INFO: renamed from: x2.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentModelParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C5684g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f60339a = c.a.a("ty", "d");

    static b a(c cVar, d dVar) throws IOException {
        b bVarA;
        String strS;
        byte b10 = 1;
        cVar.h();
        int iK = 2;
        while (true) {
            bVarA = null;
            if (!cVar.D()) {
                strS = null;
                break;
            }
            int iX = cVar.X(f60339a);
            if (iX == 0) {
                strS = cVar.S();
                break;
            }
            if (iX != 1) {
                cVar.b0();
                cVar.c0();
            } else {
                iK = cVar.K();
            }
        }
        if (strS == null) {
            return null;
        }
        switch (strS.hashCode()) {
            case 3239:
                b10 = !strS.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                if (!strS.equals("fl")) {
                    b10 = -1;
                }
                break;
            case 3295:
                b10 = !strS.equals("gf") ? (byte) -1 : (byte) 2;
                break;
            case 3307:
                b10 = !strS.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b10 = !strS.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b10 = !strS.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b10 = !strS.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3646:
                b10 = !strS.equals("rp") ? (byte) -1 : (byte) 7;
                break;
            case 3669:
                b10 = !strS.equals("sh") ? (byte) -1 : (byte) 8;
                break;
            case 3679:
                b10 = !strS.equals("sr") ? (byte) -1 : (byte) 9;
                break;
            case 3681:
                b10 = !strS.equals("st") ? (byte) -1 : (byte) 10;
                break;
            case 3705:
                b10 = !strS.equals("tm") ? (byte) -1 : (byte) 11;
                break;
            case 3710:
                b10 = !strS.equals("tr") ? (byte) -1 : (byte) 12;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                bVarA = C5682e.a(cVar, dVar, iK);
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
                bVarA = C5680c.g(cVar, dVar);
                break;
            default:
                p329z2.d.c("Unknown shape type " + strS);
                break;
        }
        while (cVar.D()) {
            cVar.c0();
        }
        cVar.k();
        return bVarA;
    }
}
