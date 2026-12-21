package io.realm;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: RealmMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class X<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final b<K, V> f34651a = new c();

    /* JADX INFO: compiled from: RealmMap.java */
    static abstract class b<K, V> implements Map<K, V> {
        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected void a(K k10) {
            if (k10 == 0) {
                throw new NullPointerException("Null keys are not allowed.");
            }
            if (k10.getClass() == String.class) {
                String str = (String) k10;
                if (str.contains(".") || str.contains("$")) {
                    throw new IllegalArgumentException("Keys containing dots ('.') or dollar signs ('$') are not allowed.");
                }
            }
        }

        abstract V b(K k10, V v10);

        @Override // java.util.Map
        public V put(K k10, V v10) {
            a(k10);
            return b(k10, v10);
        }
    }

    /* JADX INFO: compiled from: RealmMap.java */
    private static class c<K, V> extends b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<K, V> f34652a;

        private c() {
            this.f34652a = new HashMap();
        }

        @Override // io.realm.X.b
        protected V b(K k10, V v10) {
            return this.f34652a.put(k10, v10);
        }

        @Override // java.util.Map
        public void clear() {
            this.f34652a.clear();
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            return this.f34652a.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return this.f34652a.containsValue(obj);
        }

        @Override // java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return this.f34652a.entrySet();
        }

        @Override // java.util.Map
        public V get(Object obj) {
            return this.f34652a.get(obj);
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.f34652a.isEmpty();
        }

        @Override // java.util.Map
        public Set<K> keySet() {
            return this.f34652a.keySet();
        }

        @Override // java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            this.f34652a.putAll(map);
        }

        @Override // java.util.Map
        public V remove(Object obj) {
            return this.f34652a.remove(obj);
        }

        @Override // java.util.Map
        public int size() {
            return this.f34652a.size();
        }

        @Override // java.util.Map
        public Collection<V> values() {
            return this.f34652a.values();
        }
    }

    protected X() {
    }

    @Override // java.util.Map
    public void clear() {
        this.f34651a.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f34651a.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f34651a.containsValue(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return this.f34651a.entrySet();
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return this.f34651a.get(obj);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f34651a.isEmpty();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return this.f34651a.keySet();
    }

    @Override // java.util.Map
    public V put(K k10, V v10) {
        return this.f34651a.put(k10, v10);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        this.f34651a.putAll(map);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        return this.f34651a.remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.f34651a.size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return this.f34651a.values();
    }
}
