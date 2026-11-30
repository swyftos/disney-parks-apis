package com.disney.wdpro.ma.orion.domain.repositories.eligibility.di;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionEligibilityRepositoryModule_ProvideOrionEligibilityRepositoryFactory implements e<OrionEligibilityRepository> {
    private final OrionEligibilityRepositoryModule module;
    private final j<OrionEligibilityRepositoryImpl> repositoryProvider;

    private OrionEligibilityRepositoryModule_ProvideOrionEligibilityRepositoryFactory(OrionEligibilityRepositoryModule orionEligibilityRepositoryModule, j<OrionEligibilityRepositoryImpl> jVar) {
        this.module = orionEligibilityRepositoryModule;
        this.repositoryProvider = jVar;
    }

    public static OrionEligibilityRepositoryModule_ProvideOrionEligibilityRepositoryFactory create(OrionEligibilityRepositoryModule orionEligibilityRepositoryModule, j<OrionEligibilityRepositoryImpl> jVar) {
        return new OrionEligibilityRepositoryModule_ProvideOrionEligibilityRepositoryFactory(orionEligibilityRepositoryModule, jVar);
    }

    public static OrionEligibilityRepository provideOrionEligibilityRepository(OrionEligibilityRepositoryModule orionEligibilityRepositoryModule, OrionEligibilityRepositoryImpl orionEligibilityRepositoryImpl) {
        return (OrionEligibilityRepository) i.e(orionEligibilityRepositoryModule.provideOrionEligibilityRepository(orionEligibilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibilityRepository m28get() {
        return provideOrionEligibilityRepository(this.module, (OrionEligibilityRepositoryImpl) this.repositoryProvider.get());
    }
}
