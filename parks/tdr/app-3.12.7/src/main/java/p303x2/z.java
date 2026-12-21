package p303x2;

import android.graphics.PointF;
import java.io.IOException;
import p173n2.d;
import p251t2.b;
import p251t2.m;
import p264u2.i;
import p314y0.e;
import p316y2.c;

/* JADX INFO: compiled from: PolystarShapeParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f60371a = c.a.a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd");

    static i a(c cVar, d dVar) throws IOException {
        String strS = null;
        i.a aVarA = null;
        b bVarF = null;
        m<PointF, PointF> mVarB = null;
        b bVarF2 = null;
        b bVarE = null;
        b bVarE2 = null;
        b bVarF3 = null;
        b bVarF4 = null;
        boolean zH = false;
        while (cVar.D()) {
            switch (cVar.X(f60371a)) {
                case 0:
                    strS = cVar.S();
                    break;
                case 1:
                    aVarA = i.a.a(cVar.K());
                    break;
                case 2:
                    bVarF = C5681d.f(cVar, dVar, false);
                    break;
                case 3:
                    mVarB = C5678a.b(cVar, dVar);
                    break;
                case 4:
                    bVarF2 = C5681d.f(cVar, dVar, false);
                    break;
                case 5:
                    bVarE2 = C5681d.e(cVar, dVar);
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    bVarF4 = C5681d.f(cVar, dVar, false);
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    bVarE = C5681d.e(cVar, dVar);
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    bVarF3 = C5681d.f(cVar, dVar, false);
                    break;
                case 9:
                    zH = cVar.H();
                    break;
                default:
                    cVar.b0();
                    cVar.c0();
                    break;
            }
        }
        return new i(strS, aVarA, bVarF, mVarB, bVarF2, bVarE, bVarE2, bVarF3, bVarF4, zH);
    }
}
