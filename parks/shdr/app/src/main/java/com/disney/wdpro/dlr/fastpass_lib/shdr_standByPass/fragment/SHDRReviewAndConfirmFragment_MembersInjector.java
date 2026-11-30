package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDRSBPTrackingHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SHDRReviewAndConfirmFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<Time> timeProvider;
    private final Provider<SHDRSBPTrackingHelper> trackingHelperProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public SHDRReviewAndConfirmFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<ACPUtils> provider7, Provider<Time> provider8, Provider<SHDRSBPTrackingHelper> provider9) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.acpUtilsProvider = provider7;
        this.timeProvider = provider8;
        this.trackingHelperProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<ACPUtils> provider7, Provider<Time> provider8, Provider<SHDRSBPTrackingHelper> provider9) {
        return new SHDRReviewAndConfirmFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment, ACPUtils aCPUtils) {
        sHDRReviewAndConfirmFragment.acpUtils = aCPUtils;
    }

    public static void injectTime(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment, Time time) {
        sHDRReviewAndConfirmFragment.time = time;
    }

    public static void injectTrackingHelper(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment, SHDRSBPTrackingHelper sHDRSBPTrackingHelper) {
        sHDRReviewAndConfirmFragment.trackingHelper = sHDRSBPTrackingHelper;
    }

    public static void injectViewModelFactory(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment, ViewModelProvider.Factory factory) {
        sHDRReviewAndConfirmFragment.viewModelFactory = factory;
    }

    public void injectMembers(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment) {
        BaseFragment_MembersInjector.injectBus(sHDRReviewAndConfirmFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(sHDRReviewAndConfirmFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(sHDRReviewAndConfirmFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(sHDRReviewAndConfirmFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(sHDRReviewAndConfirmFragment, this.navigationListenerProvider.get());
        injectViewModelFactory(sHDRReviewAndConfirmFragment, this.viewModelFactoryProvider.get());
        injectAcpUtils(sHDRReviewAndConfirmFragment, this.acpUtilsProvider.get());
        injectTime(sHDRReviewAndConfirmFragment, this.timeProvider.get());
        injectTrackingHelper(sHDRReviewAndConfirmFragment, this.trackingHelperProvider.get());
    }
}
