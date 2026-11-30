package com.google.common.cache;

import com.google.common.collect.k0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class i<K, V> extends k0 implements c<K, V> {
    protected i() {
    }

    @Override // com.google.common.cache.c
    public void d() {
        j().d();
    }

    @Override // com.google.common.cache.c
    public V e(Object obj) {
        return j().e(obj);
    }

    @Override // com.google.common.cache.c
    public h h() {
        return j().h();
    }

    @Override // com.google.common.cache.c
    public void i(Object obj) {
        j().i(obj);
    }

    protected abstract c<K, V> j();

    @Override // com.google.common.cache.c
    public void put(K k, V v) {
        j().put(k, v);
    }
}
