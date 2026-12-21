package com.go.disney.disneycruise.athome.viewmodel;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;
import com.go.disney.disneycruise.athome.hybrid.plugin.AuthTokenStore;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class WebViewBaseViewModelFactory_Factory implements Factory<WebViewBaseViewModelFactory> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AuthTokenStore> authTokenStoreProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<ResponseErrorHelper> responseErrorHelperProvider;
    private final Provider<UserMinimumProfileProvider> userMinimumProfileProvider;

    private WebViewBaseViewModelFactory_Factory(Provider<AuthenticationManager> authenticationManagerProvider, Provider<UserMinimumProfileProvider> userMinimumProfileProvider, Provider<AuthTokenStore> authTokenStoreProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ResponseErrorHelper> responseErrorHelperProvider) {
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.userMinimumProfileProvider = userMinimumProfileProvider;
        this.authTokenStoreProvider = authTokenStoreProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
        this.responseErrorHelperProvider = responseErrorHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WebViewBaseViewModelFactory m538get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (UserMinimumProfileProvider) this.userMinimumProfileProvider.get(), (AuthTokenStore) this.authTokenStoreProvider.get(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (ResponseErrorHelper) this.responseErrorHelperProvider.get());
    }

    public static WebViewBaseViewModelFactory_Factory create(Provider<AuthenticationManager> authenticationManagerProvider, Provider<UserMinimumProfileProvider> userMinimumProfileProvider, Provider<AuthTokenStore> authTokenStoreProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ResponseErrorHelper> responseErrorHelperProvider) {
        return new WebViewBaseViewModelFactory_Factory(authenticationManagerProvider, userMinimumProfileProvider, authTokenStoreProvider, atHomeAnalyticsProvider, responseErrorHelperProvider);
    }

    public static WebViewBaseViewModelFactory newInstance(AuthenticationManager authenticationManager, UserMinimumProfileProvider userMinimumProfileProvider, AuthTokenStore authTokenStore, AtHomeAnalytics atHomeAnalytics, ResponseErrorHelper responseErrorHelper) {
        return new WebViewBaseViewModelFactory(authenticationManager, userMinimumProfileProvider, authTokenStore, atHomeAnalytics, responseErrorHelper);
    }
}
