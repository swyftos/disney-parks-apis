package com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.di;

import com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.OrionEligibleExperiencesRepository;
import com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.OrionEligibleExperiencesRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionEligibleExperiencesRepositoryModule_ProvideEligibleExperiencesRepositoryFactory implements e<OrionEligibleExperiencesRepository> {
    private final j<OrionEligibleExperiencesRepositoryImpl> implProvider;
    private final OrionEligibleExperiencesRepositoryModule module;

    private OrionEligibleExperiencesRepositoryModule_ProvideEligibleExperiencesRepositoryFactory(OrionEligibleExperiencesRepositoryModule orionEligibleExperiencesRepositoryModule, j<OrionEligibleExperiencesRepositoryImpl> jVar) {
        this.module = orionEligibleExperiencesRepositoryModule;
        this.implProvider = jVar;
    }

    public static OrionEligibleExperiencesRepositoryModule_ProvideEligibleExperiencesRepositoryFactory create(OrionEligibleExperiencesRepositoryModule orionEligibleExperiencesRepositoryModule, j<OrionEligibleExperiencesRepositoryImpl> jVar) {
        return new OrionEligibleExperiencesRepositoryModule_ProvideEligibleExperiencesRepositoryFactory(orionEligibleExperiencesRepositoryModule, jVar);
    }

    public static OrionEligibleExperiencesRepository provideEligibleExperiencesRepository(OrionEligibleExperiencesRepositoryModule orionEligibleExperiencesRepositoryModule, OrionEligibleExperiencesRepositoryImpl orionEligibleExperiencesRepositoryImpl) {
        return (OrionEligibleExperiencesRepository) i.e(orionEligibleExperiencesRepositoryModule.provideEligibleExperiencesRepository(orionEligibleExperiencesRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesRepository m30get() {
        return provideEligibleExperiencesRepository(this.module, (OrionEligibleExperiencesRepositoryImpl) this.implProvider.get());
    }
}
