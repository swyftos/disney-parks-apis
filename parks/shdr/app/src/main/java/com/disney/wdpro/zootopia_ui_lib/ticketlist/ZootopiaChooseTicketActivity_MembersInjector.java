package com.disney.wdpro.zootopia_ui_lib.ticketlist;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaEnvironment;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaNavigationEntriesProvider;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaChooseTicketActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<ZootopiaEnvironment> dlrFastPassEnvironmentProvider;
    private final Provider<ZootopiaNavigationEntriesProvider> navigationEntryProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public ZootopiaChooseTicketActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<ZootopiaNavigationEntriesProvider> provider7, Provider<ZootopiaEnvironment> provider8, Provider<ACPUtils> provider9) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.navigationEntryProvider = provider7;
        this.dlrFastPassEnvironmentProvider = provider8;
        this.acpUtilsProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<ZootopiaNavigationEntriesProvider> provider7, Provider<ZootopiaEnvironment> provider8, Provider<ACPUtils> provider9) {
        return new ZootopiaChooseTicketActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(ZootopiaChooseTicketActivity zootopiaChooseTicketActivity, ACPUtils aCPUtils) {
        zootopiaChooseTicketActivity.acpUtils = aCPUtils;
    }

    public static void injectDlrFastPassEnvironment(ZootopiaChooseTicketActivity zootopiaChooseTicketActivity, ZootopiaEnvironment zootopiaEnvironment) {
        zootopiaChooseTicketActivity.dlrFastPassEnvironment = zootopiaEnvironment;
    }

    public static void injectNavigationEntryProvider(ZootopiaChooseTicketActivity zootopiaChooseTicketActivity, ZootopiaNavigationEntriesProvider zootopiaNavigationEntriesProvider) {
        zootopiaChooseTicketActivity.navigationEntryProvider = zootopiaNavigationEntriesProvider;
    }

    public static void injectViewModelFactory(ZootopiaChooseTicketActivity zootopiaChooseTicketActivity, ViewModelProvider.Factory factory) {
        zootopiaChooseTicketActivity.viewModelFactory = factory;
    }

    public void injectMembers(ZootopiaChooseTicketActivity zootopiaChooseTicketActivity) {
        BaseActivity_MembersInjector.injectBus(zootopiaChooseTicketActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(zootopiaChooseTicketActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(zootopiaChooseTicketActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(zootopiaChooseTicketActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(zootopiaChooseTicketActivity, this.crashHelperProvider.get());
        injectViewModelFactory(zootopiaChooseTicketActivity, this.viewModelFactoryProvider.get());
        injectNavigationEntryProvider(zootopiaChooseTicketActivity, this.navigationEntryProvider.get());
        injectDlrFastPassEnvironment(zootopiaChooseTicketActivity, this.dlrFastPassEnvironmentProvider.get());
        injectAcpUtils(zootopiaChooseTicketActivity, this.acpUtilsProvider.get());
    }
}
