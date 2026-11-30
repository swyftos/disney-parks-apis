package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.adapter.DaySelectorAdapter;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel.DaySelectorViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DaySelectorFragment_MembersInjector implements MembersInjector<DaySelectorFragment> {
    private final Provider<DaySelectorAdapter> adapterProvider;
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<DaySelectorViewModelFactory> viewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DaySelectorFragment_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<DaySelectorViewModelFactory> viewModelFactoryProvider, Provider<DaySelectorAdapter> adapterProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.viewModelFactoryProvider = viewModelFactoryProvider;
        this.adapterProvider = adapterProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DaySelectorFragment instance) {
        DclFragment_MembersInjector.injectBannerHelper(instance, this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(instance, this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(instance, this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(instance, this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(instance, this.appMetricsHelperProvider.get());
        injectViewModelFactory(instance, this.viewModelFactoryProvider.get());
        injectAdapter(instance, this.adapterProvider.get());
    }

    public static MembersInjector<DaySelectorFragment> create(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<DaySelectorViewModelFactory> viewModelFactoryProvider, Provider<DaySelectorAdapter> adapterProvider) {
        return new DaySelectorFragment_MembersInjector(bannerHelperProvider, navigationListenerProvider, voyageShipDataProvider, guestDataProvider, appMetricsHelperProvider, viewModelFactoryProvider, adapterProvider);
    }

    public static void injectViewModelFactory(DaySelectorFragment instance, DaySelectorViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }

    public static void injectAdapter(DaySelectorFragment instance, DaySelectorAdapter adapter) {
        instance.adapter = adapter;
    }
}
