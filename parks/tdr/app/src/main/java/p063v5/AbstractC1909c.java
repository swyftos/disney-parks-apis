package p063v5;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: v5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractListMultimap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class AbstractC1909c<K, V> extends AbstractC1910d<K, V> implements InterfaceC1930y<K, V> {
    protected AbstractC1909c(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // p063v5.AbstractC1910d, p063v5.E
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public List<V> get(K k) {
        return (List) super.get(k);
    }

    @Override // p063v5.AbstractC1912f, p063v5.E
    public Map<K, Collection<V>> b() {
        return super.b();
    }

    @Override // p063v5.AbstractC1912f
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // p063v5.AbstractC1910d, p063v5.E
    public boolean put(K k, V v) {
        return super.put(k, v);
    }

    @Override // p063v5.AbstractC1910d
    <E> Collection<E> y(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // p063v5.AbstractC1910d
    Collection<V> z(K k, Collection<V> collection) {
        return A(k, (List) collection, null);
    }
}
