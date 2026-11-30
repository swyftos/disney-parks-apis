package com.disney.wdpro.ma.das.api;

import com.disney.wdpro.ma.das.api.config.DasApiConfigProviderImpl;
import com.disney.wdpro.ma.das.api.usecases.FdsCachedGetUserEligibilityUseCase;
import com.disney.wdpro.ma.das.api.usecases.FdsGetAvailableFacilitiesUseCase;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderScreenContentRepository;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.cache.FdsUserEligibilityCache;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasApiImpl_Factory implements e<DasApiImpl> {
    private final j<DasApiConfigProviderImpl> configProviderImplProvider;
    private final j<FdsGetAvailableFacilitiesUseCase> getAvailableFacilitiesUseCaseProvider;
    private final j<FdsCachedGetUserEligibilityUseCase> getUserEligibilityUseCaseProvider;
    private final j<FdsFinderScreenContentRepository> screenContentProvider;
    private final j<FdsUserEligibilityCache> userEligibilityCacheProvider;

    private DasApiImpl_Factory(j<DasApiConfigProviderImpl> jVar, j<FdsFinderScreenContentRepository> jVar2, j<FdsCachedGetUserEligibilityUseCase> jVar3, j<FdsGetAvailableFacilitiesUseCase> jVar4, j<FdsUserEligibilityCache> jVar5) {
        this.configProviderImplProvider = jVar;
        this.screenContentProvider = jVar2;
        this.getUserEligibilityUseCaseProvider = jVar3;
        this.getAvailableFacilitiesUseCaseProvider = jVar4;
        this.userEligibilityCacheProvider = jVar5;
    }

    public static DasApiImpl_Factory create(j<DasApiConfigProviderImpl> jVar, j<FdsFinderScreenContentRepository> jVar2, j<FdsCachedGetUserEligibilityUseCase> jVar3, j<FdsGetAvailableFacilitiesUseCase> jVar4, j<FdsUserEligibilityCache> jVar5) {
        return new DasApiImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DasApiImpl newInstance(DasApiConfigProviderImpl dasApiConfigProviderImpl, FdsFinderScreenContentRepository fdsFinderScreenContentRepository, FdsCachedGetUserEligibilityUseCase fdsCachedGetUserEligibilityUseCase, FdsGetAvailableFacilitiesUseCase fdsGetAvailableFacilitiesUseCase, FdsUserEligibilityCache fdsUserEligibilityCache) {
        return new DasApiImpl(dasApiConfigProviderImpl, fdsFinderScreenContentRepository, fdsCachedGetUserEligibilityUseCase, fdsGetAvailableFacilitiesUseCase, fdsUserEligibilityCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasApiImpl m3get() {
        return newInstance((DasApiConfigProviderImpl) this.configProviderImplProvider.get(), (FdsFinderScreenContentRepository) this.screenContentProvider.get(), (FdsCachedGetUserEligibilityUseCase) this.getUserEligibilityUseCaseProvider.get(), (FdsGetAvailableFacilitiesUseCase) this.getAvailableFacilitiesUseCaseProvider.get(), (FdsUserEligibilityCache) this.userEligibilityCacheProvider.get());
    }
}
