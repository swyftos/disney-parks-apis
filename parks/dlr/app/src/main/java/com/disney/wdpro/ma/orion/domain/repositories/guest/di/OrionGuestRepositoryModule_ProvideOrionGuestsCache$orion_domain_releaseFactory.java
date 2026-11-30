package com.disney.wdpro.ma.orion.domain.repositories.guest.di;

import com.disney.wdpro.ma.orion.domain.repositories.guest.cache.OrionGuestsCache;
import com.disney.wdpro.ma.orion.domain.repositories.guest.cache.OrionInMemoryGuestsCache;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGuestRepositoryModule_ProvideOrionGuestsCache$orion_domain_releaseFactory implements e<OrionGuestsCache> {
    private final j<OrionInMemoryGuestsCache> inMemoryGuestsCacheProvider;
    private final OrionGuestRepositoryModule module;

    private OrionGuestRepositoryModule_ProvideOrionGuestsCache$orion_domain_releaseFactory(OrionGuestRepositoryModule orionGuestRepositoryModule, j<OrionInMemoryGuestsCache> jVar) {
        this.module = orionGuestRepositoryModule;
        this.inMemoryGuestsCacheProvider = jVar;
    }

    public static OrionGuestRepositoryModule_ProvideOrionGuestsCache$orion_domain_releaseFactory create(OrionGuestRepositoryModule orionGuestRepositoryModule, j<OrionInMemoryGuestsCache> jVar) {
        return new OrionGuestRepositoryModule_ProvideOrionGuestsCache$orion_domain_releaseFactory(orionGuestRepositoryModule, jVar);
    }

    public static OrionGuestsCache provideOrionGuestsCache$orion_domain_release(OrionGuestRepositoryModule orionGuestRepositoryModule, OrionInMemoryGuestsCache orionInMemoryGuestsCache) {
        return (OrionGuestsCache) i.e(orionGuestRepositoryModule.provideOrionGuestsCache$orion_domain_release(orionInMemoryGuestsCache));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestsCache m44get() {
        return provideOrionGuestsCache$orion_domain_release(this.module, (OrionInMemoryGuestsCache) this.inMemoryGuestsCacheProvider.get());
    }
}
