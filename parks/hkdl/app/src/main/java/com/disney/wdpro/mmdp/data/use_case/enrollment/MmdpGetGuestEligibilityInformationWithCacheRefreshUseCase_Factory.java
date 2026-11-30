package com.disney.wdpro.mmdp.data.use_case.enrollment;

import com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpEligibilityInformationRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase_Factory implements e<MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase> {
    private final j<Long> cacheTtlInMillisProvider;
    private final j<MmdpEligibilityInformationRepository> eligibilityInformationRepositoryProvider;

    private MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase_Factory(j<MmdpEligibilityInformationRepository> jVar, j<Long> jVar2) {
        this.eligibilityInformationRepositoryProvider = jVar;
        this.cacheTtlInMillisProvider = jVar2;
    }

    public static MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase_Factory create(j<MmdpEligibilityInformationRepository> jVar, j<Long> jVar2) {
        return new MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase_Factory(jVar, jVar2);
    }

    public static MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase newInstance(MmdpEligibilityInformationRepository mmdpEligibilityInformationRepository, Long l) {
        return new MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase(mmdpEligibilityInformationRepository, l);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase m129get() {
        return newInstance((MmdpEligibilityInformationRepository) this.eligibilityInformationRepositoryProvider.get(), (Long) this.cacheTtlInMillisProvider.get());
    }
}
