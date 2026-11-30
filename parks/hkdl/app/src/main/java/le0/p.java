package le0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class p extends r {
    private static final r[] b = new r[0];
    private final r[] a;

    public p(Map<vd0.e, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(vd0.e.POSSIBLE_FORMATS);
        boolean z = (map == null || map.get(vd0.e.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(vd0.a.EAN_13) || collection.contains(vd0.a.UPC_A) || collection.contains(vd0.a.EAN_8) || collection.contains(vd0.a.UPC_E)) {
                arrayList.add(new q(map));
            }
            if (collection.contains(vd0.a.CODE_39)) {
                arrayList.add(new e(z));
            }
            if (collection.contains(vd0.a.CODE_93)) {
                arrayList.add(new g());
            }
            if (collection.contains(vd0.a.CODE_128)) {
                arrayList.add(new c());
            }
            if (collection.contains(vd0.a.ITF)) {
                arrayList.add(new n());
            }
            if (collection.contains(vd0.a.CODABAR)) {
                arrayList.add(new a());
            }
            if (collection.contains(vd0.a.RSS_14)) {
                arrayList.add(new me0.e());
            }
            if (collection.contains(vd0.a.RSS_EXPANDED)) {
                arrayList.add(new ne0.d());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new q(map));
            arrayList.add(new e());
            arrayList.add(new a());
            arrayList.add(new g());
            arrayList.add(new c());
            arrayList.add(new n());
            arrayList.add(new me0.e());
            arrayList.add(new ne0.d());
        }
        this.a = (r[]) arrayList.toArray(b);
    }

    @Override // le0.r
    public vd0.q c(int i, ce0.a aVar, Map<vd0.e, ?> map) throws vd0.m {
        r[] rVarArr = this.a;
        for (int i2 = 0; i2 < rVarArr.length; i2++) {
            try {
                return rVarArr[i2].c(i, aVar, map);
            } catch (vd0.p unused) {
            }
        }
        throw vd0.m.a();
    }

    @Override // le0.r, vd0.o
    public void reset() {
        for (r rVar : this.a) {
            rVar.reset();
        }
    }
}
