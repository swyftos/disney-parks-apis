package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.analytics.BottomNavigationAnalytics;
import com.go.disney.disneycruise.athome.hybrid.plugin.AuthTokenStore;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeFoundationActivityViewModelFactory_Factory implements Factory<AtHomeFoundationActivityViewModelFactory> {
    private final Provider<AuthTokenStore> authTokenStoreProvider;
    private final Provider<BottomNavigationAnalytics> bottomNavigationAnalyticsProvider;
    private final Provider<CoroutineDispatcher> dispatcherProvider;

    private AtHomeFoundationActivityViewModelFactory_Factory(Provider<BottomNavigationAnalytics> bottomNavigationAnalyticsProvider, Provider<AuthTokenStore> authTokenStoreProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        this.bottomNavigationAnalyticsProvider = bottomNavigationAnalyticsProvider;
        this.authTokenStoreProvider = authTokenStoreProvider;
        this.dispatcherProvider = dispatcherProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeFoundationActivityViewModelFactory m516get() {
        return newInstance((BottomNavigationAnalytics) this.bottomNavigationAnalyticsProvider.get(), (AuthTokenStore) this.authTokenStoreProvider.get(), (CoroutineDispatcher) this.dispatcherProvider.get());
    }

    public static AtHomeFoundationActivityViewModelFactory_Factory create(Provider<BottomNavigationAnalytics> bottomNavigationAnalyticsProvider, Provider<AuthTokenStore> authTokenStoreProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        return new AtHomeFoundationActivityViewModelFactory_Factory(bottomNavigationAnalyticsProvider, authTokenStoreProvider, dispatcherProvider);
    }

    public static AtHomeFoundationActivityViewModelFactory newInstance(BottomNavigationAnalytics bottomNavigationAnalytics, AuthTokenStore authTokenStore, CoroutineDispatcher dispatcher) {
        return new AtHomeFoundationActivityViewModelFactory(bottomNavigationAnalytics, authTokenStore, dispatcher);
    }
}
