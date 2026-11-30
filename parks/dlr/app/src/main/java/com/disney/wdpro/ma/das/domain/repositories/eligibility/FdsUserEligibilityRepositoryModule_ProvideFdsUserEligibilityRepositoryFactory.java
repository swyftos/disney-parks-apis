package com.disney.wdpro.ma.das.domain.repositories.eligibility;

import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class FdsUserEligibilityRepositoryModule_ProvideFdsUserEligibilityRepositoryFactory implements e<DasUserEligibilityRepository> {
    private final j<DasUserEligibilityRepositoryImpl> dasUserEligibilityRepositoryImplProvider;
    private final FdsUserEligibilityRepositoryModule module;

    private FdsUserEligibilityRepositoryModule_ProvideFdsUserEligibilityRepositoryFactory(FdsUserEligibilityRepositoryModule fdsUserEligibilityRepositoryModule, j<DasUserEligibilityRepositoryImpl> jVar) {
        this.module = fdsUserEligibilityRepositoryModule;
        this.dasUserEligibilityRepositoryImplProvider = jVar;
    }

    public static FdsUserEligibilityRepositoryModule_ProvideFdsUserEligibilityRepositoryFactory create(FdsUserEligibilityRepositoryModule fdsUserEligibilityRepositoryModule, j<DasUserEligibilityRepositoryImpl> jVar) {
        return new FdsUserEligibilityRepositoryModule_ProvideFdsUserEligibilityRepositoryFactory(fdsUserEligibilityRepositoryModule, jVar);
    }

    public static DasUserEligibilityRepository provideFdsUserEligibilityRepository(FdsUserEligibilityRepositoryModule fdsUserEligibilityRepositoryModule, DasUserEligibilityRepositoryImpl dasUserEligibilityRepositoryImpl) {
        return (DasUserEligibilityRepository) i.e(fdsUserEligibilityRepositoryModule.provideFdsUserEligibilityRepository(dasUserEligibilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasUserEligibilityRepository m266get() {
        return provideFdsUserEligibilityRepository(this.module, (DasUserEligibilityRepositoryImpl) this.dasUserEligibilityRepositoryImplProvider.get());
    }
}
