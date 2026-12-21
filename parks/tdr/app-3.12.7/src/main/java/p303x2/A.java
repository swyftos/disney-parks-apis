package p303x2;

import android.graphics.PointF;
import java.io.IOException;
import p173n2.d;
import p251t2.b;
import p251t2.f;
import p251t2.m;
import p264u2.j;
import p316y2.c;

/* JADX INFO: compiled from: RectangleShapeParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f60321a = c.a.a("nm", "p", "s", "r", "hd");

    static j a(c cVar, d dVar) throws IOException {
        String strS = null;
        m<PointF, PointF> mVarB = null;
        f fVarI = null;
        b bVarE = null;
        boolean zH = false;
        while (cVar.D()) {
            int iX = cVar.X(f60321a);
            if (iX == 0) {
                strS = cVar.S();
            } else if (iX == 1) {
                mVarB = C5678a.b(cVar, dVar);
            } else if (iX == 2) {
                fVarI = C5681d.i(cVar, dVar);
            } else if (iX == 3) {
                bVarE = C5681d.e(cVar, dVar);
            } else if (iX != 4) {
                cVar.c0();
            } else {
                zH = cVar.H();
            }
        }
        return new j(strS, mVarB, fVarI, bVarE, zH);
    }
}
