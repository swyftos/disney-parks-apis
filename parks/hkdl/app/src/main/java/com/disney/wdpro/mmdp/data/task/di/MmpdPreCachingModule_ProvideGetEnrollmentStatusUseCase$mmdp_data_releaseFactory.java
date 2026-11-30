package com.disney.wdpro.mmdp.data.task.di;

import com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpGetGuestEligibilityInformation;
import com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmpdPreCachingModule_ProvideGetEnrollmentStatusUseCase$mmdp_data_releaseFactory implements e<MmdpGetGuestEligibilityInformation> {
    private final j<MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase> implProvider;
    private final MmpdPreCachingModule module;

    private MmpdPreCachingModule_ProvideGetEnrollmentStatusUseCase$mmdp_data_releaseFactory(MmpdPreCachingModule mmpdPreCachingModule, j<MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase> jVar) {
        this.module = mmpdPreCachingModule;
        this.implProvider = jVar;
    }

    public static MmpdPreCachingModule_ProvideGetEnrollmentStatusUseCase$mmdp_data_releaseFactory create(MmpdPreCachingModule mmpdPreCachingModule, j<MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase> jVar) {
        return new MmpdPreCachingModule_ProvideGetEnrollmentStatusUseCase$mmdp_data_releaseFactory(mmpdPreCachingModule, jVar);
    }

    public static MmdpGetGuestEligibilityInformation provideGetEnrollmentStatusUseCase$mmdp_data_release(MmpdPreCachingModule mmpdPreCachingModule, MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase mmdpGetGuestEligibilityInformationWithCacheRefreshUseCase) {
        return (MmdpGetGuestEligibilityInformation) i.e(mmpdPreCachingModule.provideGetEnrollmentStatusUseCase$mmdp_data_release(mmdpGetGuestEligibilityInformationWithCacheRefreshUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpGetGuestEligibilityInformation m120get() {
        return provideGetEnrollmentStatusUseCase$mmdp_data_release(this.module, (MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase) this.implProvider.get());
    }
}
