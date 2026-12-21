package com.go.disney.disneycruise.athome.hybrid.plugin;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AuthTokenStore_Factory implements Factory<AuthTokenStore> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;

    private AuthTokenStore_Factory(Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthTokenStore m371get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
    }

    public static AuthTokenStore_Factory create(Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new AuthTokenStore_Factory(authenticationManagerProvider, atHomeAnalyticsProvider);
    }

    public static AuthTokenStore newInstance(AuthenticationManager authenticationManager, AtHomeAnalytics atHomeAnalytics) {
        return new AuthTokenStore(authenticationManager, atHomeAnalytics);
    }
}
