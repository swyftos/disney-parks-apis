package com.go.disney.disneycruise.onboard.childpermission.ui.fragments;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.PrivacyDisclosureViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChildPrivacyDisclosureFragment_MembersInjector implements MembersInjector<ChildPrivacyDisclosureFragment> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<PrivacyDisclosureViewModelFactory> privacyDisclosureViewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private ChildPrivacyDisclosureFragment_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<PrivacyDisclosureViewModelFactory> privacyDisclosureViewModelFactoryProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.privacyDisclosureViewModelFactoryProvider = privacyDisclosureViewModelFactoryProvider;
    }

    public void injectMembers(ChildPrivacyDisclosureFragment instance) {
        DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(instance, (GuestData) this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) this.appMetricsHelperProvider.get());
        injectPrivacyDisclosureViewModelFactory(instance, (PrivacyDisclosureViewModelFactory) this.privacyDisclosureViewModelFactoryProvider.get());
    }

    public static MembersInjector<ChildPrivacyDisclosureFragment> create(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<PrivacyDisclosureViewModelFactory> privacyDisclosureViewModelFactoryProvider) {
        return new ChildPrivacyDisclosureFragment_MembersInjector(bannerHelperProvider, navigationListenerProvider, voyageShipDataProvider, guestDataProvider, appMetricsHelperProvider, privacyDisclosureViewModelFactoryProvider);
    }

    public static void injectPrivacyDisclosureViewModelFactory(ChildPrivacyDisclosureFragment instance, PrivacyDisclosureViewModelFactory privacyDisclosureViewModelFactory) {
        instance.privacyDisclosureViewModelFactory = privacyDisclosureViewModelFactory;
    }
}
