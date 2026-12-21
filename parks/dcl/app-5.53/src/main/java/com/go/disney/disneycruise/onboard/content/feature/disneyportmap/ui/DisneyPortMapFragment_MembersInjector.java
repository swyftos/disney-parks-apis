package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.analytics.DisneyPortMapAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel.DisneyPortMapViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DisneyPortMapFragment_MembersInjector implements MembersInjector<DisneyPortMapFragment> {
    private final Provider<DisneyPortMapAnalytics> analyticsProvider;
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<DisneyPortMapViewModelFactory> viewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DisneyPortMapFragment_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<DisneyPortMapViewModelFactory> viewModelFactoryProvider, Provider<DisneyPortMapAnalytics> analyticsProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.viewModelFactoryProvider = viewModelFactoryProvider;
        this.analyticsProvider = analyticsProvider;
    }

    public void injectMembers(DisneyPortMapFragment instance) {
        DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(instance, (GuestData) this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) this.appMetricsHelperProvider.get());
        injectViewModelFactory(instance, (DisneyPortMapViewModelFactory) this.viewModelFactoryProvider.get());
        injectAnalytics(instance, (DisneyPortMapAnalytics) this.analyticsProvider.get());
    }

    public static MembersInjector<DisneyPortMapFragment> create(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<DisneyPortMapViewModelFactory> viewModelFactoryProvider, Provider<DisneyPortMapAnalytics> analyticsProvider) {
        return new DisneyPortMapFragment_MembersInjector(bannerHelperProvider, navigationListenerProvider, voyageShipDataProvider, guestDataProvider, appMetricsHelperProvider, viewModelFactoryProvider, analyticsProvider);
    }

    public static void injectViewModelFactory(DisneyPortMapFragment instance, DisneyPortMapViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }

    public static void injectAnalytics(DisneyPortMapFragment instance, DisneyPortMapAnalytics analytics) {
        instance.analytics = analytics;
    }
}
