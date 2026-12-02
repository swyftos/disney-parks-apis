package com.disney.cruise.disneycruise.feature.linkreservation;

import com.disney.cruise.disneycruise.analytics.DashboardAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class LinkYourReservationFragmentViewModel_Factory implements Factory<LinkYourReservationFragmentViewModel> {
    private final Provider<DashboardAnalytics> dashboardAnalyticsProvider;

    private LinkYourReservationFragmentViewModel_Factory(Provider<DashboardAnalytics> dashboardAnalyticsProvider) {
        this.dashboardAnalyticsProvider = dashboardAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public LinkYourReservationFragmentViewModel get() {
        return newInstance(this.dashboardAnalyticsProvider.get());
    }

    public static LinkYourReservationFragmentViewModel_Factory create(Provider<DashboardAnalytics> dashboardAnalyticsProvider) {
        return new LinkYourReservationFragmentViewModel_Factory(dashboardAnalyticsProvider);
    }

    public static LinkYourReservationFragmentViewModel newInstance(DashboardAnalytics dashboardAnalytics) {
        return new LinkYourReservationFragmentViewModel(dashboardAnalytics);
    }
}
