package com.disney.wdpro.service.business;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.i18n.DisneyLocale;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.service.model.ProfileEnvironment;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class UserApiClientImpl_Factory implements Factory<UserApiClientImpl> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthConfig> authConfigProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<DisneyLocale> disneyLocaleProvider;
    private final Provider<ProfileEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;
    private final Provider<HttpApiClient> httpClientProvider;
    private final Provider<Time> timeProvider;
    private final Provider<UserDataStorage> userDataStorageProvider;

    private UserApiClientImpl_Factory(Provider<OAuthApiClient> httpApiClientProvider, Provider<HttpApiClient> httpClientProvider, Provider<ProfileEnvironment> environmentProvider, Provider<Time> timeProvider, Provider<AuthConfig> authConfigProvider, Provider<DisneyLocale> disneyLocaleProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<UserDataStorage> userDataStorageProvider) {
        this.httpApiClientProvider = httpApiClientProvider;
        this.httpClientProvider = httpClientProvider;
        this.environmentProvider = environmentProvider;
        this.timeProvider = timeProvider;
        this.authConfigProvider = authConfigProvider;
        this.disneyLocaleProvider = disneyLocaleProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
        this.userDataStorageProvider = userDataStorageProvider;
    }

    @Override // javax.inject.Provider
    public UserApiClientImpl get() {
        return newInstance(this.httpApiClientProvider.get(), this.httpClientProvider.get(), this.environmentProvider.get(), this.timeProvider.get(), this.authConfigProvider.get(), this.disneyLocaleProvider.get(), this.authenticationManagerProvider.get(), this.analyticsHelperProvider.get(), this.userDataStorageProvider.get());
    }

    public static UserApiClientImpl_Factory create(Provider<OAuthApiClient> httpApiClientProvider, Provider<HttpApiClient> httpClientProvider, Provider<ProfileEnvironment> environmentProvider, Provider<Time> timeProvider, Provider<AuthConfig> authConfigProvider, Provider<DisneyLocale> disneyLocaleProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<UserDataStorage> userDataStorageProvider) {
        return new UserApiClientImpl_Factory(httpApiClientProvider, httpClientProvider, environmentProvider, timeProvider, authConfigProvider, disneyLocaleProvider, authenticationManagerProvider, analyticsHelperProvider, userDataStorageProvider);
    }

    public static UserApiClientImpl newInstance(OAuthApiClient httpApiClient, HttpApiClient httpClient, ProfileEnvironment environment, Time time, AuthConfig authConfig, DisneyLocale disneyLocale, AuthenticationManager authenticationManager, AnalyticsHelper analyticsHelper, UserDataStorage userDataStorage) {
        return new UserApiClientImpl(httpApiClient, httpClient, environment, time, authConfig, disneyLocale, authenticationManager, analyticsHelper, userDataStorage);
    }
}
