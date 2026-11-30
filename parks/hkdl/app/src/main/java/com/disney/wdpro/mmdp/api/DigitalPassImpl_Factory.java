package com.disney.wdpro.mmdp.api;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionCache;
import com.disney.wdpro.mmdp.data.task.executor.MmdpAppStartupTaskExecutor;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsDigitalPassEnabledForAppVersionUseCase;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsEnrollmentStatusApiEnabledUseCase;
import com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpGetGuestEligibilityInformation;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class DigitalPassImpl_Factory implements e<DigitalPassImpl> {
    private final j<MmdpAppStartupTaskExecutor> appStartupTaskExecutorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MmdpEnrollmentFlowCompletionCache> enrollmentFlowCompletionCacheProvider;
    private final j<MmdpIsDigitalPassEnabledForAppVersionUseCase> getDigitalPassEnabledForAppVersionProvider;
    private final j<MmdpGetGuestEligibilityInformation> getGuestEligibilityInformationProvider;
    private final j<MmdpIsEnrollmentStatusApiEnabledUseCase> isEnrollmentStatusApiEnabledUseCaseProvider;

    private DigitalPassImpl_Factory(j<MmdpGetGuestEligibilityInformation> jVar, j<MmdpEnrollmentFlowCompletionCache> jVar2, j<AuthenticationManager> jVar3, j<MmdpAppStartupTaskExecutor> jVar4, j<MmdpIsDigitalPassEnabledForAppVersionUseCase> jVar5, j<MmdpIsEnrollmentStatusApiEnabledUseCase> jVar6) {
        this.getGuestEligibilityInformationProvider = jVar;
        this.enrollmentFlowCompletionCacheProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.appStartupTaskExecutorProvider = jVar4;
        this.getDigitalPassEnabledForAppVersionProvider = jVar5;
        this.isEnrollmentStatusApiEnabledUseCaseProvider = jVar6;
    }

    public static DigitalPassImpl_Factory create(j<MmdpGetGuestEligibilityInformation> jVar, j<MmdpEnrollmentFlowCompletionCache> jVar2, j<AuthenticationManager> jVar3, j<MmdpAppStartupTaskExecutor> jVar4, j<MmdpIsDigitalPassEnabledForAppVersionUseCase> jVar5, j<MmdpIsEnrollmentStatusApiEnabledUseCase> jVar6) {
        return new DigitalPassImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static DigitalPassImpl newInstance(MmdpGetGuestEligibilityInformation mmdpGetGuestEligibilityInformation, MmdpEnrollmentFlowCompletionCache mmdpEnrollmentFlowCompletionCache, AuthenticationManager authenticationManager, MmdpAppStartupTaskExecutor mmdpAppStartupTaskExecutor, MmdpIsDigitalPassEnabledForAppVersionUseCase mmdpIsDigitalPassEnabledForAppVersionUseCase, MmdpIsEnrollmentStatusApiEnabledUseCase mmdpIsEnrollmentStatusApiEnabledUseCase) {
        return new DigitalPassImpl(mmdpGetGuestEligibilityInformation, mmdpEnrollmentFlowCompletionCache, authenticationManager, mmdpAppStartupTaskExecutor, mmdpIsDigitalPassEnabledForAppVersionUseCase, mmdpIsEnrollmentStatusApiEnabledUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DigitalPassImpl m11get() {
        return newInstance((MmdpGetGuestEligibilityInformation) this.getGuestEligibilityInformationProvider.get(), (MmdpEnrollmentFlowCompletionCache) this.enrollmentFlowCompletionCacheProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MmdpAppStartupTaskExecutor) this.appStartupTaskExecutorProvider.get(), (MmdpIsDigitalPassEnabledForAppVersionUseCase) this.getDigitalPassEnabledForAppVersionProvider.get(), (MmdpIsEnrollmentStatusApiEnabledUseCase) this.isEnrollmentStatusApiEnabledUseCaseProvider.get());
    }
}
