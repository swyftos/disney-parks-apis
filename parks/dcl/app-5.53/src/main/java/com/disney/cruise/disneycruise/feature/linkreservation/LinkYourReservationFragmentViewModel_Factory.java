package com.disney.cruise.disneycruise.feature.linkreservation;

import com.disney.cruise.disneycruise.analytics.DashboardAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
