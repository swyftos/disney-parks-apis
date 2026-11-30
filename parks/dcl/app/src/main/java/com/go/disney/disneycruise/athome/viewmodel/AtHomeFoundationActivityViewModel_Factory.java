package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.analytics.BottomNavigationAnalytics;
import com.go.disney.disneycruise.athome.hybrid.plugin.AuthTokenStore;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeFoundationActivityViewModel_Factory implements Factory<AtHomeFoundationActivityViewModel> {
    private final Provider<AuthTokenStore> authTokenStoreProvider;
    private final Provider<BottomNavigationAnalytics> bottomNavigationAnalyticsProvider;
    private final Provider<CoroutineDispatcher> dispatcherProvider;

    private AtHomeFoundationActivityViewModel_Factory(Provider<BottomNavigationAnalytics> bottomNavigationAnalyticsProvider, Provider<AuthTokenStore> authTokenStoreProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        this.bottomNavigationAnalyticsProvider = bottomNavigationAnalyticsProvider;
        this.authTokenStoreProvider = authTokenStoreProvider;
        this.dispatcherProvider = dispatcherProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeFoundationActivityViewModel get() {
        return newInstance(this.bottomNavigationAnalyticsProvider.get(), this.authTokenStoreProvider.get(), this.dispatcherProvider.get());
    }

    public static AtHomeFoundationActivityViewModel_Factory create(Provider<BottomNavigationAnalytics> bottomNavigationAnalyticsProvider, Provider<AuthTokenStore> authTokenStoreProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        return new AtHomeFoundationActivityViewModel_Factory(bottomNavigationAnalyticsProvider, authTokenStoreProvider, dispatcherProvider);
    }

    public static AtHomeFoundationActivityViewModel newInstance(BottomNavigationAnalytics bottomNavigationAnalytics, AuthTokenStore authTokenStore, CoroutineDispatcher dispatcher) {
        return new AtHomeFoundationActivityViewModel(bottomNavigationAnalytics, authTokenStore, dispatcher);
    }
}
