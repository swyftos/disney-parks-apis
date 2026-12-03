package p120y2;

import android.graphics.PointF;
import java.io.IOException;
import p072o2.d;
import p101u2.f;
import p101u2.m;
import p106v2.a;
import p125z2.c;

/* JADX INFO: renamed from: y2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CircleShapeParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C1469e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c.a f21693a = c.a.a("nm", "p", "s", "hd", "d");

    static a a(c cVar, d dVar, int i5) throws IOException {
        boolean z4 = i5 == 3;
        boolean zG = false;
        String strR = null;
        m<PointF, PointF> mVarB = null;
        f fVarI = null;
        while (cVar.E()) {
            int iZ = cVar.Z(f21693a);
            if (iZ == 0) {
                strR = cVar.R();
            } else if (iZ == 1) {
                mVarB = C1465a.b(cVar, dVar);
            } else if (iZ == 2) {
                fVarI = C1468d.i(cVar, dVar);
            } else if (iZ == 3) {
                zG = cVar.G();
            } else if (iZ != 4) {
                cVar.b0();
                cVar.j0();
            } else {
                z4 = cVar.P() == 3;
            }
        }
        return new a(strR, mVarB, fVarI, z4, zG);
    }
}
