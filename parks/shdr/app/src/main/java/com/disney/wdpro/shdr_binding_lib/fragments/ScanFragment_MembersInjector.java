package com.disney.wdpro.shdr_binding_lib.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.shdr_binding_lib.BindingEnvironment;
import com.disney.wdpro.shdr_binding_lib.BindingNavigationEntriesProvider;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ScanFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<BindingEnvironment> environmentProvider;
    private final Provider<BindingNavigationEntriesProvider> navigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public ScanFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<BindingNavigationEntriesProvider> provider7, Provider<BindingEnvironment> provider8, Provider<ACPUtils> provider9) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.navigationEntriesProvider = provider7;
        this.environmentProvider = provider8;
        this.acpUtilsProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<BindingNavigationEntriesProvider> provider7, Provider<BindingEnvironment> provider8, Provider<ACPUtils> provider9) {
        return new ScanFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(ScanFragment scanFragment, ACPUtils aCPUtils) {
        scanFragment.acpUtils = aCPUtils;
    }

    public static void injectEnvironment(ScanFragment scanFragment, BindingEnvironment bindingEnvironment) {
        scanFragment.environment = bindingEnvironment;
    }

    public static void injectNavigationEntriesProvider(ScanFragment scanFragment, BindingNavigationEntriesProvider bindingNavigationEntriesProvider) {
        scanFragment.navigationEntriesProvider = bindingNavigationEntriesProvider;
    }

    public static void injectViewModelFactory(ScanFragment scanFragment, ViewModelProvider.Factory factory) {
        scanFragment.viewModelFactory = factory;
    }

    public void injectMembers(ScanFragment scanFragment) {
        BaseFragment_MembersInjector.injectBus(scanFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(scanFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(scanFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(scanFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(scanFragment, this.navigationListenerProvider.get());
        injectViewModelFactory(scanFragment, this.viewModelFactoryProvider.get());
        injectNavigationEntriesProvider(scanFragment, this.navigationEntriesProvider.get());
        injectEnvironment(scanFragment, this.environmentProvider.get());
        injectAcpUtils(scanFragment, this.acpUtilsProvider.get());
    }
}
