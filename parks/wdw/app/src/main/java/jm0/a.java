package jm0;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes31.dex */
abstract class a<K, V, V2> implements e<Map<K, V2>> {
    private final Map<K, j<V>> a;

    /* JADX INFO: renamed from: jm0.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0027a<K, V, V2> {
        final LinkedHashMap<K, j<V>> a;

        AbstractC0027a(int i) {
            this.a = b.c(i);
        }

        AbstractC0027a<K, V, V2> a(K k, j<V> jVar) {
            this.a.put((K) i.c(k, "key"), (j) i.c(jVar, "provider"));
            return this;
        }
    }

    a(Map<K, j<V>> map) {
        this.a = Collections.unmodifiableMap(map);
    }

    final Map<K, j<V>> a() {
        return this.a;
    }
}
