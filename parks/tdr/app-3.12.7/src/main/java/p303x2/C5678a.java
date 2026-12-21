package p303x2;

import A2.a;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import p173n2.d;
import p251t2.b;
import p251t2.e;
import p251t2.i;
import p251t2.m;
import p316y2.c;
import p329z2.h;

/* JADX INFO: renamed from: x2.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatablePathValueParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C5678a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f60332a = c.a.a("k", "x", "y");

    public static e a(c cVar, d dVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (cVar.U() == c.b.BEGIN_ARRAY) {
            cVar.c();
            while (cVar.D()) {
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
        boolean z10 = false;
        b bVarE2 = null;
        while (cVar.U() != c.b.END_OBJECT) {
            int iX = cVar.X(f60332a);
            if (iX == 0) {
                eVarA = a(cVar, dVar);
            } else if (iX != 1) {
                if (iX != 2) {
                    cVar.b0();
                    cVar.c0();
                } else if (cVar.U() == c.b.STRING) {
                    cVar.c0();
                    z10 = true;
                } else {
                    bVarE = C5681d.e(cVar, dVar);
                }
            } else if (cVar.U() == c.b.STRING) {
                cVar.c0();
                z10 = true;
            } else {
                bVarE2 = C5681d.e(cVar, dVar);
            }
        }
        cVar.k();
        if (z10) {
            dVar.a("Lottie doesn't support expressions.");
        }
        return eVarA != null ? eVarA : new i(bVarE2, bVarE);
    }
}
