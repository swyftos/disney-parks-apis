package com.google.common.cache;

/* JADX INFO: loaded from: classes6.dex */
public interface Cache<K, V> {
    void invalidate(Object key);

    void invalidateAll();

    CacheStats stats();
}
