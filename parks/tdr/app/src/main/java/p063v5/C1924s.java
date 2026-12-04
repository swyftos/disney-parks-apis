package p063v5;

import java.io.Serializable;

/* JADX INFO: renamed from: v5.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableEntry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class C1924s<K, V> extends AbstractC1911e<K, V> implements Serializable {
    final K a;
    final V b;

    C1924s(K k, V v) {
        this.a = k;
        this.b = v;
    }

    @Override // p063v5.AbstractC1911e, java.util.Map.Entry
    public final K getKey() {
        return this.a;
    }

    @Override // p063v5.AbstractC1911e, java.util.Map.Entry
    public final V getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }
}
