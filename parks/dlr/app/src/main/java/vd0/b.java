package vd0;

import com.google.zxing.e;
import com.google.zxing.h;
import com.google.zxing.m;
import com.google.zxing.p;
import com.google.zxing.r;
import com.google.zxing.s;
import com.google.zxing.t;
import java.util.ArrayList;
import java.util.Map;
import wd0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class b implements p {
    private static final r[] a = new r[0];

    private static r[] c(com.google.zxing.c cVar, Map<e, ?> map, boolean z) throws m, com.google.zxing.d, h {
        ArrayList arrayList = new ArrayList();
        yd0.b bVarD = yd0.a.d(cVar, map, z);
        for (t[] tVarArr : bVarD.b()) {
            id0.e eVarI = j.i(bVarD.a(), tVarArr[4], tVarArr[5], tVarArr[6], tVarArr[7], f(tVarArr), d(tVarArr));
            r rVar = new r(eVarI.k(), eVarI.g(), tVarArr, com.google.zxing.a.PDF_417);
            rVar.i(s.ERROR_CORRECTION_LEVEL, eVarI.b());
            rVar.i(s.ERRORS_CORRECTED, eVarI.d());
            rVar.i(s.ERASURES_CORRECTED, eVarI.c());
            c cVar2 = (c) eVarI.f();
            if (cVar2 != null) {
                rVar.i(s.PDF417_EXTRA_METADATA, cVar2);
            }
            rVar.i(s.ORIENTATION, Integer.valueOf(bVarD.c()));
            rVar.i(s.SYMBOLOGY_IDENTIFIER, "]L" + eVarI.j());
            arrayList.add(rVar);
        }
        return (r[]) arrayList.toArray(a);
    }

    private static int d(t[] tVarArr) {
        return Math.max(Math.max(e(tVarArr[0], tVarArr[4]), (e(tVarArr[6], tVarArr[2]) * 17) / 18), Math.max(e(tVarArr[1], tVarArr[5]), (e(tVarArr[7], tVarArr[3]) * 17) / 18));
    }

    private static int e(t tVar, t tVar2) {
        if (tVar == null || tVar2 == null) {
            return 0;
        }
        return (int) Math.abs(tVar.c() - tVar2.c());
    }

    private static int f(t[] tVarArr) {
        return Math.min(Math.min(g(tVarArr[0], tVarArr[4]), (g(tVarArr[6], tVarArr[2]) * 17) / 18), Math.min(g(tVarArr[1], tVarArr[5]), (g(tVarArr[7], tVarArr[3]) * 17) / 18));
    }

    private static int g(t tVar, t tVar2) {
        if (tVar == null || tVar2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(tVar.c() - tVar2.c());
    }

    @Override // com.google.zxing.p
    public r a(com.google.zxing.c cVar, Map<e, ?> map) throws m, com.google.zxing.d, h {
        r rVar;
        r[] rVarArrC = c(cVar, map, false);
        if (rVarArrC.length == 0 || (rVar = rVarArrC[0]) == null) {
            throw m.a();
        }
        return rVar;
    }

    @Override // com.google.zxing.p
    public r b(com.google.zxing.c cVar) throws m, com.google.zxing.d, h {
        return a(cVar, null);
    }

    @Override // com.google.zxing.p
    public void reset() {
    }
}
