package wg;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class s {
    private final Map<ug.f, l<?>> a = new HashMap();
    private final Map<ug.f, l<?>> b = new HashMap();

    s() {
    }

    private Map<ug.f, l<?>> b(boolean z) {
        return z ? this.b : this.a;
    }

    l<?> a(ug.f fVar, boolean z) {
        return b(z).get(fVar);
    }

    void c(ug.f fVar, l<?> lVar) {
        b(lVar.p()).put(fVar, lVar);
    }

    void d(ug.f fVar, l<?> lVar) {
        Map<ug.f, l<?>> mapB = b(lVar.p());
        if (lVar.equals(mapB.get(fVar))) {
            mapB.remove(fVar);
        }
    }
}
