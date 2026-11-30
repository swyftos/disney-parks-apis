package com.disney.wdpro.ma.orion.domain.repositories.guest.di;

import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepository;
import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGuestRepositoryModule_ProvidesOrionGuestRepositoryFactory implements e<OrionGuestsRepository> {
    private final OrionGuestRepositoryModule module;
    private final j<OrionGuestsRepositoryImpl> repositoryProvider;

    private OrionGuestRepositoryModule_ProvidesOrionGuestRepositoryFactory(OrionGuestRepositoryModule orionGuestRepositoryModule, j<OrionGuestsRepositoryImpl> jVar) {
        this.module = orionGuestRepositoryModule;
        this.repositoryProvider = jVar;
    }

    public static OrionGuestRepositoryModule_ProvidesOrionGuestRepositoryFactory create(OrionGuestRepositoryModule orionGuestRepositoryModule, j<OrionGuestsRepositoryImpl> jVar) {
        return new OrionGuestRepositoryModule_ProvidesOrionGuestRepositoryFactory(orionGuestRepositoryModule, jVar);
    }

    public static OrionGuestsRepository providesOrionGuestRepository(OrionGuestRepositoryModule orionGuestRepositoryModule, OrionGuestsRepositoryImpl orionGuestsRepositoryImpl) {
        return (OrionGuestsRepository) i.e(orionGuestRepositoryModule.providesOrionGuestRepository(orionGuestsRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestsRepository m46get() {
        return providesOrionGuestRepository(this.module, (OrionGuestsRepositoryImpl) this.repositoryProvider.get());
    }
}
