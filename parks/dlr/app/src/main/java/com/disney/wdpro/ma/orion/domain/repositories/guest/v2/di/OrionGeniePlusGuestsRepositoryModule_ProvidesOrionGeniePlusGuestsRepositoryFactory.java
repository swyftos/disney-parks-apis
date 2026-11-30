package com.disney.wdpro.ma.orion.domain.repositories.guest.v2.di;

import com.disney.wdpro.ma.orion.domain.repositories.guest.v2.OrionGeniePlusGuestsRepository;
import com.disney.wdpro.ma.orion.domain.repositories.guest.v2.OrionGeniePlusGuestsRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusGuestsRepositoryModule_ProvidesOrionGeniePlusGuestsRepositoryFactory implements e<OrionGeniePlusGuestsRepository> {
    private final OrionGeniePlusGuestsRepositoryModule module;
    private final j<OrionGeniePlusGuestsRepositoryImpl> repositoryProvider;

    private OrionGeniePlusGuestsRepositoryModule_ProvidesOrionGeniePlusGuestsRepositoryFactory(OrionGeniePlusGuestsRepositoryModule orionGeniePlusGuestsRepositoryModule, j<OrionGeniePlusGuestsRepositoryImpl> jVar) {
        this.module = orionGeniePlusGuestsRepositoryModule;
        this.repositoryProvider = jVar;
    }

    public static OrionGeniePlusGuestsRepositoryModule_ProvidesOrionGeniePlusGuestsRepositoryFactory create(OrionGeniePlusGuestsRepositoryModule orionGeniePlusGuestsRepositoryModule, j<OrionGeniePlusGuestsRepositoryImpl> jVar) {
        return new OrionGeniePlusGuestsRepositoryModule_ProvidesOrionGeniePlusGuestsRepositoryFactory(orionGeniePlusGuestsRepositoryModule, jVar);
    }

    public static OrionGeniePlusGuestsRepository providesOrionGeniePlusGuestsRepository(OrionGeniePlusGuestsRepositoryModule orionGeniePlusGuestsRepositoryModule, OrionGeniePlusGuestsRepositoryImpl orionGeniePlusGuestsRepositoryImpl) {
        return (OrionGeniePlusGuestsRepository) i.e(orionGeniePlusGuestsRepositoryModule.providesOrionGeniePlusGuestsRepository(orionGeniePlusGuestsRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusGuestsRepository m54get() {
        return providesOrionGeniePlusGuestsRepository(this.module, (OrionGeniePlusGuestsRepositoryImpl) this.repositoryProvider.get());
    }
}
