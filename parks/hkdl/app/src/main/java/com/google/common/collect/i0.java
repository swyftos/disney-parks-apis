package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
class i0<K, V> extends f<K, V> implements Serializable {
    private static final long serialVersionUID = 0;
    final K a;
    final V b;

    i0(K k, V v) {
        this.a = k;
        this.b = v;
    }

    @Override // com.google.common.collect.f, java.util.Map.Entry
    public final K getKey() {
        return this.a;
    }

    @Override // com.google.common.collect.f, java.util.Map.Entry
    public final V getValue() {
        return this.b;
    }

    @Override // com.google.common.collect.f, java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }
}
