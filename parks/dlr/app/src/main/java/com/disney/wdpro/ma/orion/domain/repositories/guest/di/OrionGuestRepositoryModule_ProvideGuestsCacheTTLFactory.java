package com.disney.wdpro.ma.orion.domain.repositories.guest.di;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGuestRepositoryModule_ProvideGuestsCacheTTLFactory implements e<Long> {
    private final OrionGuestRepositoryModule module;

    private OrionGuestRepositoryModule_ProvideGuestsCacheTTLFactory(OrionGuestRepositoryModule orionGuestRepositoryModule) {
        this.module = orionGuestRepositoryModule;
    }

    public static OrionGuestRepositoryModule_ProvideGuestsCacheTTLFactory create(OrionGuestRepositoryModule orionGuestRepositoryModule) {
        return new OrionGuestRepositoryModule_ProvideGuestsCacheTTLFactory(orionGuestRepositoryModule);
    }

    public static long provideGuestsCacheTTL(OrionGuestRepositoryModule orionGuestRepositoryModule) {
        return orionGuestRepositoryModule.provideGuestsCacheTTL();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Long m43get() {
        return Long.valueOf(provideGuestsCacheTTL(this.module));
    }
}
