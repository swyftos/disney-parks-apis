package zg;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class s {
    private final Map<xg.f, l<?>> a = new HashMap();
    private final Map<xg.f, l<?>> b = new HashMap();

    s() {
    }

    private Map<xg.f, l<?>> b(boolean z) {
        return z ? this.b : this.a;
    }

    l<?> a(xg.f fVar, boolean z) {
        return b(z).get(fVar);
    }

    void c(xg.f fVar, l<?> lVar) {
        b(lVar.p()).put(fVar, lVar);
    }

    void d(xg.f fVar, l<?> lVar) {
        Map<xg.f, l<?>> mapB = b(lVar.p());
        if (lVar.equals(mapB.get(fVar))) {
            mapB.remove(fVar);
        }
    }
}
