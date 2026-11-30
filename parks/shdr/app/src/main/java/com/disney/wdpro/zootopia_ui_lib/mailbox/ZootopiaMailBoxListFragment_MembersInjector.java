package com.disney.wdpro.zootopia_ui_lib.mailbox;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaNavigationEntriesProvider;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaMailBoxListFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<ZootopiaMailBoxViewModel> mailBoxViewModelProvider;
    private final Provider<ZootopiaNavigationEntriesProvider> navigationEntryProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;
    private final Provider<ZootopiaZidInfoManager> zidInfoManagerProvider;

    public ZootopiaMailBoxListFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<ZootopiaMailBoxViewModel> provider7, Provider<ACPUtils> provider8, Provider<ZootopiaZidInfoManager> provider9, Provider<ZootopiaNavigationEntriesProvider> provider10) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.mailBoxViewModelProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.zidInfoManagerProvider = provider9;
        this.navigationEntryProvider = provider10;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<ZootopiaMailBoxViewModel> provider7, Provider<ACPUtils> provider8, Provider<ZootopiaZidInfoManager> provider9, Provider<ZootopiaNavigationEntriesProvider> provider10) {
        return new ZootopiaMailBoxListFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static void injectAcpUtils(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, ACPUtils aCPUtils) {
        zootopiaMailBoxListFragment.acpUtils = aCPUtils;
    }

    public static void injectMailBoxViewModel(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, ZootopiaMailBoxViewModel zootopiaMailBoxViewModel) {
        zootopiaMailBoxListFragment.mailBoxViewModel = zootopiaMailBoxViewModel;
    }

    public static void injectNavigationEntryProvider(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, ZootopiaNavigationEntriesProvider zootopiaNavigationEntriesProvider) {
        zootopiaMailBoxListFragment.navigationEntryProvider = zootopiaNavigationEntriesProvider;
    }

    public static void injectViewModelFactory(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, ViewModelProvider.Factory factory) {
        zootopiaMailBoxListFragment.viewModelFactory = factory;
    }

    public static void injectZidInfoManager(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, ZootopiaZidInfoManager zootopiaZidInfoManager) {
        zootopiaMailBoxListFragment.zidInfoManager = zootopiaZidInfoManager;
    }

    public void injectMembers(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment) {
        BaseFragment_MembersInjector.injectBus(zootopiaMailBoxListFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(zootopiaMailBoxListFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(zootopiaMailBoxListFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(zootopiaMailBoxListFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(zootopiaMailBoxListFragment, this.navigationListenerProvider.get());
        injectViewModelFactory(zootopiaMailBoxListFragment, this.viewModelFactoryProvider.get());
        injectMailBoxViewModel(zootopiaMailBoxListFragment, this.mailBoxViewModelProvider.get());
        injectAcpUtils(zootopiaMailBoxListFragment, this.acpUtilsProvider.get());
        injectZidInfoManager(zootopiaMailBoxListFragment, this.zidInfoManagerProvider.get());
        injectNavigationEntryProvider(zootopiaMailBoxListFragment, this.navigationEntryProvider.get());
    }
}
