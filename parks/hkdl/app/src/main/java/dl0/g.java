package dl0;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class g<K, V> extends dl0.a<K, V, V> {
    private static final j<Map<Object, Object>> b = f.a(Collections.EMPTY_MAP);

    public static final class b<K, V> extends dl0.a.AbstractC0016a<K, V, V> {
        public g<K, V> b() {
            return new g<>(this.a);
        }

        public b<K, V> c(K k, j<V> jVar) {
            super.a(k, jVar);
            return this;
        }

        private b(int i) {
            super(i);
        }
    }

    public static <K, V> b<K, V> b(int i) {
        return new b<>(i);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Map<K, V> get() {
        LinkedHashMap linkedHashMapC = dl0.b.c(a().size());
        for (Map.Entry<K, j<V>> entry : a().entrySet()) {
            linkedHashMapC.put(entry.getKey(), entry.getValue().get());
        }
        return Collections.unmodifiableMap(linkedHashMapC);
    }

    private g(Map<K, j<V>> map) {
        super(map);
    }
}
