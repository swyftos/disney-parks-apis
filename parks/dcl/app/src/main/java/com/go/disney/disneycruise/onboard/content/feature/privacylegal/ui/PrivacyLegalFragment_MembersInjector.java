package com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.analytics.PrivacyLegalAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.viewmodel.PrivacyLegalViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PrivacyLegalFragment_MembersInjector implements MembersInjector<PrivacyLegalFragment> {
    private final Provider<PrivacyLegalAnalytics> analyticsProvider;
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<PrivacyLegalViewModelFactory> viewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private PrivacyLegalFragment_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<PrivacyLegalViewModelFactory> viewModelFactoryProvider, Provider<PrivacyLegalAnalytics> analyticsProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.viewModelFactoryProvider = viewModelFactoryProvider;
        this.analyticsProvider = analyticsProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(PrivacyLegalFragment instance) {
        DclFragment_MembersInjector.injectBannerHelper(instance, this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(instance, this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(instance, this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(instance, this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(instance, this.appMetricsHelperProvider.get());
        injectViewModelFactory(instance, this.viewModelFactoryProvider.get());
        injectAnalytics(instance, this.analyticsProvider.get());
    }

    public static MembersInjector<PrivacyLegalFragment> create(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<PrivacyLegalViewModelFactory> viewModelFactoryProvider, Provider<PrivacyLegalAnalytics> analyticsProvider) {
        return new PrivacyLegalFragment_MembersInjector(bannerHelperProvider, navigationListenerProvider, voyageShipDataProvider, guestDataProvider, appMetricsHelperProvider, viewModelFactoryProvider, analyticsProvider);
    }

    public static void injectViewModelFactory(PrivacyLegalFragment instance, PrivacyLegalViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }

    public static void injectAnalytics(PrivacyLegalFragment instance, PrivacyLegalAnalytics analytics) {
        instance.analytics = analytics;
    }
}
