package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpCachedEligibilityInformationRepository;
import com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpEligibilityInformationRepository;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpGlobalDataRepositoriesModule_ProvideEnrollmentInformationRepository$mmdp_data_releaseFactory implements e<MmdpEligibilityInformationRepository> {
    private final j<MmdpCachedEligibilityInformationRepository> enrollmentInformationRepositoryProvider;
    private final MmdpGlobalDataRepositoriesModule module;

    private MmdpGlobalDataRepositoriesModule_ProvideEnrollmentInformationRepository$mmdp_data_releaseFactory(MmdpGlobalDataRepositoriesModule mmdpGlobalDataRepositoriesModule, j<MmdpCachedEligibilityInformationRepository> jVar) {
        this.module = mmdpGlobalDataRepositoriesModule;
        this.enrollmentInformationRepositoryProvider = jVar;
    }

    public static MmdpGlobalDataRepositoriesModule_ProvideEnrollmentInformationRepository$mmdp_data_releaseFactory create(MmdpGlobalDataRepositoriesModule mmdpGlobalDataRepositoriesModule, j<MmdpCachedEligibilityInformationRepository> jVar) {
        return new MmdpGlobalDataRepositoriesModule_ProvideEnrollmentInformationRepository$mmdp_data_releaseFactory(mmdpGlobalDataRepositoriesModule, jVar);
    }

    public static MmdpEligibilityInformationRepository provideEnrollmentInformationRepository$mmdp_data_release(MmdpGlobalDataRepositoriesModule mmdpGlobalDataRepositoriesModule, MmdpCachedEligibilityInformationRepository mmdpCachedEligibilityInformationRepository) {
        return (MmdpEligibilityInformationRepository) i.e(mmdpGlobalDataRepositoriesModule.provideEnrollmentInformationRepository$mmdp_data_release(mmdpCachedEligibilityInformationRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpEligibilityInformationRepository m100get() {
        return provideEnrollmentInformationRepository$mmdp_data_release(this.module, (MmdpCachedEligibilityInformationRepository) this.enrollmentInformationRepositoryProvider.get());
    }
}
