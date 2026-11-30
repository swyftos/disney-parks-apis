package e7;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h {
    private final Map<Long, g> a = new LinkedHashMap();

    public void a(g gVar) {
        long[] jArr = gVar.e;
        if (jArr.length <= 0 || this.a.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        this.a.put(Long.valueOf(gVar.e[0]), gVar);
    }

    public g b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (g gVar : this.a.values()) {
            arrayList.add(gVar.b);
            arrayList2.add(gVar.c);
            arrayList3.add(gVar.d);
            arrayList4.add(gVar.e);
        }
        return new g(com.google.common.primitives.g.g((int[][]) arrayList.toArray(new int[arrayList.size()][])), com.google.common.primitives.i.b((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), com.google.common.primitives.i.b((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), com.google.common.primitives.i.b((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    public int c() {
        return this.a.size();
    }
}
