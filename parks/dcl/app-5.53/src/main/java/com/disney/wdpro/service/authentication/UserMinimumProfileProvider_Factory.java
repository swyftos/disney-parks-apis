package com.disney.wdpro.service.authentication;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.i18n.DisneyLocale;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.service.model.ProfileEnvironment;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class UserMinimumProfileProvider_Factory implements Factory<UserMinimumProfileProvider> {
    private final Provider<DisneyAccountManager> accountManagerProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<DisneyLocale> disneyLocaleProvider;
    private final Provider<HttpApiClient> httpApiClientProvider;
    private final Provider<ProfileEnvironment> profileEnvironmentProvider;
    private final Provider<UserDataStorage> userDataStorageProvider;

    private UserMinimumProfileProvider_Factory(Provider<HttpApiClient> httpApiClientProvider, Provider<ProfileEnvironment> profileEnvironmentProvider, Provider<DisneyLocale> disneyLocaleProvider, Provider<DisneyAccountManager> accountManagerProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<UserDataStorage> userDataStorageProvider) {
        this.httpApiClientProvider = httpApiClientProvider;
        this.profileEnvironmentProvider = profileEnvironmentProvider;
        this.disneyLocaleProvider = disneyLocaleProvider;
        this.accountManagerProvider = accountManagerProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
        this.userDataStorageProvider = userDataStorageProvider;
    }

    @Override // javax.inject.Provider
    public UserMinimumProfileProvider get() {
        return newInstance(this.httpApiClientProvider.get(), this.profileEnvironmentProvider.get(), this.disneyLocaleProvider.get(), this.accountManagerProvider.get(), this.analyticsHelperProvider.get(), this.userDataStorageProvider.get());
    }

    public static UserMinimumProfileProvider_Factory create(Provider<HttpApiClient> httpApiClientProvider, Provider<ProfileEnvironment> profileEnvironmentProvider, Provider<DisneyLocale> disneyLocaleProvider, Provider<DisneyAccountManager> accountManagerProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<UserDataStorage> userDataStorageProvider) {
        return new UserMinimumProfileProvider_Factory(httpApiClientProvider, profileEnvironmentProvider, disneyLocaleProvider, accountManagerProvider, analyticsHelperProvider, userDataStorageProvider);
    }

    public static UserMinimumProfileProvider newInstance(HttpApiClient httpApiClient, ProfileEnvironment profileEnvironment, DisneyLocale disneyLocale, DisneyAccountManager accountManager, AnalyticsHelper analyticsHelper, UserDataStorage userDataStorage) {
        return new UserMinimumProfileProvider(httpApiClient, profileEnvironment, disneyLocale, accountManager, analyticsHelper, userDataStorage);
    }
}
