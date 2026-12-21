package com.go.disney.disneycruise.onboard.legacyfolio.ui;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.legacyfolio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.FolioAdapter;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioFragment_MembersInjector implements MembersInjector<FolioFragment> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<FolioAdapter> folioAdapterProvider;
    private final Provider<FolioAnalytics> folioAnalyticsProvider;
    private final Provider<FolioViewModelFactory> folioViewModelFactoryProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private FolioFragment_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<FolioViewModelFactory> folioViewModelFactoryProvider, Provider<FolioAdapter> folioAdapterProvider, Provider<FolioAnalytics> folioAnalyticsProvider, Provider<RemoteConfig> remoteConfigProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.folioViewModelFactoryProvider = folioViewModelFactoryProvider;
        this.folioAdapterProvider = folioAdapterProvider;
        this.folioAnalyticsProvider = folioAnalyticsProvider;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    public void injectMembers(FolioFragment instance) {
        DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(instance, (GuestData) this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) this.appMetricsHelperProvider.get());
        injectFolioViewModelFactory(instance, (FolioViewModelFactory) this.folioViewModelFactoryProvider.get());
        injectFolioAdapter(instance, (FolioAdapter) this.folioAdapterProvider.get());
        injectFolioAnalytics(instance, (FolioAnalytics) this.folioAnalyticsProvider.get());
        injectRemoteConfig(instance, (RemoteConfig) this.remoteConfigProvider.get());
    }

    public static MembersInjector<FolioFragment> create(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<FolioViewModelFactory> folioViewModelFactoryProvider, Provider<FolioAdapter> folioAdapterProvider, Provider<FolioAnalytics> folioAnalyticsProvider, Provider<RemoteConfig> remoteConfigProvider) {
        return new FolioFragment_MembersInjector(bannerHelperProvider, navigationListenerProvider, voyageShipDataProvider, guestDataProvider, appMetricsHelperProvider, folioViewModelFactoryProvider, folioAdapterProvider, folioAnalyticsProvider, remoteConfigProvider);
    }

    public static void injectFolioViewModelFactory(FolioFragment instance, FolioViewModelFactory folioViewModelFactory) {
        instance.folioViewModelFactory = folioViewModelFactory;
    }

    public static void injectFolioAdapter(FolioFragment instance, FolioAdapter folioAdapter) {
        instance.folioAdapter = folioAdapter;
    }

    public static void injectFolioAnalytics(FolioFragment instance, FolioAnalytics folioAnalytics) {
        instance.folioAnalytics = folioAnalytics;
    }

    public static void injectRemoteConfig(FolioFragment instance, RemoteConfig remoteConfig) {
        instance.remoteConfig = remoteConfig;
    }
}
