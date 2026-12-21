package com.go.disney.disneycruise.athome.viewmodel;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DashboardStateroomViewModelFactory_Factory implements Factory<DashboardStateroomViewModelFactory> {
    private final Provider<APIRepo> apiRepoProvider;
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<CoroutineDispatcher> defaultDispatcherProvider;
    private final Provider<ReservationsRepository> reservationsRepositoryProvider;

    private DashboardStateroomViewModelFactory_Factory(Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ReservationsRepository> reservationsRepositoryProvider, Provider<CoroutineDispatcher> defaultDispatcherProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<APIRepo> apiRepoProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
        this.reservationsRepositoryProvider = reservationsRepositoryProvider;
        this.defaultDispatcherProvider = defaultDispatcherProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
        this.apiRepoProvider = apiRepoProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DashboardStateroomViewModelFactory m527get() {
        return newInstance((AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (ReservationsRepository) this.reservationsRepositoryProvider.get(), (CoroutineDispatcher) this.defaultDispatcherProvider.get(), (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get(), (AtHomeGuestData) this.atHomeGuestDataProvider.get(), (APIRepo) this.apiRepoProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }

    public static DashboardStateroomViewModelFactory_Factory create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ReservationsRepository> reservationsRepositoryProvider, Provider<CoroutineDispatcher> defaultDispatcherProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<APIRepo> apiRepoProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        return new DashboardStateroomViewModelFactory_Factory(atHomeAnalyticsProvider, reservationsRepositoryProvider, defaultDispatcherProvider, atHomeConfigPreferenceProvider, atHomeGuestDataProvider, apiRepoProvider, authenticationManagerProvider);
    }

    public static DashboardStateroomViewModelFactory newInstance(AtHomeAnalytics atHomeAnalytics, ReservationsRepository reservationsRepository, CoroutineDispatcher defaultDispatcher, AtHomeConfigPreference atHomeConfigPreference, AtHomeGuestData atHomeGuestData, APIRepo apiRepo, AuthenticationManager authenticationManager) {
        return new DashboardStateroomViewModelFactory(atHomeAnalytics, reservationsRepository, defaultDispatcher, atHomeConfigPreference, atHomeGuestData, apiRepo, authenticationManager);
    }
}
