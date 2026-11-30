package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment_MembersInjector;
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
import dagger.MembersInjector;
import dagger.internal.DoubleCheck;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SHDRExperienceDetailFragment_MembersInjector implements MembersInjector {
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
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;
    private final Provider<WaitTimesUpdateTask> waitTimesUpdateTaskLazyProvider;

    public SHDRExperienceDetailFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<WaitTimesUpdateTask> provider6, Provider<FacilityDetailScreenConfigsWrapper> provider7, Provider<Time> provider8, Provider<AssembleUpsellManager> provider9, Provider<FacilityDAO> provider10, Provider<FacilityNavigationEntriesProvider> provider11, Provider<FacetCategoryConfig> provider12, Provider<FacilityStatusRule> provider13, Provider<SchedulesFilter> provider14, Provider<SchedulesAndWaitTimesWrapper> provider15, Provider<FacilityLocationRule> provider16, Provider<FacilityUIManager> provider17, Provider<FacilityTypeContainer> provider18, Provider<ACPUtils> provider19, Provider<OAuthApiClient> provider20, Provider<ShareEnvironment> provider21, Provider<FinderShareViewModel> provider22, Provider<ViewModelProvider.Factory> provider23) {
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
        this.viewModelFactoryProvider = provider23;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<WaitTimesUpdateTask> provider6, Provider<FacilityDetailScreenConfigsWrapper> provider7, Provider<Time> provider8, Provider<AssembleUpsellManager> provider9, Provider<FacilityDAO> provider10, Provider<FacilityNavigationEntriesProvider> provider11, Provider<FacetCategoryConfig> provider12, Provider<FacilityStatusRule> provider13, Provider<SchedulesFilter> provider14, Provider<SchedulesAndWaitTimesWrapper> provider15, Provider<FacilityLocationRule> provider16, Provider<FacilityUIManager> provider17, Provider<FacilityTypeContainer> provider18, Provider<ACPUtils> provider19, Provider<OAuthApiClient> provider20, Provider<ShareEnvironment> provider21, Provider<FinderShareViewModel> provider22, Provider<ViewModelProvider.Factory> provider23) {
        return new SHDRExperienceDetailFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, provider21, provider22, provider23);
    }

    public static void injectViewModelFactory(SHDRExperienceDetailFragment sHDRExperienceDetailFragment, ViewModelProvider.Factory factory) {
        sHDRExperienceDetailFragment.viewModelFactory = factory;
    }

    public void injectMembers(SHDRExperienceDetailFragment sHDRExperienceDetailFragment) {
        BaseFragment_MembersInjector.injectBus(sHDRExperienceDetailFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(sHDRExperienceDetailFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(sHDRExperienceDetailFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(sHDRExperienceDetailFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(sHDRExperienceDetailFragment, this.navigationListenerProvider.get());
        FinderDetailFragment_MembersInjector.injectWaitTimesUpdateTaskLazy(sHDRExperienceDetailFragment, DoubleCheck.lazy(this.waitTimesUpdateTaskLazyProvider));
        FinderDetailFragment_MembersInjector.injectFacilityDetailScreenConfigsWrapper(sHDRExperienceDetailFragment, this.facilityDetailScreenConfigsWrapperProvider.get());
        FinderDetailFragment_MembersInjector.injectTime(sHDRExperienceDetailFragment, this.timeProvider.get());
        FinderDetailFragment_MembersInjector.injectAssembleUpsellManager(sHDRExperienceDetailFragment, this.assembleUpsellManagerProvider.get());
        FinderDetailFragment_MembersInjector.injectFacilityDAO(sHDRExperienceDetailFragment, this.facilityDAOProvider.get());
        FinderDetailFragment_MembersInjector.injectNavigator(sHDRExperienceDetailFragment, this.navigatorProvider.get());
        FinderDetailFragment_MembersInjector.injectFacetCategoryConfig(sHDRExperienceDetailFragment, this.facetCategoryConfigProvider.get());
        FinderDetailFragment_MembersInjector.injectFacilityStatusRule(sHDRExperienceDetailFragment, this.facilityStatusRuleProvider.get());
        FinderDetailFragment_MembersInjector.injectSchedulesFilter(sHDRExperienceDetailFragment, this.schedulesFilterProvider.get());
        FinderDetailFragment_MembersInjector.injectSchedulesAndWaitTimesWrapper(sHDRExperienceDetailFragment, this.schedulesAndWaitTimesWrapperProvider.get());
        FinderDetailFragment_MembersInjector.injectFacilityLocationRule(sHDRExperienceDetailFragment, this.facilityLocationRuleProvider.get());
        FinderDetailFragment_MembersInjector.injectFacilityUIManager(sHDRExperienceDetailFragment, this.facilityUIManagerProvider.get());
        FinderDetailFragment_MembersInjector.injectFacilityTypeContainer(sHDRExperienceDetailFragment, this.facilityTypeContainerProvider.get());
        FinderDetailFragment_MembersInjector.injectAuthenticationManager(sHDRExperienceDetailFragment, this.authenticationManagerProvider.get());
        FinderDetailFragment_MembersInjector.injectAcpUtils(sHDRExperienceDetailFragment, this.acpUtilsProvider.get());
        FinderDetailFragment_MembersInjector.injectHttpApiClient(sHDRExperienceDetailFragment, this.httpApiClientProvider.get());
        FinderDetailFragment_MembersInjector.injectShareEnvironment(sHDRExperienceDetailFragment, this.shareEnvironmentProvider.get());
        FinderDetailFragment_MembersInjector.injectFinderShareViewModel(sHDRExperienceDetailFragment, this.finderShareViewModelProvider.get());
        injectViewModelFactory(sHDRExperienceDetailFragment, this.viewModelFactoryProvider.get());
    }
}
