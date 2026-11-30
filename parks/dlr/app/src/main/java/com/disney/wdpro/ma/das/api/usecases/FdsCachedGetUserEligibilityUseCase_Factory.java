package com.disney.wdpro.ma.das.api.usecases;

import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderScreenContentRepository;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.DasUserEligibilityRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class FdsCachedGetUserEligibilityUseCase_Factory implements e<FdsCachedGetUserEligibilityUseCase> {
    private final j<DasUserEligibilityRepository> eligibilityRepositoryProvider;
    private final j<FdsFinderScreenContentRepository> screenContentRepositoryProvider;

    private FdsCachedGetUserEligibilityUseCase_Factory(j<DasUserEligibilityRepository> jVar, j<FdsFinderScreenContentRepository> jVar2) {
        this.eligibilityRepositoryProvider = jVar;
        this.screenContentRepositoryProvider = jVar2;
    }

    public static FdsCachedGetUserEligibilityUseCase_Factory create(j<DasUserEligibilityRepository> jVar, j<FdsFinderScreenContentRepository> jVar2) {
        return new FdsCachedGetUserEligibilityUseCase_Factory(jVar, jVar2);
    }

    public static FdsCachedGetUserEligibilityUseCase newInstance(DasUserEligibilityRepository dasUserEligibilityRepository, FdsFinderScreenContentRepository fdsFinderScreenContentRepository) {
        return new FdsCachedGetUserEligibilityUseCase(dasUserEligibilityRepository, fdsFinderScreenContentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FdsCachedGetUserEligibilityUseCase m6get() {
        return newInstance((DasUserEligibilityRepository) this.eligibilityRepositoryProvider.get(), (FdsFinderScreenContentRepository) this.screenContentRepositoryProvider.get());
    }
}
