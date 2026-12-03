package p015f7;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: AbstractMapFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class a<K, V, V2> implements d<Map<K, V2>> {
    private final Map<K, h<V>> a;

    /* JADX INFO: renamed from: f7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMapFactory.java */
    public static abstract class AbstractC0082a<K, V, V2> {
        final LinkedHashMap<K, h<V>> a;

        AbstractC0082a(int i) {
            this.a = b.b(i);
        }

        AbstractC0082a<K, V, V2> a(K k, h<V> hVar) {
            this.a.put((K) g.c(k, "key"), (h<V>) g.c(hVar, "provider"));
            return this;
        }
    }

    a(Map<K, h<V>> map) {
        this.a = Collections.unmodifiableMap(map);
    }

    final Map<K, h<V>> a() {
        return this.a;
    }
}
