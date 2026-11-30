package le0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class q extends r {
    private static final y[] b = new y[0];
    private final y[] a;

    public q(Map<vd0.e, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(vd0.e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(vd0.a.EAN_13)) {
                arrayList.add(new i());
            } else if (collection.contains(vd0.a.UPC_A)) {
                arrayList.add(new t());
            }
            if (collection.contains(vd0.a.EAN_8)) {
                arrayList.add(new k());
            }
            if (collection.contains(vd0.a.UPC_E)) {
                arrayList.add(new a0());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new i());
            arrayList.add(new k());
            arrayList.add(new a0());
        }
        this.a = (y[]) arrayList.toArray(b);
    }

    @Override // le0.r
    public vd0.q c(int i, ce0.a aVar, Map<vd0.e, ?> map) throws vd0.m {
        int[] iArrP = y.p(aVar);
        for (y yVar : this.a) {
            try {
                vd0.q qVarM = yVar.m(i, aVar, iArrP, map);
                boolean z = qVarM.b() == vd0.a.EAN_13 && qVarM.f().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(vd0.e.POSSIBLE_FORMATS);
                boolean z2 = collection == null || collection.contains(vd0.a.UPC_A);
                if (!z || !z2) {
                    return qVarM;
                }
                vd0.q qVar = new vd0.q(qVarM.f().substring(1), qVarM.c(), qVarM.e(), vd0.a.UPC_A);
                qVar.g(qVarM.d());
                return qVar;
            } catch (vd0.p unused) {
            }
        }
        throw vd0.m.a();
    }

    @Override // le0.r, vd0.o
    public void reset() {
        for (y yVar : this.a) {
            yVar.reset();
        }
    }
}
