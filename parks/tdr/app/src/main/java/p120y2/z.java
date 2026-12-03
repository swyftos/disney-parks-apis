package p120y2;

import android.graphics.PointF;
import java.io.IOException;
import p072o2.d;
import p101u2.b;
import p101u2.m;
import p106v2.i;
import p123z0.e;
import p125z2.c;

/* JADX INFO: compiled from: PolystarShapeParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f21727a = c.a.a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd");

    static i a(c cVar, d dVar) throws IOException {
        String strR = null;
        i.a aVarA = null;
        b bVarF = null;
        m<PointF, PointF> mVarB = null;
        b bVarF2 = null;
        b bVarE = null;
        b bVarE2 = null;
        b bVarF3 = null;
        b bVarF4 = null;
        boolean zG = false;
        while (cVar.E()) {
            switch (cVar.Z(f21727a)) {
                case 0:
                    strR = cVar.R();
                    break;
                case 1:
                    aVarA = i.a.a(cVar.P());
                    break;
                case 2:
                    bVarF = C1468d.f(cVar, dVar, false);
                    break;
                case 3:
                    mVarB = C1465a.b(cVar, dVar);
                    break;
                case 4:
                    bVarF2 = C1468d.f(cVar, dVar, false);
                    break;
                case 5:
                    bVarE2 = C1468d.e(cVar, dVar);
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    bVarF4 = C1468d.f(cVar, dVar, false);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    bVarE = C1468d.e(cVar, dVar);
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    bVarF3 = C1468d.f(cVar, dVar, false);
                    break;
                case 9:
                    zG = cVar.G();
                    break;
                default:
                    cVar.b0();
                    cVar.j0();
                    break;
            }
        }
        return new i(strR, aVarA, bVarF, mVarB, bVarF2, bVarE, bVarE2, bVarF3, bVarF4, zG);
    }
}
