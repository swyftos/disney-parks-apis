package com.disney.wdpro.mmdp.data.use_case.enrollment;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionCache;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpGetEnrollmentInformationPreCachingEnabledUseCase_Factory implements e<MmdpGetEnrollmentInformationPreCachingEnabledUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MmdpEnrollmentFlowCompletionCache> completionCacheProvider;
    private final j<MmdpConfigurationProvider> configurationProvider;

    private MmdpGetEnrollmentInformationPreCachingEnabledUseCase_Factory(j<MmdpConfigurationProvider> jVar, j<MmdpEnrollmentFlowCompletionCache> jVar2, j<AuthenticationManager> jVar3) {
        this.configurationProvider = jVar;
        this.completionCacheProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static MmdpGetEnrollmentInformationPreCachingEnabledUseCase_Factory create(j<MmdpConfigurationProvider> jVar, j<MmdpEnrollmentFlowCompletionCache> jVar2, j<AuthenticationManager> jVar3) {
        return new MmdpGetEnrollmentInformationPreCachingEnabledUseCase_Factory(jVar, jVar2, jVar3);
    }

    public static MmdpGetEnrollmentInformationPreCachingEnabledUseCase newInstance(MmdpConfigurationProvider mmdpConfigurationProvider, MmdpEnrollmentFlowCompletionCache mmdpEnrollmentFlowCompletionCache, AuthenticationManager authenticationManager) {
        return new MmdpGetEnrollmentInformationPreCachingEnabledUseCase(mmdpConfigurationProvider, mmdpEnrollmentFlowCompletionCache, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpGetEnrollmentInformationPreCachingEnabledUseCase m128get() {
        return newInstance((MmdpConfigurationProvider) this.configurationProvider.get(), (MmdpEnrollmentFlowCompletionCache) this.completionCacheProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
