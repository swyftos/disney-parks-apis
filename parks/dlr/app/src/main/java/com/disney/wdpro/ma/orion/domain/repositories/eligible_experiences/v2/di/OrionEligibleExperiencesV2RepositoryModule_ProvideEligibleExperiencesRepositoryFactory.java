package com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.v2.di;

import com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.v2.OrionEligibleExperiencesRepositoryV2;
import com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.v2.OrionEligibleExperiencesRepositoryV2Impl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionEligibleExperiencesV2RepositoryModule_ProvideEligibleExperiencesRepositoryFactory implements e<OrionEligibleExperiencesRepositoryV2> {
    private final OrionEligibleExperiencesV2RepositoryModule module;
    private final j<OrionEligibleExperiencesRepositoryV2Impl> orionEligibleExperienceRepositoryImplProvider;

    private OrionEligibleExperiencesV2RepositoryModule_ProvideEligibleExperiencesRepositoryFactory(OrionEligibleExperiencesV2RepositoryModule orionEligibleExperiencesV2RepositoryModule, j<OrionEligibleExperiencesRepositoryV2Impl> jVar) {
        this.module = orionEligibleExperiencesV2RepositoryModule;
        this.orionEligibleExperienceRepositoryImplProvider = jVar;
    }

    public static OrionEligibleExperiencesV2RepositoryModule_ProvideEligibleExperiencesRepositoryFactory create(OrionEligibleExperiencesV2RepositoryModule orionEligibleExperiencesV2RepositoryModule, j<OrionEligibleExperiencesRepositoryV2Impl> jVar) {
        return new OrionEligibleExperiencesV2RepositoryModule_ProvideEligibleExperiencesRepositoryFactory(orionEligibleExperiencesV2RepositoryModule, jVar);
    }

    public static OrionEligibleExperiencesRepositoryV2 provideEligibleExperiencesRepository(OrionEligibleExperiencesV2RepositoryModule orionEligibleExperiencesV2RepositoryModule, OrionEligibleExperiencesRepositoryV2Impl orionEligibleExperiencesRepositoryV2Impl) {
        return (OrionEligibleExperiencesRepositoryV2) i.e(orionEligibleExperiencesV2RepositoryModule.provideEligibleExperiencesRepository(orionEligibleExperiencesRepositoryV2Impl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesRepositoryV2 m32get() {
        return provideEligibleExperiencesRepository(this.module, (OrionEligibleExperiencesRepositoryV2Impl) this.orionEligibleExperienceRepositoryImplProvider.get());
    }
}
