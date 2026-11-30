package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.manager.AssembleUpsellManager;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FacilityDetailScreenConfigsWrapper;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.SchedulesFilter;
import com.disney.wdpro.facilityui.util.WaitTimesUpdateTask;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DoubleCheck;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AssembleUpsellManager> assembleUpsellManagerProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacetCategoryConfig> facetCategoryConfigProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<FacilityDetailScreenConfigsWrapper> facilityDetailScreenConfigsWrapperProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<FacilityTypeContainer> facilityTypeContainerProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<FinderShareViewModel> finderShareViewModelProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<FacilityNavigationEntriesProvider> navigatorProvider;
    private final Provider<SchedulesAndWaitTimesWrapper> schedulesAndWaitTimesWrapperProvider;
    private final Provider<SchedulesFilter> schedulesFilterProvider;
    private final Provider<ShareEnvironment> shareEnvironmentProvider;
    private final Provider<Time> timeProvider;
    private final Provider<WaitTimesUpdateTask> waitTimesUpdateTaskLazyProvider;

    public FinderDetailFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<WaitTimesUpdateTask> provider6, Provider<FacilityDetailScreenConfigsWrapper> provider7, Provider<Time> provider8, Provider<AssembleUpsellManager> provider9, Provider<FacilityDAO> provider10, Provider<FacilityNavigationEntriesProvider> provider11, Provider<FacetCategoryConfig> provider12, Provider<FacilityStatusRule> provider13, Provider<SchedulesFilter> provider14, Provider<SchedulesAndWaitTimesWrapper> provider15, Provider<FacilityLocationRule> provider16, Provider<FacilityUIManager> provider17, Provider<FacilityTypeContainer> provider18, Provider<ACPUtils> provider19, Provider<OAuthApiClient> provider20, Provider<ShareEnvironment> provider21, Provider<FinderShareViewModel> provider22) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.waitTimesUpdateTaskLazyProvider = provider6;
        this.facilityDetailScreenConfigsWrapperProvider = provider7;
        this.timeProvider = provider8;
        this.assembleUpsellManagerProvider = provider9;
        this.facilityDAOProvider = provider10;
        this.navigatorProvider = provider11;
        this.facetCategoryConfigProvider = provider12;
        this.facilityStatusRuleProvider = provider13;
        this.schedulesFilterProvider = provider14;
        this.schedulesAndWaitTimesWrapperProvider = provider15;
        this.facilityLocationRuleProvider = provider16;
        this.facilityUIManagerProvider = provider17;
        this.facilityTypeContainerProvider = provider18;
        this.acpUtilsProvider = provider19;
        this.httpApiClientProvider = provider20;
        this.shareEnvironmentProvider = provider21;
        this.finderShareViewModelProvider = provider22;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<WaitTimesUpdateTask> provider6, Provider<FacilityDetailScreenConfigsWrapper> provider7, Provider<Time> provider8, Provider<AssembleUpsellManager> provider9, Provider<FacilityDAO> provider10, Provider<FacilityNavigationEntriesProvider> provider11, Provider<FacetCategoryConfig> provider12, Provider<FacilityStatusRule> provider13, Provider<SchedulesFilter> provider14, Provider<SchedulesAndWaitTimesWrapper> provider15, Provider<FacilityLocationRule> provider16, Provider<FacilityUIManager> provider17, Provider<FacilityTypeContainer> provider18, Provider<ACPUtils> provider19, Provider<OAuthApiClient> provider20, Provider<ShareEnvironment> provider21, Provider<FinderShareViewModel> provider22) {
        return new FinderDetailFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, provider21, provider22);
    }

    public static void injectAcpUtils(FinderDetailFragment finderDetailFragment, ACPUtils aCPUtils) {
        finderDetailFragment.acpUtils = aCPUtils;
    }

    public static void injectAssembleUpsellManager(FinderDetailFragment finderDetailFragment, AssembleUpsellManager assembleUpsellManager) {
        finderDetailFragment.assembleUpsellManager = assembleUpsellManager;
    }

    public static void injectAuthenticationManager(FinderDetailFragment finderDetailFragment, AuthenticationManager authenticationManager) {
        finderDetailFragment.authenticationManager = authenticationManager;
    }

    public static void injectFacetCategoryConfig(FinderDetailFragment finderDetailFragment, FacetCategoryConfig facetCategoryConfig) {
        finderDetailFragment.facetCategoryConfig = facetCategoryConfig;
    }

    public static void injectFacilityDAO(FinderDetailFragment finderDetailFragment, FacilityDAO facilityDAO) {
        finderDetailFragment.facilityDAO = facilityDAO;
    }

    public static void injectFacilityDetailScreenConfigsWrapper(FinderDetailFragment finderDetailFragment, FacilityDetailScreenConfigsWrapper facilityDetailScreenConfigsWrapper) {
        finderDetailFragment.facilityDetailScreenConfigsWrapper = facilityDetailScreenConfigsWrapper;
    }

    public static void injectFacilityLocationRule(FinderDetailFragment finderDetailFragment, FacilityLocationRule facilityLocationRule) {
        finderDetailFragment.facilityLocationRule = facilityLocationRule;
    }

    public static void injectFacilityStatusRule(FinderDetailFragment finderDetailFragment, FacilityStatusRule facilityStatusRule) {
        finderDetailFragment.facilityStatusRule = facilityStatusRule;
    }

    public static void injectFacilityTypeContainer(FinderDetailFragment finderDetailFragment, FacilityTypeContainer facilityTypeContainer) {
        finderDetailFragment.facilityTypeContainer = facilityTypeContainer;
    }

    public static void injectFacilityUIManager(FinderDetailFragment finderDetailFragment, FacilityUIManager facilityUIManager) {
        finderDetailFragment.facilityUIManager = facilityUIManager;
    }

    public static void injectFinderShareViewModel(FinderDetailFragment finderDetailFragment, FinderShareViewModel finderShareViewModel) {
        finderDetailFragment.finderShareViewModel = finderShareViewModel;
    }

    public static void injectHttpApiClient(FinderDetailFragment finderDetailFragment, OAuthApiClient oAuthApiClient) {
        finderDetailFragment.httpApiClient = oAuthApiClient;
    }

    public static void injectNavigator(FinderDetailFragment finderDetailFragment, FacilityNavigationEntriesProvider facilityNavigationEntriesProvider) {
        finderDetailFragment.navigator = facilityNavigationEntriesProvider;
    }

    public static void injectSchedulesAndWaitTimesWrapper(FinderDetailFragment finderDetailFragment, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper) {
        finderDetailFragment.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
    }

    public static void injectSchedulesFilter(FinderDetailFragment finderDetailFragment, SchedulesFilter schedulesFilter) {
        finderDetailFragment.schedulesFilter = schedulesFilter;
    }

    public static void injectShareEnvironment(FinderDetailFragment finderDetailFragment, ShareEnvironment shareEnvironment) {
        finderDetailFragment.shareEnvironment = shareEnvironment;
    }

    public static void injectTime(FinderDetailFragment finderDetailFragment, Time time) {
        finderDetailFragment.time = time;
    }

    public static void injectWaitTimesUpdateTaskLazy(FinderDetailFragment finderDetailFragment, Lazy lazy) {
        finderDetailFragment.waitTimesUpdateTaskLazy = lazy;
    }

    public void injectMembers(FinderDetailFragment finderDetailFragment) {
        BaseFragment_MembersInjector.injectBus(finderDetailFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(finderDetailFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(finderDetailFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(finderDetailFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(finderDetailFragment, this.navigationListenerProvider.get());
        injectWaitTimesUpdateTaskLazy(finderDetailFragment, DoubleCheck.lazy(this.waitTimesUpdateTaskLazyProvider));
        injectFacilityDetailScreenConfigsWrapper(finderDetailFragment, this.facilityDetailScreenConfigsWrapperProvider.get());
        injectTime(finderDetailFragment, this.timeProvider.get());
        injectAssembleUpsellManager(finderDetailFragment, this.assembleUpsellManagerProvider.get());
        injectFacilityDAO(finderDetailFragment, this.facilityDAOProvider.get());
        injectNavigator(finderDetailFragment, this.navigatorProvider.get());
        injectFacetCategoryConfig(finderDetailFragment, this.facetCategoryConfigProvider.get());
        injectFacilityStatusRule(finderDetailFragment, this.facilityStatusRuleProvider.get());
        injectSchedulesFilter(finderDetailFragment, this.schedulesFilterProvider.get());
        injectSchedulesAndWaitTimesWrapper(finderDetailFragment, this.schedulesAndWaitTimesWrapperProvider.get());
        injectFacilityLocationRule(finderDetailFragment, this.facilityLocationRuleProvider.get());
        injectFacilityUIManager(finderDetailFragment, this.facilityUIManagerProvider.get());
        injectFacilityTypeContainer(finderDetailFragment, this.facilityTypeContainerProvider.get());
        injectAuthenticationManager(finderDetailFragment, this.authenticationManagerProvider.get());
        injectAcpUtils(finderDetailFragment, this.acpUtilsProvider.get());
        injectHttpApiClient(finderDetailFragment, this.httpApiClientProvider.get());
        injectShareEnvironment(finderDetailFragment, this.shareEnvironmentProvider.get());
        injectFinderShareViewModel(finderDetailFragment, this.finderShareViewModelProvider.get());
    }
}
