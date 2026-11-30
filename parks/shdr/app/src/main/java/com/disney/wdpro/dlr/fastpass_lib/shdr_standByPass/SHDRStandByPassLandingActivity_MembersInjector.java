package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.dlr.fastpass_lib.common.DLRFastPassNavigationEntriesProvider;
import com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassEnvironment;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDRSBPTrackingHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SHDRStandByPassLandingActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<DLRFastPassEnvironment> dlrFastPassEnvironmentProvider;
    private final Provider<DLRFastPassNavigationEntriesProvider> navigationEntryProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<SHDRSBPTrackingHelper> trackingHelperProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public SHDRStandByPassLandingActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<DLRFastPassNavigationEntriesProvider> provider7, Provider<DLRFastPassEnvironment> provider8, Provider<ACPUtils> provider9, Provider<SHDRSBPTrackingHelper> provider10) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.navigationEntryProvider = provider7;
        this.dlrFastPassEnvironmentProvider = provider8;
        this.acpUtilsProvider = provider9;
        this.trackingHelperProvider = provider10;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<DLRFastPassNavigationEntriesProvider> provider7, Provider<DLRFastPassEnvironment> provider8, Provider<ACPUtils> provider9, Provider<SHDRSBPTrackingHelper> provider10) {
        return new SHDRStandByPassLandingActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectAcpUtils(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity, ACPUtils aCPUtils) {
        sHDRStandByPassLandingActivity.acpUtils = aCPUtils;
    }

    public static void injectDlrFastPassEnvironment(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity, DLRFastPassEnvironment dLRFastPassEnvironment) {
        sHDRStandByPassLandingActivity.dlrFastPassEnvironment = dLRFastPassEnvironment;
    }

    public static void injectNavigationEntryProvider(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity, DLRFastPassNavigationEntriesProvider dLRFastPassNavigationEntriesProvider) {
        sHDRStandByPassLandingActivity.navigationEntryProvider = dLRFastPassNavigationEntriesProvider;
    }

    public static void injectTrackingHelper(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity, SHDRSBPTrackingHelper sHDRSBPTrackingHelper) {
        sHDRStandByPassLandingActivity.trackingHelper = sHDRSBPTrackingHelper;
    }

    public static void injectViewModelFactory(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity, ViewModelProvider.Factory factory) {
        sHDRStandByPassLandingActivity.viewModelFactory = factory;
    }

    public void injectMembers(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity) {
        BaseActivity_MembersInjector.injectBus(sHDRStandByPassLandingActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(sHDRStandByPassLandingActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(sHDRStandByPassLandingActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(sHDRStandByPassLandingActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(sHDRStandByPassLandingActivity, this.crashHelperProvider.get());
        injectViewModelFactory(sHDRStandByPassLandingActivity, this.viewModelFactoryProvider.get());
        injectNavigationEntryProvider(sHDRStandByPassLandingActivity, this.navigationEntryProvider.get());
        injectDlrFastPassEnvironment(sHDRStandByPassLandingActivity, this.dlrFastPassEnvironmentProvider.get());
        injectAcpUtils(sHDRStandByPassLandingActivity, this.acpUtilsProvider.get());
        injectTrackingHelper(sHDRStandByPassLandingActivity, this.trackingHelperProvider.get());
    }
}
