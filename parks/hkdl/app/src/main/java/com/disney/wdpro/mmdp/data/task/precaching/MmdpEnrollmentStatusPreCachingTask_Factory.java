package com.disney.wdpro.mmdp.data.task.precaching;

import androidx.lifecycle.m0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.authentication.AuthenticationEvent;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionCache;
import com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpClearEnrollmentStatusRefreshTimestampUseCase;
import com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpGetEnrollmentInformationPreCachingEnabledUseCase;
import com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpGetGuestEligibilityInformation;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpEnrollmentStatusPreCachingTask_Factory implements e<MmdpEnrollmentStatusPreCachingTask> {
    private final j<m0<AuthenticationEvent>> authenticationLiveDataProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MmdpClearEnrollmentStatusRefreshTimestampUseCase> clearEnrollmentStatusRefreshTimestampUseCaseProvider;
    private final j<MmdpEnrollmentFlowCompletionCache> enrollmentFlowCompletionCacheProvider;
    private final j<MmdpGetGuestEligibilityInformation> getGuestEligibilityInformationProvider;
    private final j<MmdpGetEnrollmentInformationPreCachingEnabledUseCase> preCachingEnabledUseCaseProvider;

    private MmdpEnrollmentStatusPreCachingTask_Factory(j<AuthenticationManager> jVar, j<m0<AuthenticationEvent>> jVar2, j<MmdpGetGuestEligibilityInformation> jVar3, j<MmdpGetEnrollmentInformationPreCachingEnabledUseCase> jVar4, j<MmdpEnrollmentFlowCompletionCache> jVar5, j<MmdpClearEnrollmentStatusRefreshTimestampUseCase> jVar6) {
        this.authenticationManagerProvider = jVar;
        this.authenticationLiveDataProvider = jVar2;
        this.getGuestEligibilityInformationProvider = jVar3;
        this.preCachingEnabledUseCaseProvider = jVar4;
        this.enrollmentFlowCompletionCacheProvider = jVar5;
        this.clearEnrollmentStatusRefreshTimestampUseCaseProvider = jVar6;
    }

    public static MmdpEnrollmentStatusPreCachingTask_Factory create(j<AuthenticationManager> jVar, j<m0<AuthenticationEvent>> jVar2, j<MmdpGetGuestEligibilityInformation> jVar3, j<MmdpGetEnrollmentInformationPreCachingEnabledUseCase> jVar4, j<MmdpEnrollmentFlowCompletionCache> jVar5, j<MmdpClearEnrollmentStatusRefreshTimestampUseCase> jVar6) {
        return new MmdpEnrollmentStatusPreCachingTask_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MmdpEnrollmentStatusPreCachingTask newInstance(AuthenticationManager authenticationManager, m0<AuthenticationEvent> m0Var, MmdpGetGuestEligibilityInformation mmdpGetGuestEligibilityInformation, MmdpGetEnrollmentInformationPreCachingEnabledUseCase mmdpGetEnrollmentInformationPreCachingEnabledUseCase, MmdpEnrollmentFlowCompletionCache mmdpEnrollmentFlowCompletionCache, MmdpClearEnrollmentStatusRefreshTimestampUseCase mmdpClearEnrollmentStatusRefreshTimestampUseCase) {
        return new MmdpEnrollmentStatusPreCachingTask(authenticationManager, m0Var, mmdpGetGuestEligibilityInformation, mmdpGetEnrollmentInformationPreCachingEnabledUseCase, mmdpEnrollmentFlowCompletionCache, mmdpClearEnrollmentStatusRefreshTimestampUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpEnrollmentStatusPreCachingTask m122get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (m0) this.authenticationLiveDataProvider.get(), (MmdpGetGuestEligibilityInformation) this.getGuestEligibilityInformationProvider.get(), (MmdpGetEnrollmentInformationPreCachingEnabledUseCase) this.preCachingEnabledUseCaseProvider.get(), (MmdpEnrollmentFlowCompletionCache) this.enrollmentFlowCompletionCacheProvider.get(), (MmdpClearEnrollmentStatusRefreshTimestampUseCase) this.clearEnrollmentStatusRefreshTimestampUseCaseProvider.get());
    }
}
