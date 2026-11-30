package com.disney.wdpro.ma.orion.domain.repositories.offer.di;

import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepository;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionOfferRepositoryModule_ProvideOfferRepositoryFactory implements e<OrionOfferRepository> {
    private final OrionOfferRepositoryModule module;
    private final j<OrionOfferRepositoryImpl> repositoryProvider;

    private OrionOfferRepositoryModule_ProvideOfferRepositoryFactory(OrionOfferRepositoryModule orionOfferRepositoryModule, j<OrionOfferRepositoryImpl> jVar) {
        this.module = orionOfferRepositoryModule;
        this.repositoryProvider = jVar;
    }

    public static OrionOfferRepositoryModule_ProvideOfferRepositoryFactory create(OrionOfferRepositoryModule orionOfferRepositoryModule, j<OrionOfferRepositoryImpl> jVar) {
        return new OrionOfferRepositoryModule_ProvideOfferRepositoryFactory(orionOfferRepositoryModule, jVar);
    }

    public static OrionOfferRepository provideOfferRepository(OrionOfferRepositoryModule orionOfferRepositoryModule, OrionOfferRepositoryImpl orionOfferRepositoryImpl) {
        return (OrionOfferRepository) i.e(orionOfferRepositoryModule.provideOfferRepository(orionOfferRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOfferRepository m64get() {
        return provideOfferRepository(this.module, (OrionOfferRepositoryImpl) this.repositoryProvider.get());
    }
}
