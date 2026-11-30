package com.google.common.cache;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public interface j<K, V> extends c<K, V>, com.google.common.base.k<K, V> {
    @Override // com.google.common.base.k
    @Deprecated
    V apply(K k);

    V get(K k) throws ExecutionException;
}
