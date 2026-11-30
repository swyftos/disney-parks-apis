package com.disney.wdpro.myplanrevamp.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanSearchFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public MyPlanSearchFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<FacilityLocationRule> provider7, Provider<ACPUtils> provider8, Provider<MyPlanTrackingHelper> provider9) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.facilityLocationRuleProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.myPlanTrackingHelperProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<FacilityLocationRule> provider7, Provider<ACPUtils> provider8, Provider<MyPlanTrackingHelper> provider9) {
        return new MyPlanSearchFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(MyPlanSearchFragment myPlanSearchFragment, ACPUtils aCPUtils) {
        myPlanSearchFragment.acpUtils = aCPUtils;
    }

    public static void injectFacilityLocationRule(MyPlanSearchFragment myPlanSearchFragment, FacilityLocationRule facilityLocationRule) {
        myPlanSearchFragment.facilityLocationRule = facilityLocationRule;
    }

    public static void injectMyPlanTrackingHelper(MyPlanSearchFragment myPlanSearchFragment, MyPlanTrackingHelper myPlanTrackingHelper) {
        myPlanSearchFragment.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public static void injectViewModelFactory(MyPlanSearchFragment myPlanSearchFragment, ViewModelProvider.Factory factory) {
        myPlanSearchFragment.viewModelFactory = factory;
    }

    public void injectMembers(MyPlanSearchFragment myPlanSearchFragment) {
        BaseFragment_MembersInjector.injectBus(myPlanSearchFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(myPlanSearchFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(myPlanSearchFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(myPlanSearchFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(myPlanSearchFragment, this.navigationListenerProvider.get());
        injectViewModelFactory(myPlanSearchFragment, this.viewModelFactoryProvider.get());
        injectFacilityLocationRule(myPlanSearchFragment, this.facilityLocationRuleProvider.get());
        injectAcpUtils(myPlanSearchFragment, this.acpUtilsProvider.get());
        injectMyPlanTrackingHelper(myPlanSearchFragment, this.myPlanTrackingHelperProvider.get());
    }
}
