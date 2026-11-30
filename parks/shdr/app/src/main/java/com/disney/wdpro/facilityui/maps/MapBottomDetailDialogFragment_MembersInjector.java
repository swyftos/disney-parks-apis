package com.disney.wdpro.facilityui.maps;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.adapters.FinderMapCardAdapter;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.manager.AssembleUpsellManager;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.FavoriteManager;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MapBottomDetailDialogFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AssembleUpsellManager> assembleUpsellManagerProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<FavoriteManager> favoriteManagerProvider;
    private final Provider<FinderMapCardAdapter> finderMapCardAdapterProvider;
    private final Provider<FinderShareViewModel> finderShareViewModelProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<FacilityNavigationEntriesProvider> navigatorProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public MapBottomDetailDialogFragment_MembersInjector(Provider<FacilityLocationRule> provider, Provider<FacilityStatusRule> provider2, Provider<FacilityDAO> provider3, Provider<FinderMapCardAdapter> provider4, Provider<ViewModelProvider.Factory> provider5, Provider<AssembleUpsellManager> provider6, Provider<AuthenticationManager> provider7, Provider<ACPUtils> provider8, Provider<FacilityNavigationEntriesProvider> provider9, Provider<Navigator.NavigationListener> provider10, Provider<StickyEventBus> provider11, Provider<FacilityUIManager> provider12, Provider<AnalyticsHelper> provider13, Provider<FavoriteManager> provider14, Provider<FinderShareViewModel> provider15) {
        this.facilityLocationRuleProvider = provider;
        this.facilityStatusRuleProvider = provider2;
        this.facilityDAOProvider = provider3;
        this.finderMapCardAdapterProvider = provider4;
        this.viewModelFactoryProvider = provider5;
        this.assembleUpsellManagerProvider = provider6;
        this.authenticationManagerProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.navigatorProvider = provider9;
        this.navigationListenerProvider = provider10;
        this.busProvider = provider11;
        this.facilityUIManagerProvider = provider12;
        this.analyticsHelperProvider = provider13;
        this.favoriteManagerProvider = provider14;
        this.finderShareViewModelProvider = provider15;
    }

    public static MembersInjector create(Provider<FacilityLocationRule> provider, Provider<FacilityStatusRule> provider2, Provider<FacilityDAO> provider3, Provider<FinderMapCardAdapter> provider4, Provider<ViewModelProvider.Factory> provider5, Provider<AssembleUpsellManager> provider6, Provider<AuthenticationManager> provider7, Provider<ACPUtils> provider8, Provider<FacilityNavigationEntriesProvider> provider9, Provider<Navigator.NavigationListener> provider10, Provider<StickyEventBus> provider11, Provider<FacilityUIManager> provider12, Provider<AnalyticsHelper> provider13, Provider<FavoriteManager> provider14, Provider<FinderShareViewModel> provider15) {
        return new MapBottomDetailDialogFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
    }

    public static void injectAcpUtils(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, ACPUtils aCPUtils) {
        mapBottomDetailDialogFragment.acpUtils = aCPUtils;
    }

    public static void injectAnalyticsHelper(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, AnalyticsHelper analyticsHelper) {
        mapBottomDetailDialogFragment.analyticsHelper = analyticsHelper;
    }

    public static void injectAssembleUpsellManager(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, AssembleUpsellManager assembleUpsellManager) {
        mapBottomDetailDialogFragment.assembleUpsellManager = assembleUpsellManager;
    }

    public static void injectAuthenticationManager(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, AuthenticationManager authenticationManager) {
        mapBottomDetailDialogFragment.authenticationManager = authenticationManager;
    }

    public static void injectBus(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, StickyEventBus stickyEventBus) {
        mapBottomDetailDialogFragment.bus = stickyEventBus;
    }

    public static void injectFacilityDAO(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, FacilityDAO facilityDAO) {
        mapBottomDetailDialogFragment.facilityDAO = facilityDAO;
    }

    public static void injectFacilityLocationRule(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, FacilityLocationRule facilityLocationRule) {
        mapBottomDetailDialogFragment.facilityLocationRule = facilityLocationRule;
    }

    public static void injectFacilityStatusRule(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, FacilityStatusRule facilityStatusRule) {
        mapBottomDetailDialogFragment.facilityStatusRule = facilityStatusRule;
    }

    public static void injectFacilityUIManager(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, FacilityUIManager facilityUIManager) {
        mapBottomDetailDialogFragment.facilityUIManager = facilityUIManager;
    }

    public static void injectFavoriteManager(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, FavoriteManager favoriteManager) {
        mapBottomDetailDialogFragment.favoriteManager = favoriteManager;
    }

    public static void injectFinderMapCardAdapter(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, FinderMapCardAdapter finderMapCardAdapter) {
        mapBottomDetailDialogFragment.finderMapCardAdapter = finderMapCardAdapter;
    }

    public static void injectFinderShareViewModel(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, FinderShareViewModel finderShareViewModel) {
        mapBottomDetailDialogFragment.finderShareViewModel = finderShareViewModel;
    }

    public static void injectNavigationListener(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, Navigator.NavigationListener navigationListener) {
        mapBottomDetailDialogFragment.navigationListener = navigationListener;
    }

    public static void injectNavigator(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, FacilityNavigationEntriesProvider facilityNavigationEntriesProvider) {
        mapBottomDetailDialogFragment.navigator = facilityNavigationEntriesProvider;
    }

    public static void injectViewModelFactory(MapBottomDetailDialogFragment mapBottomDetailDialogFragment, ViewModelProvider.Factory factory) {
        mapBottomDetailDialogFragment.viewModelFactory = factory;
    }

    public void injectMembers(MapBottomDetailDialogFragment mapBottomDetailDialogFragment) {
        injectFacilityLocationRule(mapBottomDetailDialogFragment, this.facilityLocationRuleProvider.get());
        injectFacilityStatusRule(mapBottomDetailDialogFragment, this.facilityStatusRuleProvider.get());
        injectFacilityDAO(mapBottomDetailDialogFragment, this.facilityDAOProvider.get());
        injectFinderMapCardAdapter(mapBottomDetailDialogFragment, this.finderMapCardAdapterProvider.get());
        injectViewModelFactory(mapBottomDetailDialogFragment, this.viewModelFactoryProvider.get());
        injectAssembleUpsellManager(mapBottomDetailDialogFragment, this.assembleUpsellManagerProvider.get());
        injectAuthenticationManager(mapBottomDetailDialogFragment, this.authenticationManagerProvider.get());
        injectAcpUtils(mapBottomDetailDialogFragment, this.acpUtilsProvider.get());
        injectNavigator(mapBottomDetailDialogFragment, this.navigatorProvider.get());
        injectNavigationListener(mapBottomDetailDialogFragment, this.navigationListenerProvider.get());
        injectBus(mapBottomDetailDialogFragment, this.busProvider.get());
        injectFacilityUIManager(mapBottomDetailDialogFragment, this.facilityUIManagerProvider.get());
        injectAnalyticsHelper(mapBottomDetailDialogFragment, this.analyticsHelperProvider.get());
        injectFavoriteManager(mapBottomDetailDialogFragment, this.favoriteManagerProvider.get());
        injectFinderShareViewModel(mapBottomDetailDialogFragment, this.finderShareViewModelProvider.get());
    }
}
