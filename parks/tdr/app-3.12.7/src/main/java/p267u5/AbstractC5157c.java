package p267u5;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: u5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractListMultimap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC5157c<K, V> extends AbstractC5158d<K, V> implements InterfaceC5178y<K, V> {
    protected AbstractC5157c(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // p267u5.AbstractC5158d, p267u5.E
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public List<V> get(K k10) {
        return (List) super.get(k10);
    }

    @Override // p267u5.AbstractC5160f, p267u5.E
    public Map<K, Collection<V>> b() {
        return super.b();
    }

    @Override // p267u5.AbstractC5160f
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // p267u5.AbstractC5158d, p267u5.E
    public boolean put(K k10, V v10) {
        return super.put(k10, v10);
    }

    @Override // p267u5.AbstractC5158d
    <E> Collection<E> y(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // p267u5.AbstractC5158d
    Collection<V> z(K k10, Collection<V> collection) {
        return A(k10, (List) collection, null);
    }
}
