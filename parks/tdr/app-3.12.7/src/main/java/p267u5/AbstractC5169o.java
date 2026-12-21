package p267u5;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: u5.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ForwardingMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5169o<K, V> extends AbstractC5170p implements Map<K, V> {
    protected AbstractC5169o() {
    }

    protected abstract Map<K, V> b();

    protected boolean c(Object obj) {
        return D.b(this, obj);
    }

    @Override // java.util.Map
    public void clear() {
        b().clear();
    }

    public boolean containsKey(Object obj) {
        return b().containsKey(obj);
    }

    protected boolean d(Object obj) {
        return D.c(this, obj);
    }

    protected int e() {
        return U.d(entrySet());
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return b().entrySet();
    }

    public V get(Object obj) {
        return b().get(obj);
    }

    public boolean isEmpty() {
        return b().isEmpty();
    }

    public Set<K> keySet() {
        return b().keySet();
    }

    @Override // java.util.Map
    public V put(K k10, V v10) {
        return b().put(k10, v10);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        b().putAll(map);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        return b().remove(obj);
    }

    public int size() {
        return b().size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return b().values();
    }
}
