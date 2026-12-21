package com.go.disney.disneycruise.athome.fragment;

import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeCategoryViewModel;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.sdui.view.Template45PageFragment_MembersInjector;
import com.go.disney.disneycruise.sdui.viewmodel.Template45PageViewModel;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ExploreCategoryFragment_MembersInjector implements MembersInjector<ExploreCategoryFragment> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<DclViewModelFactory<AtHomeCategoryViewModel>> categoryPageViewModelFactoryProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<DclViewModelFactory<Template45PageViewModel>> template45ViewModelFactoryProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private ExploreCategoryFragment_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<DclViewModelFactory<Template45PageViewModel>> template45ViewModelFactoryProvider, Provider<DclViewModelFactory<AtHomeCategoryViewModel>> categoryPageViewModelFactoryProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.guestDataProvider = guestDataProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.template45ViewModelFactoryProvider = template45ViewModelFactoryProvider;
        this.categoryPageViewModelFactoryProvider = categoryPageViewModelFactoryProvider;
    }

    public void injectMembers(ExploreCategoryFragment instance) {
        DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) this.voyageShipDataProvider.get());
        DclFragment_MembersInjector.injectGuestData(instance, (GuestData) this.guestDataProvider.get());
        DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) this.appMetricsHelperProvider.get());
        Template45PageFragment_MembersInjector.injectTemplate45ViewModelFactory(instance, (DclViewModelFactory) this.template45ViewModelFactoryProvider.get());
        injectCategoryPageViewModelFactory(instance, (DclViewModelFactory) this.categoryPageViewModelFactoryProvider.get());
    }

    public static MembersInjector<ExploreCategoryFragment> create(Provider<BannerHelper> bannerHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<GuestData> guestDataProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<DclViewModelFactory<Template45PageViewModel>> template45ViewModelFactoryProvider, Provider<DclViewModelFactory<AtHomeCategoryViewModel>> categoryPageViewModelFactoryProvider) {
        return new ExploreCategoryFragment_MembersInjector(bannerHelperProvider, navigationListenerProvider, voyageShipDataProvider, guestDataProvider, appMetricsHelperProvider, template45ViewModelFactoryProvider, categoryPageViewModelFactoryProvider);
    }

    public static void injectCategoryPageViewModelFactory(ExploreCategoryFragment instance, DclViewModelFactory<AtHomeCategoryViewModel> categoryPageViewModelFactory) {
        instance.categoryPageViewModelFactory = categoryPageViewModelFactory;
    }
}
