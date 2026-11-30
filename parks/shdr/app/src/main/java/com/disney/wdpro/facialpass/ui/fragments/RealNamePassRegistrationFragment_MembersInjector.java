package com.disney.wdpro.facialpass.ui.fragments;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.facialpass.di.FacialNavigationEntriesProvider;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class RealNamePassRegistrationFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<FacialPassEnvironment> facialPassEnvironmentProvider;
    private final Provider<FacialNavigationEntriesProvider> navigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public RealNamePassRegistrationFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<FacialPassEnvironment> provider7, Provider<FacialNavigationEntriesProvider> provider8) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.facialPassEnvironmentProvider = provider7;
        this.navigationEntriesProvider = provider8;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ACPUtils> provider6, Provider<FacialPassEnvironment> provider7, Provider<FacialNavigationEntriesProvider> provider8) {
        return new RealNamePassRegistrationFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectAcpUtils(RealNamePassRegistrationFragment realNamePassRegistrationFragment, ACPUtils aCPUtils) {
        realNamePassRegistrationFragment.acpUtils = aCPUtils;
    }

    public static void injectFacialPassEnvironment(RealNamePassRegistrationFragment realNamePassRegistrationFragment, FacialPassEnvironment facialPassEnvironment) {
        realNamePassRegistrationFragment.facialPassEnvironment = facialPassEnvironment;
    }

    public static void injectNavigationEntriesProvider(RealNamePassRegistrationFragment realNamePassRegistrationFragment, FacialNavigationEntriesProvider facialNavigationEntriesProvider) {
        realNamePassRegistrationFragment.navigationEntriesProvider = facialNavigationEntriesProvider;
    }

    public void injectMembers(RealNamePassRegistrationFragment realNamePassRegistrationFragment) {
        BaseFragment_MembersInjector.injectBus(realNamePassRegistrationFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(realNamePassRegistrationFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(realNamePassRegistrationFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(realNamePassRegistrationFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(realNamePassRegistrationFragment, this.navigationListenerProvider.get());
        injectAcpUtils(realNamePassRegistrationFragment, this.acpUtilsProvider.get());
        injectFacialPassEnvironment(realNamePassRegistrationFragment, this.facialPassEnvironmentProvider.get());
        injectNavigationEntriesProvider(realNamePassRegistrationFragment, this.navigationEntriesProvider.get());
    }
}
