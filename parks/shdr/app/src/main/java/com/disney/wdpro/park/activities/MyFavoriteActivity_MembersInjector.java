package com.disney.wdpro.park.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.manager.MyFavoriteManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyFavoriteActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityUIManager> facilityManagerProvider;
    private final Provider<MyFavoriteManager> myFavoriteManagerProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public MyFavoriteActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<MyFavoriteManager> provider6, Provider<ACPUtils> provider7, Provider<FacilityUIManager> provider8, Provider<ViewModelProvider.Factory> provider9) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.myFavoriteManagerProvider = provider6;
        this.acpUtilsProvider = provider7;
        this.facilityManagerProvider = provider8;
        this.viewModelFactoryProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<MyFavoriteManager> provider6, Provider<ACPUtils> provider7, Provider<FacilityUIManager> provider8, Provider<ViewModelProvider.Factory> provider9) {
        return new MyFavoriteActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(MyFavoriteActivity myFavoriteActivity, ACPUtils aCPUtils) {
        myFavoriteActivity.acpUtils = aCPUtils;
    }

    public static void injectFacilityManager(MyFavoriteActivity myFavoriteActivity, FacilityUIManager facilityUIManager) {
        myFavoriteActivity.facilityManager = facilityUIManager;
    }

    public static void injectMyFavoriteManager(MyFavoriteActivity myFavoriteActivity, MyFavoriteManager myFavoriteManager) {
        myFavoriteActivity.myFavoriteManager = myFavoriteManager;
    }

    public static void injectViewModelFactory(MyFavoriteActivity myFavoriteActivity, ViewModelProvider.Factory factory) {
        myFavoriteActivity.viewModelFactory = factory;
    }

    public void injectMembers(MyFavoriteActivity myFavoriteActivity) {
        BaseActivity_MembersInjector.injectBus(myFavoriteActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(myFavoriteActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(myFavoriteActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(myFavoriteActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(myFavoriteActivity, this.crashHelperProvider.get());
        injectMyFavoriteManager(myFavoriteActivity, this.myFavoriteManagerProvider.get());
        injectAcpUtils(myFavoriteActivity, this.acpUtilsProvider.get());
        injectFacilityManager(myFavoriteActivity, this.facilityManagerProvider.get());
        injectViewModelFactory(myFavoriteActivity, this.viewModelFactoryProvider.get());
    }
}
