package p120y2;

import android.graphics.PointF;
import java.io.IOException;
import p072o2.d;
import p101u2.b;
import p101u2.f;
import p101u2.m;
import p106v2.j;
import p125z2.c;

/* JADX INFO: compiled from: RectangleShapeParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f21677a = c.a.a("nm", "p", "s", "r", "hd");

    static j a(c cVar, d dVar) throws IOException {
        String strR = null;
        m<PointF, PointF> mVarB = null;
        f fVarI = null;
        b bVarE = null;
        boolean zG = false;
        while (cVar.E()) {
            int iZ = cVar.Z(f21677a);
            if (iZ == 0) {
                strR = cVar.R();
            } else if (iZ == 1) {
                mVarB = C1465a.b(cVar, dVar);
            } else if (iZ == 2) {
                fVarI = C1468d.i(cVar, dVar);
            } else if (iZ == 3) {
                bVarE = C1468d.e(cVar, dVar);
            } else if (iZ != 4) {
                cVar.j0();
            } else {
                zG = cVar.G();
            }
        }
        return new j(strR, mVarB, fVarI, bVarE, zG);
    }
}
