package com.go.disney.disneycruise.onboard.content.feature.shiptips.ui;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.analytics.ShipTipsAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.viewmodel.ShipTipsViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ShipTipsFragment_MembersInjector implements MembersInjector<ShipTipsFragment> {
    private final Provider<ShipTipsAnalytics> analyticsProvider;
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ShipTipsViewModelFactory> viewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private ShipTipsFragment_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<ShipTipsViewModelFactory> viewModelFactoryProvider, Provider<ShipTipsAnalytics> analyticsProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.viewModelFactoryProvider = viewModelFactoryProvider;
        this.analyticsProvider = analyticsProvider;
    }

    public void injectMembers(ShipTipsFragment instance) {
        DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(instance, (GuestData) this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) this.appMetricsHelperProvider.get());
        injectViewModelFactory(instance, (ShipTipsViewModelFactory) this.viewModelFactoryProvider.get());
        injectAnalytics(instance, (ShipTipsAnalytics) this.analyticsProvider.get());
    }

    public static MembersInjector<ShipTipsFragment> create(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<ShipTipsViewModelFactory> viewModelFactoryProvider, Provider<ShipTipsAnalytics> analyticsProvider) {
        return new ShipTipsFragment_MembersInjector(bannerHelperProvider, navigationListenerProvider, voyageShipDataProvider, guestDataProvider, appMetricsHelperProvider, viewModelFactoryProvider, analyticsProvider);
    }

    public static void injectViewModelFactory(ShipTipsFragment instance, ShipTipsViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }

    public static void injectAnalytics(ShipTipsFragment instance, ShipTipsAnalytics analytics) {
        instance.analytics = analytics;
    }
}
