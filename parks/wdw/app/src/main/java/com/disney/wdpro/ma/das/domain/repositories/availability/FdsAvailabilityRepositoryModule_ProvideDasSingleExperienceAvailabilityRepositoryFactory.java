package com.disney.wdpro.ma.das.domain.repositories.availability;

import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class FdsAvailabilityRepositoryModule_ProvideDasSingleExperienceAvailabilityRepositoryFactory implements e<DasSingleExperienceAvailabilityRepository> {
    private final j<DasSingleExperienceAvailabilityRepositoryImpl> dasSingleExperienceAvailabilityRepositoryImplProvider;
    private final FdsAvailabilityRepositoryModule module;

    private FdsAvailabilityRepositoryModule_ProvideDasSingleExperienceAvailabilityRepositoryFactory(FdsAvailabilityRepositoryModule fdsAvailabilityRepositoryModule, j<DasSingleExperienceAvailabilityRepositoryImpl> jVar) {
        this.module = fdsAvailabilityRepositoryModule;
        this.dasSingleExperienceAvailabilityRepositoryImplProvider = jVar;
    }

    public static FdsAvailabilityRepositoryModule_ProvideDasSingleExperienceAvailabilityRepositoryFactory create(FdsAvailabilityRepositoryModule fdsAvailabilityRepositoryModule, j<DasSingleExperienceAvailabilityRepositoryImpl> jVar) {
        return new FdsAvailabilityRepositoryModule_ProvideDasSingleExperienceAvailabilityRepositoryFactory(fdsAvailabilityRepositoryModule, jVar);
    }

    public static DasSingleExperienceAvailabilityRepository provideDasSingleExperienceAvailabilityRepository(FdsAvailabilityRepositoryModule fdsAvailabilityRepositoryModule, DasSingleExperienceAvailabilityRepositoryImpl dasSingleExperienceAvailabilityRepositoryImpl) {
        return (DasSingleExperienceAvailabilityRepository) i.e(fdsAvailabilityRepositoryModule.provideDasSingleExperienceAvailabilityRepository(dasSingleExperienceAvailabilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasSingleExperienceAvailabilityRepository m254get() {
        return provideDasSingleExperienceAvailabilityRepository(this.module, (DasSingleExperienceAvailabilityRepositoryImpl) this.dasSingleExperienceAvailabilityRepositoryImplProvider.get());
    }
}
