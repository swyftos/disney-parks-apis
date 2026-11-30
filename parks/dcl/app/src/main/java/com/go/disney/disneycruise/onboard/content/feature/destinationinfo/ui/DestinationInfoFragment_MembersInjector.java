package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.viewmodel.DestinationInfoViewModelFactory;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DestinationInfoFragment_MembersInjector implements MembersInjector<DestinationInfoFragment> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ShipImageUtils> shipImageUtilsProvider;
    private final Provider<DestinationInfoViewModelFactory> viewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DestinationInfoFragment_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<DestinationInfoViewModelFactory> viewModelFactoryProvider, Provider<ShipImageUtils> shipImageUtilsProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.viewModelFactoryProvider = viewModelFactoryProvider;
        this.shipImageUtilsProvider = shipImageUtilsProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DestinationInfoFragment instance) {
        DclFragment_MembersInjector.injectBannerHelper(instance, this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(instance, this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(instance, this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(instance, this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(instance, this.appMetricsHelperProvider.get());
        injectViewModelFactory(instance, this.viewModelFactoryProvider.get());
        injectShipImageUtils(instance, this.shipImageUtilsProvider.get());
    }

    public static MembersInjector<DestinationInfoFragment> create(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<DestinationInfoViewModelFactory> viewModelFactoryProvider, Provider<ShipImageUtils> shipImageUtilsProvider) {
        return new DestinationInfoFragment_MembersInjector(bannerHelperProvider, navigationListenerProvider, voyageShipDataProvider, guestDataProvider, appMetricsHelperProvider, viewModelFactoryProvider, shipImageUtilsProvider);
    }

    public static void injectViewModelFactory(DestinationInfoFragment instance, DestinationInfoViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }

    public static void injectShipImageUtils(DestinationInfoFragment instance, ShipImageUtils shipImageUtils) {
        instance.shipImageUtils = shipImageUtils;
    }
}
