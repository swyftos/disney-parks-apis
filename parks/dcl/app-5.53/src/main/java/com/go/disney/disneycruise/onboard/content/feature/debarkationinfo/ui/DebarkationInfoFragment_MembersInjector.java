package com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.analytics.DebarkationInfoAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.viewmodel.DebarkationInfoViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DebarkationInfoFragment_MembersInjector implements MembersInjector<DebarkationInfoFragment> {
    private final Provider<DebarkationInfoAnalytics> analyticsProvider;
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<DebarkationInfoViewModelFactory> viewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DebarkationInfoFragment_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<DebarkationInfoViewModelFactory> viewModelFactoryProvider, Provider<DebarkationInfoAnalytics> analyticsProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.viewModelFactoryProvider = viewModelFactoryProvider;
        this.analyticsProvider = analyticsProvider;
    }

    public void injectMembers(DebarkationInfoFragment instance) {
        DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(instance, (GuestData) this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) this.appMetricsHelperProvider.get());
        injectViewModelFactory(instance, (DebarkationInfoViewModelFactory) this.viewModelFactoryProvider.get());
        injectAnalytics(instance, (DebarkationInfoAnalytics) this.analyticsProvider.get());
    }

    public static MembersInjector<DebarkationInfoFragment> create(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<DebarkationInfoViewModelFactory> viewModelFactoryProvider, Provider<DebarkationInfoAnalytics> analyticsProvider) {
        return new DebarkationInfoFragment_MembersInjector(bannerHelperProvider, navigationListenerProvider, voyageShipDataProvider, guestDataProvider, appMetricsHelperProvider, viewModelFactoryProvider, analyticsProvider);
    }

    public static void injectViewModelFactory(DebarkationInfoFragment instance, DebarkationInfoViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }

    public static void injectAnalytics(DebarkationInfoFragment instance, DebarkationInfoAnalytics analytics) {
        instance.analytics = analytics;
    }
}
