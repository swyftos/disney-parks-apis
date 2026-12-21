package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.ProfileEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileManagerImpl_Factory implements Factory<ProfileManagerImpl> {
    private final Provider<AffiliationsCache> affiliationsCacheProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<InvocationCache> cacheProvider;
    private final Provider<LightBoxSessionManager> lightBoxSessionManagerProvider;
    private final Provider<LightBoxSessionManager> lightboxSessionManagerProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<PaymentApiClient> paymentApiClientProvider;
    private final Provider<ProfileEnvironment> profileEnvironmentProvider;
    private final Provider<ProfileManagerAsyncApiCalls> profileManagerAsyncApiCallsProvider;
    private final Provider<UserApiClient> userApiClientProvider;
    private final Provider<UserDataStorage> userDataStorageProvider;

    public ProfileManagerImpl_Factory(Provider<ProfileManagerAsyncApiCalls> provider, Provider<UserApiClient> provider2, Provider<PaymentApiClient> provider3, Provider<AuthenticationManager> provider4, Provider<LightBoxSessionManager> provider5, Provider<LightBoxSessionManager> provider6, Provider<InvocationCache> provider7, Provider<AffiliationsCache> provider8, Provider<ParkAppConfiguration> provider9, Provider<UserDataStorage> provider10, Provider<AnalyticsHelper> provider11, Provider<ProfileEnvironment> provider12) {
        this.profileManagerAsyncApiCallsProvider = provider;
        this.userApiClientProvider = provider2;
        this.paymentApiClientProvider = provider3;
        this.authenticationManagerProvider = provider4;
        this.lightboxSessionManagerProvider = provider5;
        this.lightBoxSessionManagerProvider = provider6;
        this.cacheProvider = provider7;
        this.affiliationsCacheProvider = provider8;
        this.parkAppConfigurationProvider = provider9;
        this.userDataStorageProvider = provider10;
        this.analyticsHelperProvider = provider11;
        this.profileEnvironmentProvider = provider12;
    }

    @Override // javax.inject.Provider
    public ProfileManagerImpl get() {
        return newInstance(this.profileManagerAsyncApiCallsProvider.get(), this.userApiClientProvider.get(), this.paymentApiClientProvider.get(), this.authenticationManagerProvider.get(), this.lightboxSessionManagerProvider.get(), this.lightBoxSessionManagerProvider.get(), this.cacheProvider.get(), this.affiliationsCacheProvider.get(), this.parkAppConfigurationProvider.get(), this.userDataStorageProvider.get(), this.analyticsHelperProvider.get(), this.profileEnvironmentProvider.get());
    }

    public static ProfileManagerImpl_Factory create(Provider<ProfileManagerAsyncApiCalls> provider, Provider<UserApiClient> provider2, Provider<PaymentApiClient> provider3, Provider<AuthenticationManager> provider4, Provider<LightBoxSessionManager> provider5, Provider<LightBoxSessionManager> provider6, Provider<InvocationCache> provider7, Provider<AffiliationsCache> provider8, Provider<ParkAppConfiguration> provider9, Provider<UserDataStorage> provider10, Provider<AnalyticsHelper> provider11, Provider<ProfileEnvironment> provider12) {
        return new ProfileManagerImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static ProfileManagerImpl newInstance(ProfileManagerAsyncApiCalls profileManagerAsyncApiCalls, UserApiClient userApiClient, PaymentApiClient paymentApiClient, AuthenticationManager authenticationManager, LightBoxSessionManager lightBoxSessionManager, LightBoxSessionManager lightBoxSessionManager2, InvocationCache invocationCache, AffiliationsCache affiliationsCache, ParkAppConfiguration parkAppConfiguration, UserDataStorage userDataStorage, AnalyticsHelper analyticsHelper, ProfileEnvironment profileEnvironment) {
        return new ProfileManagerImpl(profileManagerAsyncApiCalls, userApiClient, paymentApiClient, authenticationManager, lightBoxSessionManager, lightBoxSessionManager2, invocationCache, affiliationsCache, parkAppConfiguration, userDataStorage, analyticsHelper, profileEnvironment);
    }
}
