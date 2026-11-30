package com.disney.wdpro.ma.orion.domain.cache;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MAOrionInMemoryCacheImpl_Factory<T> implements e<MAOrionInMemoryCacheImpl<T>> {
    private final j<Long> ttlInSecondsProvider;

    private MAOrionInMemoryCacheImpl_Factory(j<Long> jVar) {
        this.ttlInSecondsProvider = jVar;
    }

    public static <T> MAOrionInMemoryCacheImpl_Factory<T> create(j<Long> jVar) {
        return new MAOrionInMemoryCacheImpl_Factory<>(jVar);
    }

    public static <T> MAOrionInMemoryCacheImpl<T> newInstance(long j) {
        return new MAOrionInMemoryCacheImpl<>(j);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAOrionInMemoryCacheImpl<T> m2get() {
        return newInstance(((Long) this.ttlInSecondsProvider.get()).longValue());
    }
}
