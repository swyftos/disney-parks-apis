package com.go.disney.disneycruise.onboard.content.feature.deckplans.ui;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.analytics.DeckPlansAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.viewmodel.DeckPlansViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DeckPlansFragment_MembersInjector implements MembersInjector<DeckPlansFragment> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<DeckPlansAnalytics> deckPlansAnalyticsProvider;
    private final Provider<DeckPlansViewModelFactory> deckPlansViewModelFactoryProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DeckPlansFragment_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<DeckPlansViewModelFactory> deckPlansViewModelFactoryProvider, Provider<DeckPlansAnalytics> deckPlansAnalyticsProvider, Provider<RemoteConfig> remoteConfigProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.deckPlansViewModelFactoryProvider = deckPlansViewModelFactoryProvider;
        this.deckPlansAnalyticsProvider = deckPlansAnalyticsProvider;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    public void injectMembers(DeckPlansFragment instance) {
        DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(instance, (GuestData) this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) this.appMetricsHelperProvider.get());
        injectDeckPlansViewModelFactory(instance, (DeckPlansViewModelFactory) this.deckPlansViewModelFactoryProvider.get());
        injectDeckPlansAnalytics(instance, (DeckPlansAnalytics) this.deckPlansAnalyticsProvider.get());
        injectRemoteConfig(instance, (RemoteConfig) this.remoteConfigProvider.get());
    }

    public static MembersInjector<DeckPlansFragment> create(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<DeckPlansViewModelFactory> deckPlansViewModelFactoryProvider, Provider<DeckPlansAnalytics> deckPlansAnalyticsProvider, Provider<RemoteConfig> remoteConfigProvider) {
        return new DeckPlansFragment_MembersInjector(bannerHelperProvider, navigationListenerProvider, voyageShipDataProvider, guestDataProvider, appMetricsHelperProvider, deckPlansViewModelFactoryProvider, deckPlansAnalyticsProvider, remoteConfigProvider);
    }

    public static void injectDeckPlansViewModelFactory(DeckPlansFragment instance, DeckPlansViewModelFactory deckPlansViewModelFactory) {
        instance.deckPlansViewModelFactory = deckPlansViewModelFactory;
    }

    public static void injectDeckPlansAnalytics(DeckPlansFragment instance, DeckPlansAnalytics deckPlansAnalytics) {
        instance.deckPlansAnalytics = deckPlansAnalytics;
    }

    public static void injectRemoteConfig(DeckPlansFragment instance, RemoteConfig remoteConfig) {
        instance.remoteConfig = remoteConfig;
    }
}
