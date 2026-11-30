package com.go.disney.disneycruise.onboard.pin.ui;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PinResetLandingFragment_MembersInjector implements MembersInjector<PinResetLandingFragment> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<PinAnalytics> pinAnalyticsProvider;
    private final Provider<PinViewModelFactory> pinViewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private PinResetLandingFragment_MembersInjector(Provider<BannerHelper> provider, Provider<Navigator.NavigationListener> provider2, Provider<VoyageShipData> provider3, Provider<GuestData> provider4, Provider<AppMetricsHelper> provider5, Provider<PinViewModelFactory> provider6, Provider<PinAnalytics> provider7) {
        this.bannerHelperProvider = provider;
        this.navigationListenerProvider = provider2;
        this.voyageShipDataProvider = provider3;
        this.guestDataProvider = provider4;
        this.appMetricsHelperProvider = provider5;
        this.pinViewModelFactoryProvider = provider6;
        this.pinAnalyticsProvider = provider7;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(PinResetLandingFragment pinResetLandingFragment) {
        DclFragment_MembersInjector.injectBannerHelper(pinResetLandingFragment, this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(pinResetLandingFragment, this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(pinResetLandingFragment, this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(pinResetLandingFragment, this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(pinResetLandingFragment, this.appMetricsHelperProvider.get());
        injectPinViewModelFactory(pinResetLandingFragment, this.pinViewModelFactoryProvider.get());
        injectPinAnalytics(pinResetLandingFragment, this.pinAnalyticsProvider.get());
    }

    public static MembersInjector<PinResetLandingFragment> create(Provider<BannerHelper> provider, Provider<Navigator.NavigationListener> provider2, Provider<VoyageShipData> provider3, Provider<GuestData> provider4, Provider<AppMetricsHelper> provider5, Provider<PinViewModelFactory> provider6, Provider<PinAnalytics> provider7) {
        return new PinResetLandingFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static void injectPinViewModelFactory(PinResetLandingFragment pinResetLandingFragment, PinViewModelFactory pinViewModelFactory) {
        pinResetLandingFragment.pinViewModelFactory = pinViewModelFactory;
    }

    public static void injectPinAnalytics(PinResetLandingFragment pinResetLandingFragment, PinAnalytics pinAnalytics) {
        pinResetLandingFragment.pinAnalytics = pinAnalytics;
    }
}
