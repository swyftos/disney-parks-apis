package com.google.common.cache;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface j<K, V> extends c<K, V>, com.google.common.base.h<K, V> {
    @Override // com.google.common.base.h
    @Deprecated
    V apply(K k);

    V get(K k) throws ExecutionException;
}
