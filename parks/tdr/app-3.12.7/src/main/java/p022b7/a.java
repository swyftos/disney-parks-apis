package p022b7;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: AbstractMapFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class a<K, V, V2> implements d<Map<K, V2>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<K, h<V>> f22756a;

    /* JADX INFO: renamed from: b7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMapFactory.java */
    public static abstract class AbstractC0258a<K, V, V2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final LinkedHashMap<K, h<V>> f22757a;

        AbstractC0258a(int i10) {
            this.f22757a = b.b(i10);
        }

        AbstractC0258a<K, V, V2> a(K k10, h<V> hVar) {
            this.f22757a.put((K) g.c(k10, "key"), (h<V>) g.c(hVar, "provider"));
            return this;
        }
    }

    a(Map<K, h<V>> map) {
        this.f22756a = Collections.unmodifiableMap(map);
    }

    final Map<K, h<V>> a() {
        return this.f22756a;
    }
}
