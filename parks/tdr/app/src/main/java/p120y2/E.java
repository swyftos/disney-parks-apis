package p120y2;

import android.graphics.Path;
import java.io.IOException;
import java.util.Collections;
import p072o2.d;
import p101u2.a;
import p106v2.m;
import p125z2.c;

/* JADX INFO: compiled from: ShapeFillParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f21682a = c.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    static m a(c cVar, d dVar) throws IOException {
        p101u2.d dVar2 = null;
        String strR = null;
        a aVarC = null;
        boolean zG = false;
        boolean zG2 = false;
        int iP = 1;
        while (cVar.E()) {
            int iZ = cVar.Z(f21682a);
            if (iZ == 0) {
                strR = cVar.R();
            } else if (iZ == 1) {
                aVarC = C1468d.c(cVar, dVar);
            } else if (iZ == 2) {
                dVar2 = C1468d.h(cVar, dVar);
            } else if (iZ == 3) {
                zG = cVar.G();
            } else if (iZ == 4) {
                iP = cVar.P();
            } else if (iZ != 5) {
                cVar.b0();
                cVar.j0();
            } else {
                zG2 = cVar.G();
            }
        }
        if (dVar2 == null) {
            dVar2 = new p101u2.d(Collections.singletonList(new B2.a(100)));
        }
        return new m(strR, zG, iP == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarC, dVar2, zG2);
    }
}
