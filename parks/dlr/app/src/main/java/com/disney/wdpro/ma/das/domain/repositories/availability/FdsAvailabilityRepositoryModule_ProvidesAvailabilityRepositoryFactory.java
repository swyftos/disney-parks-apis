package com.disney.wdpro.ma.das.domain.repositories.availability;

import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class FdsAvailabilityRepositoryModule_ProvidesAvailabilityRepositoryFactory implements e<FdsExperienceAvailabilityRepository> {
    private final j<FdsExperienceAvailabilityRepositoryImpl> availabilityRepositoryImplProvider;
    private final FdsAvailabilityRepositoryModule module;

    private FdsAvailabilityRepositoryModule_ProvidesAvailabilityRepositoryFactory(FdsAvailabilityRepositoryModule fdsAvailabilityRepositoryModule, j<FdsExperienceAvailabilityRepositoryImpl> jVar) {
        this.module = fdsAvailabilityRepositoryModule;
        this.availabilityRepositoryImplProvider = jVar;
    }

    public static FdsAvailabilityRepositoryModule_ProvidesAvailabilityRepositoryFactory create(FdsAvailabilityRepositoryModule fdsAvailabilityRepositoryModule, j<FdsExperienceAvailabilityRepositoryImpl> jVar) {
        return new FdsAvailabilityRepositoryModule_ProvidesAvailabilityRepositoryFactory(fdsAvailabilityRepositoryModule, jVar);
    }

    public static FdsExperienceAvailabilityRepository providesAvailabilityRepository(FdsAvailabilityRepositoryModule fdsAvailabilityRepositoryModule, FdsExperienceAvailabilityRepositoryImpl fdsExperienceAvailabilityRepositoryImpl) {
        return (FdsExperienceAvailabilityRepository) i.e(fdsAvailabilityRepositoryModule.providesAvailabilityRepository(fdsExperienceAvailabilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FdsExperienceAvailabilityRepository m255get() {
        return providesAvailabilityRepository(this.module, (FdsExperienceAvailabilityRepositoryImpl) this.availabilityRepositoryImplProvider.get());
    }
}
