package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class DashboardStateroomViewModelFactory_Factory implements Factory<DashboardStateroomViewModelFactory> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;
    private final Provider<CoroutineDispatcher> defaultDispatcherProvider;
    private final Provider<ReservationsRepository> reservationsRepositoryProvider;

    private DashboardStateroomViewModelFactory_Factory(Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ReservationsRepository> reservationsRepositoryProvider, Provider<CoroutineDispatcher> defaultDispatcherProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
        this.reservationsRepositoryProvider = reservationsRepositoryProvider;
        this.defaultDispatcherProvider = defaultDispatcherProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
    }

    @Override // javax.inject.Provider
    public DashboardStateroomViewModelFactory get() {
        return newInstance(this.atHomeAnalyticsProvider.get(), this.reservationsRepositoryProvider.get(), this.defaultDispatcherProvider.get(), this.atHomeConfigPreferenceProvider.get(), this.atHomeGuestDataProvider.get());
    }

    public static DashboardStateroomViewModelFactory_Factory create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ReservationsRepository> reservationsRepositoryProvider, Provider<CoroutineDispatcher> defaultDispatcherProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider) {
        return new DashboardStateroomViewModelFactory_Factory(atHomeAnalyticsProvider, reservationsRepositoryProvider, defaultDispatcherProvider, atHomeConfigPreferenceProvider, atHomeGuestDataProvider);
    }

    public static DashboardStateroomViewModelFactory newInstance(AtHomeAnalytics atHomeAnalytics, ReservationsRepository reservationsRepository, CoroutineDispatcher defaultDispatcher, AtHomeConfigPreference atHomeConfigPreference, AtHomeGuestData atHomeGuestData) {
        return new DashboardStateroomViewModelFactory(atHomeAnalytics, reservationsRepository, defaultDispatcher, atHomeConfigPreference, atHomeGuestData);
    }
}
