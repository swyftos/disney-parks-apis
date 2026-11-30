package com.disney.wdpro.myplanrevamp.activities;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HistoryPlanDetailActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;
    private final Provider<MyPlanRevampNavigationEntriesProvider> myPlanRevampNavigationEntriesProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ShareEnvironment> shareEnvironmentProvider;
    private final Provider<MyPlanSharedViewModel> sharedViewModelProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public HistoryPlanDetailActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<MyPlanTrackingHelper> provider7, Provider<ACPUtils> provider8, Provider<ShareEnvironment> provider9, Provider<OAuthApiClient> provider10, Provider<MyPlanRevampNavigationEntriesProvider> provider11, Provider<MyPlanSharedViewModel> provider12) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.myPlanTrackingHelperProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.shareEnvironmentProvider = provider9;
        this.httpApiClientProvider = provider10;
        this.myPlanRevampNavigationEntriesProvider = provider11;
        this.sharedViewModelProvider = provider12;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<MyPlanTrackingHelper> provider7, Provider<ACPUtils> provider8, Provider<ShareEnvironment> provider9, Provider<OAuthApiClient> provider10, Provider<MyPlanRevampNavigationEntriesProvider> provider11, Provider<MyPlanSharedViewModel> provider12) {
        return new HistoryPlanDetailActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static void injectAcpUtils(HistoryPlanDetailActivity historyPlanDetailActivity, ACPUtils aCPUtils) {
        historyPlanDetailActivity.acpUtils = aCPUtils;
    }

    public static void injectAuthenticationManager(HistoryPlanDetailActivity historyPlanDetailActivity, AuthenticationManager authenticationManager) {
        historyPlanDetailActivity.authenticationManager = authenticationManager;
    }

    public static void injectHttpApiClient(HistoryPlanDetailActivity historyPlanDetailActivity, OAuthApiClient oAuthApiClient) {
        historyPlanDetailActivity.httpApiClient = oAuthApiClient;
    }

    public static void injectMyPlanRevampNavigationEntriesProvider(HistoryPlanDetailActivity historyPlanDetailActivity, MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        historyPlanDetailActivity.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public static void injectMyPlanTrackingHelper(HistoryPlanDetailActivity historyPlanDetailActivity, MyPlanTrackingHelper myPlanTrackingHelper) {
        historyPlanDetailActivity.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public static void injectShareEnvironment(HistoryPlanDetailActivity historyPlanDetailActivity, ShareEnvironment shareEnvironment) {
        historyPlanDetailActivity.shareEnvironment = shareEnvironment;
    }

    public static void injectSharedViewModel(HistoryPlanDetailActivity historyPlanDetailActivity, MyPlanSharedViewModel myPlanSharedViewModel) {
        historyPlanDetailActivity.sharedViewModel = myPlanSharedViewModel;
    }

    public static void injectViewModelFactory(HistoryPlanDetailActivity historyPlanDetailActivity, ViewModelProvider.Factory factory) {
        historyPlanDetailActivity.viewModelFactory = factory;
    }

    public void injectMembers(HistoryPlanDetailActivity historyPlanDetailActivity) {
        BaseActivity_MembersInjector.injectBus(historyPlanDetailActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(historyPlanDetailActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(historyPlanDetailActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(historyPlanDetailActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(historyPlanDetailActivity, this.crashHelperProvider.get());
        injectViewModelFactory(historyPlanDetailActivity, this.viewModelFactoryProvider.get());
        injectMyPlanTrackingHelper(historyPlanDetailActivity, this.myPlanTrackingHelperProvider.get());
        injectAcpUtils(historyPlanDetailActivity, this.acpUtilsProvider.get());
        injectShareEnvironment(historyPlanDetailActivity, this.shareEnvironmentProvider.get());
        injectHttpApiClient(historyPlanDetailActivity, this.httpApiClientProvider.get());
        injectMyPlanRevampNavigationEntriesProvider(historyPlanDetailActivity, this.myPlanRevampNavigationEntriesProvider.get());
        injectAuthenticationManager(historyPlanDetailActivity, this.authenticationManagerProvider.get());
        injectSharedViewModel(historyPlanDetailActivity, this.sharedViewModelProvider.get());
    }
}
