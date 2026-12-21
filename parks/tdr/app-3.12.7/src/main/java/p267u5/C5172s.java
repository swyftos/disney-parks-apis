package p267u5;

import java.io.Serializable;

/* JADX INFO: renamed from: u5.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableEntry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C5172s<K, V> extends AbstractC5159e<K, V> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final K f55223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final V f55224b;

    C5172s(K k10, V v10) {
        this.f55223a = k10;
        this.f55224b = v10;
    }

    @Override // p267u5.AbstractC5159e, java.util.Map.Entry
    public final K getKey() {
        return this.f55223a;
    }

    @Override // p267u5.AbstractC5159e, java.util.Map.Entry
    public final V getValue() {
        return this.f55224b;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v10) {
        throw new UnsupportedOperationException();
    }
}
