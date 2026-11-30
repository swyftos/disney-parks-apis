package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.embarking.AtHomeToOnboardDataBinder;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.NotificationsPermissionHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ReservationListViewModelFactory_Factory implements Factory<ReservationListViewModelFactory> {
    private final Provider<AdobeIdentityHelper> adobeIdentityHelperProvider;
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;
    private final Provider<AtHomeToOnboardDataBinder> atHomeToOnboardDataBinderProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<NetworkConnectionHelper> networkConnectionHelperProvider;
    private final Provider<NotificationsPermissionHelper> notificationsPermissionHelperProvider;
    private final Provider<ReservationsRepository> reservationsRepositoryProvider;

    private ReservationListViewModelFactory_Factory(Provider<ReservationsRepository> reservationsRepositoryProvider, Provider<NotificationsPermissionHelper> notificationsPermissionHelperProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider, Provider<AtHomeToOnboardDataBinder> atHomeToOnboardDataBinderProvider, Provider<GtmConfig> gtmConfigProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AdobeIdentityHelper> adobeIdentityHelperProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.reservationsRepositoryProvider = reservationsRepositoryProvider;
        this.notificationsPermissionHelperProvider = notificationsPermissionHelperProvider;
        this.networkConnectionHelperProvider = networkConnectionHelperProvider;
        this.atHomeToOnboardDataBinderProvider = atHomeToOnboardDataBinderProvider;
        this.gtmConfigProvider = gtmConfigProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.adobeIdentityHelperProvider = adobeIdentityHelperProvider;
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public ReservationListViewModelFactory get() {
        return newInstance(this.reservationsRepositoryProvider.get(), this.notificationsPermissionHelperProvider.get(), this.networkConnectionHelperProvider.get(), this.atHomeToOnboardDataBinderProvider.get(), this.gtmConfigProvider.get(), this.atHomeConfigPreferenceProvider.get(), this.adobeIdentityHelperProvider.get(), this.atHomeGuestDataProvider.get(), this.atHomeAnalyticsProvider.get());
    }

    public static ReservationListViewModelFactory_Factory create(Provider<ReservationsRepository> reservationsRepositoryProvider, Provider<NotificationsPermissionHelper> notificationsPermissionHelperProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider, Provider<AtHomeToOnboardDataBinder> atHomeToOnboardDataBinderProvider, Provider<GtmConfig> gtmConfigProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AdobeIdentityHelper> adobeIdentityHelperProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new ReservationListViewModelFactory_Factory(reservationsRepositoryProvider, notificationsPermissionHelperProvider, networkConnectionHelperProvider, atHomeToOnboardDataBinderProvider, gtmConfigProvider, atHomeConfigPreferenceProvider, adobeIdentityHelperProvider, atHomeGuestDataProvider, atHomeAnalyticsProvider);
    }

    public static ReservationListViewModelFactory newInstance(ReservationsRepository reservationsRepository, NotificationsPermissionHelper notificationsPermissionHelper, NetworkConnectionHelper networkConnectionHelper, AtHomeToOnboardDataBinder atHomeToOnboardDataBinder, GtmConfig gtmConfig, AtHomeConfigPreference atHomeConfigPreference, AdobeIdentityHelper adobeIdentityHelper, AtHomeGuestData atHomeGuestData, AtHomeAnalytics atHomeAnalytics) {
        return new ReservationListViewModelFactory(reservationsRepository, notificationsPermissionHelper, networkConnectionHelper, atHomeToOnboardDataBinder, gtmConfig, atHomeConfigPreference, adobeIdentityHelper, atHomeGuestData, atHomeAnalytics);
    }
}
