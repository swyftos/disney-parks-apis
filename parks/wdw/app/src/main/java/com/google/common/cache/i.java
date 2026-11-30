package com.google.common.cache;

import com.google.common.collect.m0;

/* JADX INFO: loaded from: classes34.dex */
public abstract class i<K, V> extends m0 implements c<K, V> {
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
