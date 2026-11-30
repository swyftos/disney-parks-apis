package com.disney.wdpro.ma.das.domain.repositories.party_selection.di;

import com.disney.wdpro.ma.das.domain.repositories.party_selection.DasGuestEligibilityRepository;
import com.disney.wdpro.ma.das.domain.repositories.party_selection.DasGuestEligibilityRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasEligibilityRepositoryModule_ProvideDasGuestEligibilityRepositoryFactory implements e<DasGuestEligibilityRepository> {
    private final j<DasGuestEligibilityRepositoryImpl> dasGuestEligibilityRepositoryImplProvider;
    private final DasEligibilityRepositoryModule module;

    private DasEligibilityRepositoryModule_ProvideDasGuestEligibilityRepositoryFactory(DasEligibilityRepositoryModule dasEligibilityRepositoryModule, j<DasGuestEligibilityRepositoryImpl> jVar) {
        this.module = dasEligibilityRepositoryModule;
        this.dasGuestEligibilityRepositoryImplProvider = jVar;
    }

    public static DasEligibilityRepositoryModule_ProvideDasGuestEligibilityRepositoryFactory create(DasEligibilityRepositoryModule dasEligibilityRepositoryModule, j<DasGuestEligibilityRepositoryImpl> jVar) {
        return new DasEligibilityRepositoryModule_ProvideDasGuestEligibilityRepositoryFactory(dasEligibilityRepositoryModule, jVar);
    }

    public static DasGuestEligibilityRepository provideDasGuestEligibilityRepository(DasEligibilityRepositoryModule dasEligibilityRepositoryModule, DasGuestEligibilityRepositoryImpl dasGuestEligibilityRepositoryImpl) {
        return (DasGuestEligibilityRepository) i.e(dasEligibilityRepositoryModule.provideDasGuestEligibilityRepository(dasGuestEligibilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasGuestEligibilityRepository m281get() {
        return provideDasGuestEligibilityRepository(this.module, (DasGuestEligibilityRepositoryImpl) this.dasGuestEligibilityRepositoryImplProvider.get());
    }
}
