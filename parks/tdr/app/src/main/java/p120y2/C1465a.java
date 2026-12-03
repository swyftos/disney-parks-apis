package p120y2;

import A2.h;
import B2.a;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import p072o2.d;
import p101u2.b;
import p101u2.e;
import p101u2.i;
import p101u2.m;
import p125z2.c;

/* JADX INFO: renamed from: y2.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatablePathValueParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1465a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f21688a = c.a.a("k", "x", "y");

    public static e a(c cVar, d dVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (cVar.U() == c.b.BEGIN_ARRAY) {
            cVar.c();
            while (cVar.E()) {
                arrayList.add(w.a(cVar, dVar));
            }
            cVar.i();
            r.b(arrayList);
        } else {
            arrayList.add(new a(p.e(cVar, h.e())));
        }
        return new e(arrayList);
    }

    static m<PointF, PointF> b(c cVar, d dVar) throws IOException {
        cVar.h();
        e eVarA = null;
        b bVarE = null;
        boolean z4 = false;
        b bVarE2 = null;
        while (cVar.U() != c.b.END_OBJECT) {
            int iZ = cVar.Z(f21688a);
            if (iZ == 0) {
                eVarA = a(cVar, dVar);
            } else if (iZ != 1) {
                if (iZ != 2) {
                    cVar.b0();
                    cVar.j0();
                } else if (cVar.U() == c.b.STRING) {
                    cVar.j0();
                    z4 = true;
                } else {
                    bVarE = C1468d.e(cVar, dVar);
                }
            } else if (cVar.U() == c.b.STRING) {
                cVar.j0();
                z4 = true;
            } else {
                bVarE2 = C1468d.e(cVar, dVar);
            }
        }
        cVar.k();
        if (z4) {
            dVar.a("Lottie doesn't support expressions.");
        }
        return eVarA != null ? eVarA : new i(bVarE2, bVarE);
    }
}
