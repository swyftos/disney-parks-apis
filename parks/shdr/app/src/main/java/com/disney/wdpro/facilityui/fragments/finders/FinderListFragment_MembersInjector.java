package com.disney.wdpro.facilityui.fragments.finders;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.adapters.FinderListAdapter;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.manager.FinderReminderCallManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderListFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacilityTypeContainer> facilityTypeContainerProvider;
    private final Provider<FinderListAdapter> finderListAdapterProvider;
    private final Provider<FinderReminderCallManager> finderReminderCallManagerProvider;
    private final Provider<FacilityNavigationEntriesProvider> navigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<Time> timeProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public FinderListFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<FinderListAdapter> provider6, Provider<FacilityTypeContainer> provider7, Provider<Time> provider8, Provider<ViewModelProvider.Factory> provider9, Provider<ACPUtils> provider10, Provider<FinderReminderCallManager> provider11, Provider<FacilityNavigationEntriesProvider> provider12) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.finderListAdapterProvider = provider6;
        this.facilityTypeContainerProvider = provider7;
        this.timeProvider = provider8;
        this.viewModelFactoryProvider = provider9;
        this.acpUtilsProvider = provider10;
        this.finderReminderCallManagerProvider = provider11;
        this.navigationEntriesProvider = provider12;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<FinderListAdapter> provider6, Provider<FacilityTypeContainer> provider7, Provider<Time> provider8, Provider<ViewModelProvider.Factory> provider9, Provider<ACPUtils> provider10, Provider<FinderReminderCallManager> provider11, Provider<FacilityNavigationEntriesProvider> provider12) {
        return new FinderListFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectAcpUtils(FinderListFragment finderListFragment, ACPUtils aCPUtils) {
        finderListFragment.acpUtils = aCPUtils;
    }

    public static void injectFacilityTypeContainer(FinderListFragment finderListFragment, FacilityTypeContainer facilityTypeContainer) {
        finderListFragment.facilityTypeContainer = facilityTypeContainer;
    }

    public static void injectFinderListAdapter(FinderListFragment finderListFragment, FinderListAdapter finderListAdapter) {
        finderListFragment.finderListAdapter = finderListAdapter;
    }

    public static void injectFinderReminderCallManager(FinderListFragment finderListFragment, FinderReminderCallManager finderReminderCallManager) {
        finderListFragment.finderReminderCallManager = finderReminderCallManager;
    }

    public static void injectNavigationEntriesProvider(FinderListFragment finderListFragment, FacilityNavigationEntriesProvider facilityNavigationEntriesProvider) {
        finderListFragment.navigationEntriesProvider = facilityNavigationEntriesProvider;
    }

    public static void injectTime(FinderListFragment finderListFragment, Time time) {
        finderListFragment.time = time;
    }

    public static void injectViewModelFactory(FinderListFragment finderListFragment, ViewModelProvider.Factory factory) {
        finderListFragment.viewModelFactory = factory;
    }

    public void injectMembers(FinderListFragment finderListFragment) {
        BaseFragment_MembersInjector.injectBus(finderListFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(finderListFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(finderListFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(finderListFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(finderListFragment, this.navigationListenerProvider.get());
        injectFinderListAdapter(finderListFragment, this.finderListAdapterProvider.get());
        injectFacilityTypeContainer(finderListFragment, this.facilityTypeContainerProvider.get());
        injectTime(finderListFragment, this.timeProvider.get());
        injectViewModelFactory(finderListFragment, this.viewModelFactoryProvider.get());
        injectAcpUtils(finderListFragment, this.acpUtilsProvider.get());
        injectFinderReminderCallManager(finderListFragment, this.finderReminderCallManagerProvider.get());
        injectNavigationEntriesProvider(finderListFragment, this.navigationEntriesProvider.get());
    }
}
