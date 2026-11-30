package com.disney.wdpro.park.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.manager.AssembleUpsellManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.fragments.adapter.MyFavoriteAdapter;
import com.disney.wdpro.park.manager.MyFavoriteManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyFavoriteFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AssembleUpsellManager> assembleUpsellManagerProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<MyFavoriteAdapter> myFavoriteAdapterProvider;
    private final Provider<MyFavoriteManager> myFavoriteManagerProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public MyFavoriteFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<MyFavoriteAdapter> provider6, Provider<ViewModelProvider.Factory> provider7, Provider<MyFavoriteManager> provider8, Provider<ACPUtils> provider9, Provider<AssembleUpsellManager> provider10, Provider<FacilityDAO> provider11) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.myFavoriteAdapterProvider = provider6;
        this.viewModelFactoryProvider = provider7;
        this.myFavoriteManagerProvider = provider8;
        this.acpUtilsProvider = provider9;
        this.assembleUpsellManagerProvider = provider10;
        this.facilityDAOProvider = provider11;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<MyFavoriteAdapter> provider6, Provider<ViewModelProvider.Factory> provider7, Provider<MyFavoriteManager> provider8, Provider<ACPUtils> provider9, Provider<AssembleUpsellManager> provider10, Provider<FacilityDAO> provider11) {
        return new MyFavoriteFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectAcpUtils(MyFavoriteFragment myFavoriteFragment, ACPUtils aCPUtils) {
        myFavoriteFragment.acpUtils = aCPUtils;
    }

    public static void injectAssembleUpsellManager(MyFavoriteFragment myFavoriteFragment, AssembleUpsellManager assembleUpsellManager) {
        myFavoriteFragment.assembleUpsellManager = assembleUpsellManager;
    }

    public static void injectFacilityDAO(MyFavoriteFragment myFavoriteFragment, FacilityDAO facilityDAO) {
        myFavoriteFragment.facilityDAO = facilityDAO;
    }

    public static void injectMyFavoriteAdapter(MyFavoriteFragment myFavoriteFragment, MyFavoriteAdapter myFavoriteAdapter) {
        myFavoriteFragment.myFavoriteAdapter = myFavoriteAdapter;
    }

    public static void injectMyFavoriteManager(MyFavoriteFragment myFavoriteFragment, MyFavoriteManager myFavoriteManager) {
        myFavoriteFragment.myFavoriteManager = myFavoriteManager;
    }

    public static void injectViewModelFactory(MyFavoriteFragment myFavoriteFragment, ViewModelProvider.Factory factory) {
        myFavoriteFragment.viewModelFactory = factory;
    }

    public void injectMembers(MyFavoriteFragment myFavoriteFragment) {
        BaseFragment_MembersInjector.injectBus(myFavoriteFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(myFavoriteFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(myFavoriteFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(myFavoriteFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(myFavoriteFragment, this.navigationListenerProvider.get());
        injectMyFavoriteAdapter(myFavoriteFragment, this.myFavoriteAdapterProvider.get());
        injectViewModelFactory(myFavoriteFragment, this.viewModelFactoryProvider.get());
        injectMyFavoriteManager(myFavoriteFragment, this.myFavoriteManagerProvider.get());
        injectAcpUtils(myFavoriteFragment, this.acpUtilsProvider.get());
        injectAssembleUpsellManager(myFavoriteFragment, this.assembleUpsellManagerProvider.get());
        injectFacilityDAO(myFavoriteFragment, this.facilityDAOProvider.get());
    }
}
