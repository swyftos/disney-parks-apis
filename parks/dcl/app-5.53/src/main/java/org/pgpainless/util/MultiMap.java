package org.pgpainless.util;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MultiMap<K, V> {
    private final Map<K, Set<V>> map = new HashMap();

    public Set<V> get(K k) {
        return this.map.get(k);
    }

    public void put(K k, V v) {
        Set<V> hashSet = this.map.get(k);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.map.put(k, hashSet);
        }
        hashSet.add(v);
    }

    public void put(K k, Set<V> set) {
        Iterator<V> it = set.iterator();
        while (it.hasNext()) {
            put(k, it.next());
        }
    }

    public Set<K> keySet() {
        return this.map.keySet();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MultiMap)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return this.map.equals(((MultiMap) obj).map);
    }

    public int hashCode() {
        return this.map.hashCode();
    }
}
