package p303x2;

import android.graphics.PointF;
import java.io.IOException;
import p173n2.d;
import p251t2.f;
import p251t2.m;
import p264u2.a;
import p316y2.c;

/* JADX INFO: renamed from: x2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CircleShapeParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C5682e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f60337a = c.a.a("nm", "p", "s", "hd", "d");

    static a a(c cVar, d dVar, int i10) throws IOException {
        boolean z10 = i10 == 3;
        boolean zH = false;
        String strS = null;
        m<PointF, PointF> mVarB = null;
        f fVarI = null;
        while (cVar.D()) {
            int iX = cVar.X(f60337a);
            if (iX == 0) {
                strS = cVar.S();
            } else if (iX == 1) {
                mVarB = C5678a.b(cVar, dVar);
            } else if (iX == 2) {
                fVarI = C5681d.i(cVar, dVar);
            } else if (iX == 3) {
                zH = cVar.H();
            } else if (iX != 4) {
                cVar.b0();
                cVar.c0();
            } else {
                z10 = cVar.K() == 3;
            }
        }
        return new a(strS, mVarB, fVarI, z10, zH);
    }
}
