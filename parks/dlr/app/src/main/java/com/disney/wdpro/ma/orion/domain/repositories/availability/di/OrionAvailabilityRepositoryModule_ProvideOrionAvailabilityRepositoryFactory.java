package com.disney.wdpro.ma.orion.domain.repositories.availability.di;

import com.disney.wdpro.ma.orion.domain.repositories.availability.OrionAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.availability.OrionAvailabilityRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionAvailabilityRepositoryModule_ProvideOrionAvailabilityRepositoryFactory implements e<OrionAvailabilityRepository> {
    private final OrionAvailabilityRepositoryModule module;
    private final j<OrionAvailabilityRepositoryImpl> repositoryProvider;

    private OrionAvailabilityRepositoryModule_ProvideOrionAvailabilityRepositoryFactory(OrionAvailabilityRepositoryModule orionAvailabilityRepositoryModule, j<OrionAvailabilityRepositoryImpl> jVar) {
        this.module = orionAvailabilityRepositoryModule;
        this.repositoryProvider = jVar;
    }

    public static OrionAvailabilityRepositoryModule_ProvideOrionAvailabilityRepositoryFactory create(OrionAvailabilityRepositoryModule orionAvailabilityRepositoryModule, j<OrionAvailabilityRepositoryImpl> jVar) {
        return new OrionAvailabilityRepositoryModule_ProvideOrionAvailabilityRepositoryFactory(orionAvailabilityRepositoryModule, jVar);
    }

    public static OrionAvailabilityRepository provideOrionAvailabilityRepository(OrionAvailabilityRepositoryModule orionAvailabilityRepositoryModule, OrionAvailabilityRepositoryImpl orionAvailabilityRepositoryImpl) {
        return (OrionAvailabilityRepository) i.e(orionAvailabilityRepositoryModule.provideOrionAvailabilityRepository(orionAvailabilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionAvailabilityRepository m5get() {
        return provideOrionAvailabilityRepository(this.module, (OrionAvailabilityRepositoryImpl) this.repositoryProvider.get());
    }
}
