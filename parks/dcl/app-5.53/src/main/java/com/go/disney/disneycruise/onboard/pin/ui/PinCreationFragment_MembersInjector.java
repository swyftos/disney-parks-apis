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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PinCreationFragment_MembersInjector implements MembersInjector<PinCreationFragment> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<AppMetricsHelper> appMetricsHelperProvider2;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<PinAnalytics> pinAnalyticsProvider;
    private final Provider<PinViewModelFactory> pinViewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private PinCreationFragment_MembersInjector(Provider<BannerHelper> provider, Provider<Navigator.NavigationListener> provider2, Provider<VoyageShipData> provider3, Provider<GuestData> provider4, Provider<AppMetricsHelper> provider5, Provider<PinViewModelFactory> provider6, Provider<PinAnalytics> provider7, Provider<AppMetricsHelper> provider8) {
        this.bannerHelperProvider = provider;
        this.navigationListenerProvider = provider2;
        this.voyageShipDataProvider = provider3;
        this.guestDataProvider = provider4;
        this.appMetricsHelperProvider = provider5;
        this.pinViewModelFactoryProvider = provider6;
        this.pinAnalyticsProvider = provider7;
        this.appMetricsHelperProvider2 = provider8;
    }

    public void injectMembers(PinCreationFragment pinCreationFragment) {
        DclFragment_MembersInjector.injectBannerHelper(pinCreationFragment, (BannerHelper) this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(pinCreationFragment, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(pinCreationFragment, (VoyageShipData) this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(pinCreationFragment, (GuestData) this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(pinCreationFragment, (AppMetricsHelper) this.appMetricsHelperProvider.get());
        injectPinViewModelFactory(pinCreationFragment, (PinViewModelFactory) this.pinViewModelFactoryProvider.get());
        injectPinAnalytics(pinCreationFragment, (PinAnalytics) this.pinAnalyticsProvider.get());
        injectAppMetricsHelper(pinCreationFragment, (AppMetricsHelper) this.appMetricsHelperProvider2.get());
    }

    public static MembersInjector<PinCreationFragment> create(Provider<BannerHelper> provider, Provider<Navigator.NavigationListener> provider2, Provider<VoyageShipData> provider3, Provider<GuestData> provider4, Provider<AppMetricsHelper> provider5, Provider<PinViewModelFactory> provider6, Provider<PinAnalytics> provider7, Provider<AppMetricsHelper> provider8) {
        return new PinCreationFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectPinViewModelFactory(PinCreationFragment pinCreationFragment, PinViewModelFactory pinViewModelFactory) {
        pinCreationFragment.pinViewModelFactory = pinViewModelFactory;
    }

    public static void injectPinAnalytics(PinCreationFragment pinCreationFragment, PinAnalytics pinAnalytics) {
        pinCreationFragment.pinAnalytics = pinAnalytics;
    }

    public static void injectAppMetricsHelper(PinCreationFragment pinCreationFragment, AppMetricsHelper appMetricsHelper) {
        pinCreationFragment.appMetricsHelper = appMetricsHelper;
    }
}
