package com.disney.wdpro.zootopia_ui_lib.mailbox;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaNavigationEntriesProvider;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaMailBoxListActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<ZootopiaNavigationEntriesProvider> navigationEntriesProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ZootopiaZidInfoManager> zidInfoManagerProvider;

    public ZootopiaMailBoxListActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ACPUtils> provider6, Provider<ZootopiaZidInfoManager> provider7, Provider<ZootopiaNavigationEntriesProvider> provider8) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.zidInfoManagerProvider = provider7;
        this.navigationEntriesProvider = provider8;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ACPUtils> provider6, Provider<ZootopiaZidInfoManager> provider7, Provider<ZootopiaNavigationEntriesProvider> provider8) {
        return new ZootopiaMailBoxListActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectAcpUtils(ZootopiaMailBoxListActivity zootopiaMailBoxListActivity, ACPUtils aCPUtils) {
        zootopiaMailBoxListActivity.acpUtils = aCPUtils;
    }

    public static void injectNavigationEntriesProvider(ZootopiaMailBoxListActivity zootopiaMailBoxListActivity, ZootopiaNavigationEntriesProvider zootopiaNavigationEntriesProvider) {
        zootopiaMailBoxListActivity.navigationEntriesProvider = zootopiaNavigationEntriesProvider;
    }

    public static void injectZidInfoManager(ZootopiaMailBoxListActivity zootopiaMailBoxListActivity, ZootopiaZidInfoManager zootopiaZidInfoManager) {
        zootopiaMailBoxListActivity.zidInfoManager = zootopiaZidInfoManager;
    }

    public void injectMembers(ZootopiaMailBoxListActivity zootopiaMailBoxListActivity) {
        BaseActivity_MembersInjector.injectBus(zootopiaMailBoxListActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(zootopiaMailBoxListActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(zootopiaMailBoxListActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(zootopiaMailBoxListActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(zootopiaMailBoxListActivity, this.crashHelperProvider.get());
        injectAcpUtils(zootopiaMailBoxListActivity, this.acpUtilsProvider.get());
        injectZidInfoManager(zootopiaMailBoxListActivity, this.zidInfoManagerProvider.get());
        injectNavigationEntriesProvider(zootopiaMailBoxListActivity, this.navigationEntriesProvider.get());
    }
}
