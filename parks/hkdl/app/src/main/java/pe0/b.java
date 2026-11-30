package pe0;

import java.util.ArrayList;
import java.util.Map;
import qe0.j;
import vd0.e;
import vd0.h;
import vd0.m;
import vd0.o;
import vd0.q;
import vd0.r;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class b implements o {
    private static final q[] a = new q[0];

    private static q[] c(vd0.c cVar, Map<e, ?> map, boolean z) throws h, vd0.d, m {
        ArrayList arrayList = new ArrayList();
        se0.b bVarD = se0.a.d(cVar, map, z);
        for (s[] sVarArr : bVarD.b()) {
            ce0.e eVarI = j.i(bVarD.a(), sVarArr[4], sVarArr[5], sVarArr[6], sVarArr[7], f(sVarArr), d(sVarArr));
            q qVar = new q(eVarI.k(), eVarI.g(), sVarArr, vd0.a.PDF_417);
            qVar.h(r.ERROR_CORRECTION_LEVEL, eVarI.b());
            qVar.h(r.ERRORS_CORRECTED, eVarI.d());
            qVar.h(r.ERASURES_CORRECTED, eVarI.c());
            c cVar2 = (c) eVarI.f();
            if (cVar2 != null) {
                qVar.h(r.PDF417_EXTRA_METADATA, cVar2);
            }
            qVar.h(r.ORIENTATION, Integer.valueOf(bVarD.c()));
            qVar.h(r.SYMBOLOGY_IDENTIFIER, "]L" + eVarI.j());
            arrayList.add(qVar);
        }
        return (q[]) arrayList.toArray(a);
    }

    private static int d(s[] sVarArr) {
        return Math.max(Math.max(e(sVarArr[0], sVarArr[4]), (e(sVarArr[6], sVarArr[2]) * 17) / 18), Math.max(e(sVarArr[1], sVarArr[5]), (e(sVarArr[7], sVarArr[3]) * 17) / 18));
    }

    private static int e(s sVar, s sVar2) {
        if (sVar == null || sVar2 == null) {
            return 0;
        }
        return (int) Math.abs(sVar.c() - sVar2.c());
    }

    private static int f(s[] sVarArr) {
        return Math.min(Math.min(g(sVarArr[0], sVarArr[4]), (g(sVarArr[6], sVarArr[2]) * 17) / 18), Math.min(g(sVarArr[1], sVarArr[5]), (g(sVarArr[7], sVarArr[3]) * 17) / 18));
    }

    private static int g(s sVar, s sVar2) {
        if (sVar == null || sVar2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(sVar.c() - sVar2.c());
    }

    @Override // vd0.o
    public q a(vd0.c cVar, Map<e, ?> map) throws h, vd0.d, m {
        q qVar;
        q[] qVarArrC = c(cVar, map, false);
        if (qVarArrC.length == 0 || (qVar = qVarArrC[0]) == null) {
            throw m.a();
        }
        return qVar;
    }

    @Override // vd0.o
    public q b(vd0.c cVar) throws h, vd0.d, m {
        return a(cVar, null);
    }

    @Override // vd0.o
    public void reset() {
    }
}
