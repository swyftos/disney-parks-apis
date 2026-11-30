package com.disney.wdpro.myplanrevamp.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AddMyPlanListFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<MyPlanRevampNavigationEntriesProvider> myPlanRevampNavigationEntriesProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ScheduleDAO> scheduleDAOProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public AddMyPlanListFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<FacilityLocationRule> provider7, Provider<ACPUtils> provider8, Provider<ScheduleDAO> provider9, Provider<MyPlanSharedViewModel> provider10, Provider<MyPlanRevampNavigationEntriesProvider> provider11, Provider<MyPlanTrackingHelper> provider12) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.facilityLocationRuleProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.scheduleDAOProvider = provider9;
        this.sharedViewModelProvider = provider10;
        this.myPlanRevampNavigationEntriesProvider = provider11;
        this.myPlanTrackingHelperProvider = provider12;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<FacilityLocationRule> provider7, Provider<ACPUtils> provider8, Provider<ScheduleDAO> provider9, Provider<MyPlanSharedViewModel> provider10, Provider<MyPlanRevampNavigationEntriesProvider> provider11, Provider<MyPlanTrackingHelper> provider12) {
        return new AddMyPlanListFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectAcpUtils(AddMyPlanListFragment addMyPlanListFragment, ACPUtils aCPUtils) {
        addMyPlanListFragment.acpUtils = aCPUtils;
    }

    public static void injectFacilityLocationRule(AddMyPlanListFragment addMyPlanListFragment, FacilityLocationRule facilityLocationRule) {
        addMyPlanListFragment.facilityLocationRule = facilityLocationRule;
    }

    public static void injectMyPlanRevampNavigationEntriesProvider(AddMyPlanListFragment addMyPlanListFragment, MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        addMyPlanListFragment.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public static void injectMyPlanTrackingHelper(AddMyPlanListFragment addMyPlanListFragment, MyPlanTrackingHelper myPlanTrackingHelper) {
        addMyPlanListFragment.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public static void injectScheduleDAO(AddMyPlanListFragment addMyPlanListFragment, ScheduleDAO scheduleDAO) {
        addMyPlanListFragment.scheduleDAO = scheduleDAO;
    }

    public static void injectSharedViewModel(AddMyPlanListFragment addMyPlanListFragment, MyPlanSharedViewModel myPlanSharedViewModel) {
        addMyPlanListFragment.sharedViewModel = myPlanSharedViewModel;
    }

    public static void injectViewModelFactory(AddMyPlanListFragment addMyPlanListFragment, ViewModelProvider.Factory factory) {
        addMyPlanListFragment.viewModelFactory = factory;
    }

    public void injectMembers(AddMyPlanListFragment addMyPlanListFragment) {
        BaseFragment_MembersInjector.injectBus(addMyPlanListFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(addMyPlanListFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(addMyPlanListFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(addMyPlanListFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(addMyPlanListFragment, this.navigationListenerProvider.get());
        injectViewModelFactory(addMyPlanListFragment, this.viewModelFactoryProvider.get());
        injectFacilityLocationRule(addMyPlanListFragment, this.facilityLocationRuleProvider.get());
        injectAcpUtils(addMyPlanListFragment, this.acpUtilsProvider.get());
        injectScheduleDAO(addMyPlanListFragment, this.scheduleDAOProvider.get());
        injectSharedViewModel(addMyPlanListFragment, this.sharedViewModelProvider.get());
        injectMyPlanRevampNavigationEntriesProvider(addMyPlanListFragment, this.myPlanRevampNavigationEntriesProvider.get());
        injectMyPlanTrackingHelper(addMyPlanListFragment, this.myPlanTrackingHelperProvider.get());
    }
}
