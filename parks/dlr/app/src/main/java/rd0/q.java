package rd0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class q extends r {
    private static final y[] b = new y[0];
    private final y[] a;

    public q(Map<com.google.zxing.e, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(com.google.zxing.e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(com.google.zxing.a.EAN_13)) {
                arrayList.add(new i());
            } else if (collection.contains(com.google.zxing.a.UPC_A)) {
                arrayList.add(new t());
            }
            if (collection.contains(com.google.zxing.a.EAN_8)) {
                arrayList.add(new k());
            }
            if (collection.contains(com.google.zxing.a.UPC_E)) {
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

    @Override // rd0.r
    public com.google.zxing.r c(int i, id0.a aVar, Map<com.google.zxing.e, ?> map) throws com.google.zxing.m {
        int[] iArrP = y.p(aVar);
        for (y yVar : this.a) {
            try {
                com.google.zxing.r rVarM = yVar.m(i, aVar, iArrP, map);
                boolean z = rVarM.b() == com.google.zxing.a.EAN_13 && rVarM.f().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(com.google.zxing.e.POSSIBLE_FORMATS);
                boolean z2 = collection == null || collection.contains(com.google.zxing.a.UPC_A);
                if (!z || !z2) {
                    return rVarM;
                }
                com.google.zxing.r rVar = new com.google.zxing.r(rVarM.f().substring(1), rVarM.c(), rVarM.e(), com.google.zxing.a.UPC_A);
                rVar.h(rVarM.d());
                return rVar;
            } catch (com.google.zxing.q unused) {
            }
        }
        throw com.google.zxing.m.a();
    }

    @Override // rd0.r, com.google.zxing.p
    public void reset() {
        for (y yVar : this.a) {
            yVar.reset();
        }
    }
}
