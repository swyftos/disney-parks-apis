package com.disney.wdpro.mmdp.data.repositories.enrollment;

import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentInformationCache;
import com.disney.wdpro.mmdp.data.endpoints.MmdpEnrollmentInformationService;
import com.disney.wdpro.mmdp.data.task.delegate.EnrollmentStatusRefreshTimeStampDelegate;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpCachedEligibilityInformationRepository_Factory implements e<MmdpCachedEligibilityInformationRepository> {
    private final j<MmdpEnrollmentInformationCache> enrollmentInformationCacheProvider;
    private final j<MmdpEnrollmentInformationService> enrollmentInformationServiceProvider;
    private final j<EnrollmentStatusRefreshTimeStampDelegate> lastCacheRefreshDelegateProvider;

    private MmdpCachedEligibilityInformationRepository_Factory(j<MmdpEnrollmentInformationService> jVar, j<MmdpEnrollmentInformationCache> jVar2, j<EnrollmentStatusRefreshTimeStampDelegate> jVar3) {
        this.enrollmentInformationServiceProvider = jVar;
        this.enrollmentInformationCacheProvider = jVar2;
        this.lastCacheRefreshDelegateProvider = jVar3;
    }

    public static MmdpCachedEligibilityInformationRepository_Factory create(j<MmdpEnrollmentInformationService> jVar, j<MmdpEnrollmentInformationCache> jVar2, j<EnrollmentStatusRefreshTimeStampDelegate> jVar3) {
        return new MmdpCachedEligibilityInformationRepository_Factory(jVar, jVar2, jVar3);
    }

    public static MmdpCachedEligibilityInformationRepository newInstance(MmdpEnrollmentInformationService mmdpEnrollmentInformationService, MmdpEnrollmentInformationCache mmdpEnrollmentInformationCache, EnrollmentStatusRefreshTimeStampDelegate enrollmentStatusRefreshTimeStampDelegate) {
        return new MmdpCachedEligibilityInformationRepository(mmdpEnrollmentInformationService, mmdpEnrollmentInformationCache, enrollmentStatusRefreshTimeStampDelegate);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpCachedEligibilityInformationRepository m112get() {
        return newInstance((MmdpEnrollmentInformationService) this.enrollmentInformationServiceProvider.get(), (MmdpEnrollmentInformationCache) this.enrollmentInformationCacheProvider.get(), (EnrollmentStatusRefreshTimeStampDelegate) this.lastCacheRefreshDelegateProvider.get());
    }
}
