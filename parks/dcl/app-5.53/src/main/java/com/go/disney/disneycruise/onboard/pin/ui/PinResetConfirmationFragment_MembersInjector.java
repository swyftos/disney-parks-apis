package com.go.disney.disneycruise.onboard.pin.ui;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PinResetConfirmationFragment_MembersInjector implements MembersInjector<PinResetConfirmationFragment> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<PinAnalytics> pinAnalyticsProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private PinResetConfirmationFragment_MembersInjector(Provider<BannerHelper> provider, Provider<Navigator.NavigationListener> provider2, Provider<VoyageShipData> provider3, Provider<GuestData> provider4, Provider<AppMetricsHelper> provider5, Provider<PinAnalytics> provider6) {
        this.bannerHelperProvider = provider;
        this.navigationListenerProvider = provider2;
        this.voyageShipDataProvider = provider3;
        this.guestDataProvider = provider4;
        this.appMetricsHelperProvider = provider5;
        this.pinAnalyticsProvider = provider6;
    }

    public void injectMembers(PinResetConfirmationFragment pinResetConfirmationFragment) {
        DclFragment_MembersInjector.injectBannerHelper(pinResetConfirmationFragment, (BannerHelper) this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(pinResetConfirmationFragment, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(pinResetConfirmationFragment, (VoyageShipData) this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(pinResetConfirmationFragment, (GuestData) this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(pinResetConfirmationFragment, (AppMetricsHelper) this.appMetricsHelperProvider.get());
        injectPinAnalytics(pinResetConfirmationFragment, (PinAnalytics) this.pinAnalyticsProvider.get());
    }

    public static MembersInjector<PinResetConfirmationFragment> create(Provider<BannerHelper> provider, Provider<Navigator.NavigationListener> provider2, Provider<VoyageShipData> provider3, Provider<GuestData> provider4, Provider<AppMetricsHelper> provider5, Provider<PinAnalytics> provider6) {
        return new PinResetConfirmationFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static void injectPinAnalytics(PinResetConfirmationFragment pinResetConfirmationFragment, PinAnalytics pinAnalytics) {
        pinResetConfirmationFragment.pinAnalytics = pinAnalytics;
    }
}
