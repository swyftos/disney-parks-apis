package com.disney.wdpro.ma.orion.domain.repositories.tipboard.di;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionTipboardRepositoryModule_ProvidesTipboardExperienceRepositoryFactory implements e<OrionTipBoardExperiencesAvailabilityRepository> {
    private final OrionTipboardRepositoryModule module;
    private final j<OrionTipBoardExperiencesAvailabilityRepositoryImpl> repositoryProvider;

    private OrionTipboardRepositoryModule_ProvidesTipboardExperienceRepositoryFactory(OrionTipboardRepositoryModule orionTipboardRepositoryModule, j<OrionTipBoardExperiencesAvailabilityRepositoryImpl> jVar) {
        this.module = orionTipboardRepositoryModule;
        this.repositoryProvider = jVar;
    }

    public static OrionTipboardRepositoryModule_ProvidesTipboardExperienceRepositoryFactory create(OrionTipboardRepositoryModule orionTipboardRepositoryModule, j<OrionTipBoardExperiencesAvailabilityRepositoryImpl> jVar) {
        return new OrionTipboardRepositoryModule_ProvidesTipboardExperienceRepositoryFactory(orionTipboardRepositoryModule, jVar);
    }

    public static OrionTipBoardExperiencesAvailabilityRepository providesTipboardExperienceRepository(OrionTipboardRepositoryModule orionTipboardRepositoryModule, OrionTipBoardExperiencesAvailabilityRepositoryImpl orionTipBoardExperiencesAvailabilityRepositoryImpl) {
        return (OrionTipBoardExperiencesAvailabilityRepository) i.e(orionTipboardRepositoryModule.providesTipboardExperienceRepository(orionTipBoardExperiencesAvailabilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTipBoardExperiencesAvailabilityRepository m101get() {
        return providesTipboardExperienceRepository(this.module, (OrionTipBoardExperiencesAvailabilityRepositoryImpl) this.repositoryProvider.get());
    }
}
