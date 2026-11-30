package com.google.common.cache;

import com.google.common.base.Function;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes6.dex */
public interface LoadingCache<K, V> extends Cache<K, V>, Function<K, V> {
    @Override // com.google.common.base.Function
    @Deprecated
    V apply(K key);

    V get(K key) throws ExecutionException;
}
