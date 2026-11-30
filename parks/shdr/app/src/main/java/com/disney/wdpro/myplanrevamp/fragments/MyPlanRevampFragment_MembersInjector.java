package com.disney.wdpro.myplanrevamp.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.SchedulesFilter;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanRevampViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;
    private final Provider<MyPlanRevampNavigationEntriesProvider> myPlanRevampNavigationEntriesProvider;
    private final Provider<MyPlanRevampViewModel> myPlanRevampViewModelProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<SchedulesAndWaitTimesWrapper> schedulesAndWaitTimesWrapperProvider;
    private final Provider<SchedulesFilter> schedulesFilterProvider;
    private final Provider<ShareEnvironment> shareEnvironmentProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;
    private final Provider<Time> timeProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public MyPlanRevampFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<MyPlanRevampViewModel> provider6, Provider<ViewModelProvider.Factory> provider7, Provider<ACPUtils> provider8, Provider<SchedulesAndWaitTimesWrapper> provider9, Provider<FacilityStatusRule> provider10, Provider<FacilityUIManager> provider11, Provider<MyPlanRevampNavigationEntriesProvider> provider12, Provider<SchedulesFilter> provider13, Provider<Time> provider14, Provider<MyPlanSharedViewModel> provider15, Provider<OAuthApiClient> provider16, Provider<ShareEnvironment> provider17, Provider<MyPlanTrackingHelper> provider18) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.myPlanRevampViewModelProvider = provider6;
        this.viewModelFactoryProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.schedulesAndWaitTimesWrapperProvider = provider9;
        this.facilityStatusRuleProvider = provider10;
        this.facilityUIManagerProvider = provider11;
        this.myPlanRevampNavigationEntriesProvider = provider12;
        this.schedulesFilterProvider = provider13;
        this.timeProvider = provider14;
        this.sharedViewModelProvider = provider15;
        this.httpApiClientProvider = provider16;
        this.shareEnvironmentProvider = provider17;
        this.myPlanTrackingHelperProvider = provider18;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<MyPlanRevampViewModel> provider6, Provider<ViewModelProvider.Factory> provider7, Provider<ACPUtils> provider8, Provider<SchedulesAndWaitTimesWrapper> provider9, Provider<FacilityStatusRule> provider10, Provider<FacilityUIManager> provider11, Provider<MyPlanRevampNavigationEntriesProvider> provider12, Provider<SchedulesFilter> provider13, Provider<Time> provider14, Provider<MyPlanSharedViewModel> provider15, Provider<OAuthApiClient> provider16, Provider<ShareEnvironment> provider17, Provider<MyPlanTrackingHelper> provider18) {
        return new MyPlanRevampFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18);
    }

    public static void injectAcpUtils(MyPlanRevampFragment myPlanRevampFragment, ACPUtils aCPUtils) {
        myPlanRevampFragment.acpUtils = aCPUtils;
    }

    public static void injectAuthenticationManager(MyPlanRevampFragment myPlanRevampFragment, AuthenticationManager authenticationManager) {
        myPlanRevampFragment.authenticationManager = authenticationManager;
    }

    public static void injectFacilityStatusRule(MyPlanRevampFragment myPlanRevampFragment, FacilityStatusRule facilityStatusRule) {
        myPlanRevampFragment.facilityStatusRule = facilityStatusRule;
    }

    public static void injectFacilityUIManager(MyPlanRevampFragment myPlanRevampFragment, FacilityUIManager facilityUIManager) {
        myPlanRevampFragment.facilityUIManager = facilityUIManager;
    }

    public static void injectHttpApiClient(MyPlanRevampFragment myPlanRevampFragment, OAuthApiClient oAuthApiClient) {
        myPlanRevampFragment.httpApiClient = oAuthApiClient;
    }

    public static void injectMyPlanRevampNavigationEntriesProvider(MyPlanRevampFragment myPlanRevampFragment, MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        myPlanRevampFragment.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public static void injectMyPlanRevampViewModel(MyPlanRevampFragment myPlanRevampFragment, MyPlanRevampViewModel myPlanRevampViewModel) {
        myPlanRevampFragment.myPlanRevampViewModel = myPlanRevampViewModel;
    }

    public static void injectMyPlanTrackingHelper(MyPlanRevampFragment myPlanRevampFragment, MyPlanTrackingHelper myPlanTrackingHelper) {
        myPlanRevampFragment.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public static void injectSchedulesAndWaitTimesWrapper(MyPlanRevampFragment myPlanRevampFragment, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper) {
        myPlanRevampFragment.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
    }

    public static void injectSchedulesFilter(MyPlanRevampFragment myPlanRevampFragment, SchedulesFilter schedulesFilter) {
        myPlanRevampFragment.schedulesFilter = schedulesFilter;
    }

    public static void injectShareEnvironment(MyPlanRevampFragment myPlanRevampFragment, ShareEnvironment shareEnvironment) {
        myPlanRevampFragment.shareEnvironment = shareEnvironment;
    }

    public static void injectSharedViewModel(MyPlanRevampFragment myPlanRevampFragment, MyPlanSharedViewModel myPlanSharedViewModel) {
        myPlanRevampFragment.sharedViewModel = myPlanSharedViewModel;
    }

    public static void injectTime(MyPlanRevampFragment myPlanRevampFragment, Time time) {
        myPlanRevampFragment.time = time;
    }

    public static void injectViewModelFactory(MyPlanRevampFragment myPlanRevampFragment, ViewModelProvider.Factory factory) {
        myPlanRevampFragment.viewModelFactory = factory;
    }

    public void injectMembers(MyPlanRevampFragment myPlanRevampFragment) {
        BaseFragment_MembersInjector.injectBus(myPlanRevampFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(myPlanRevampFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(myPlanRevampFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(myPlanRevampFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(myPlanRevampFragment, this.navigationListenerProvider.get());
        injectMyPlanRevampViewModel(myPlanRevampFragment, this.myPlanRevampViewModelProvider.get());
        injectViewModelFactory(myPlanRevampFragment, this.viewModelFactoryProvider.get());
        injectAcpUtils(myPlanRevampFragment, this.acpUtilsProvider.get());
        injectSchedulesAndWaitTimesWrapper(myPlanRevampFragment, this.schedulesAndWaitTimesWrapperProvider.get());
        injectFacilityStatusRule(myPlanRevampFragment, this.facilityStatusRuleProvider.get());
        injectFacilityUIManager(myPlanRevampFragment, this.facilityUIManagerProvider.get());
        injectMyPlanRevampNavigationEntriesProvider(myPlanRevampFragment, this.myPlanRevampNavigationEntriesProvider.get());
        injectSchedulesFilter(myPlanRevampFragment, this.schedulesFilterProvider.get());
        injectTime(myPlanRevampFragment, this.timeProvider.get());
        injectAuthenticationManager(myPlanRevampFragment, this.authenticationManagerProvider.get());
        injectSharedViewModel(myPlanRevampFragment, this.sharedViewModelProvider.get());
        injectHttpApiClient(myPlanRevampFragment, this.httpApiClientProvider.get());
        injectShareEnvironment(myPlanRevampFragment, this.shareEnvironmentProvider.get());
        injectMyPlanTrackingHelper(myPlanRevampFragment, this.myPlanTrackingHelperProvider.get());
    }
}
