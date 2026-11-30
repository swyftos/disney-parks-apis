package com.disney.wdpro.ma.orion.domain.repositories.guest.cache;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionInMemoryGuestsCache_Factory implements e<OrionInMemoryGuestsCache> {
    private final j<Long> ttlInSecondsProvider;

    private OrionInMemoryGuestsCache_Factory(j<Long> jVar) {
        this.ttlInSecondsProvider = jVar;
    }

    public static OrionInMemoryGuestsCache_Factory create(j<Long> jVar) {
        return new OrionInMemoryGuestsCache_Factory(jVar);
    }

    public static OrionInMemoryGuestsCache newInstance(long j) {
        return new OrionInMemoryGuestsCache(j);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionInMemoryGuestsCache m42get() {
        return newInstance(((Long) this.ttlInSecondsProvider.get()).longValue());
    }
}
