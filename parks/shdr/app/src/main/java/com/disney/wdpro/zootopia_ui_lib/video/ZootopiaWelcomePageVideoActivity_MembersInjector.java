package com.disney.wdpro.zootopia_ui_lib.video;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaNavigationEntriesProvider;
import com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntranceHelper;
import com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntryManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaWelcomePageVideoActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<ZootopiaEntryManager> entryManagerProvider;
    private final Provider<ZootopiaNavigationEntriesProvider> navigationEntryProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ZootopiaEntranceHelper> zootopiaEntranceHelperProvider;

    public ZootopiaWelcomePageVideoActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ZootopiaEntryManager> provider6, Provider<ZootopiaEntranceHelper> provider7, Provider<ZootopiaNavigationEntriesProvider> provider8, Provider<ACPUtils> provider9) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.entryManagerProvider = provider6;
        this.zootopiaEntranceHelperProvider = provider7;
        this.navigationEntryProvider = provider8;
        this.acpUtilsProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ZootopiaEntryManager> provider6, Provider<ZootopiaEntranceHelper> provider7, Provider<ZootopiaNavigationEntriesProvider> provider8, Provider<ACPUtils> provider9) {
        return new ZootopiaWelcomePageVideoActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(ZootopiaWelcomePageVideoActivity zootopiaWelcomePageVideoActivity, ACPUtils aCPUtils) {
        zootopiaWelcomePageVideoActivity.acpUtils = aCPUtils;
    }

    public static void injectEntryManager(ZootopiaWelcomePageVideoActivity zootopiaWelcomePageVideoActivity, ZootopiaEntryManager zootopiaEntryManager) {
        zootopiaWelcomePageVideoActivity.entryManager = zootopiaEntryManager;
    }

    public static void injectNavigationEntryProvider(ZootopiaWelcomePageVideoActivity zootopiaWelcomePageVideoActivity, ZootopiaNavigationEntriesProvider zootopiaNavigationEntriesProvider) {
        zootopiaWelcomePageVideoActivity.navigationEntryProvider = zootopiaNavigationEntriesProvider;
    }

    public static void injectZootopiaEntranceHelper(ZootopiaWelcomePageVideoActivity zootopiaWelcomePageVideoActivity, ZootopiaEntranceHelper zootopiaEntranceHelper) {
        zootopiaWelcomePageVideoActivity.zootopiaEntranceHelper = zootopiaEntranceHelper;
    }

    public void injectMembers(ZootopiaWelcomePageVideoActivity zootopiaWelcomePageVideoActivity) {
        BaseActivity_MembersInjector.injectBus(zootopiaWelcomePageVideoActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(zootopiaWelcomePageVideoActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(zootopiaWelcomePageVideoActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(zootopiaWelcomePageVideoActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(zootopiaWelcomePageVideoActivity, this.crashHelperProvider.get());
        injectEntryManager(zootopiaWelcomePageVideoActivity, this.entryManagerProvider.get());
        injectZootopiaEntranceHelper(zootopiaWelcomePageVideoActivity, this.zootopiaEntranceHelperProvider.get());
        injectNavigationEntryProvider(zootopiaWelcomePageVideoActivity, this.navigationEntryProvider.get());
        injectAcpUtils(zootopiaWelcomePageVideoActivity, this.acpUtilsProvider.get());
    }
}
