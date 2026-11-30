package com.disney.wdpro.zootopia_ui_lib.ticketlist;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.guestphotolib.services.GuestImageHttpClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaChooseTicketFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<GuestImageHttpClient> guestImageHttpClientProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;
    private final Provider<ZootopiaZidInfoManager> zidInfoManagerProvider;

    public ZootopiaChooseTicketFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<GuestImageHttpClient> provider7, Provider<ACPUtils> provider8, Provider<ZootopiaZidInfoManager> provider9) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.viewModelFactoryProvider = provider6;
        this.guestImageHttpClientProvider = provider7;
        this.acpUtilsProvider = provider8;
        this.zidInfoManagerProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<ViewModelProvider.Factory> provider6, Provider<GuestImageHttpClient> provider7, Provider<ACPUtils> provider8, Provider<ZootopiaZidInfoManager> provider9) {
        return new ZootopiaChooseTicketFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, ACPUtils aCPUtils) {
        zootopiaChooseTicketFragment.acpUtils = aCPUtils;
    }

    public static void injectGuestImageHttpClient(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, GuestImageHttpClient guestImageHttpClient) {
        zootopiaChooseTicketFragment.guestImageHttpClient = guestImageHttpClient;
    }

    public static void injectViewModelFactory(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, ViewModelProvider.Factory factory) {
        zootopiaChooseTicketFragment.viewModelFactory = factory;
    }

    public static void injectZidInfoManager(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment, ZootopiaZidInfoManager zootopiaZidInfoManager) {
        zootopiaChooseTicketFragment.zidInfoManager = zootopiaZidInfoManager;
    }

    public void injectMembers(ZootopiaChooseTicketFragment zootopiaChooseTicketFragment) {
        BaseFragment_MembersInjector.injectBus(zootopiaChooseTicketFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(zootopiaChooseTicketFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(zootopiaChooseTicketFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(zootopiaChooseTicketFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(zootopiaChooseTicketFragment, this.navigationListenerProvider.get());
        injectViewModelFactory(zootopiaChooseTicketFragment, this.viewModelFactoryProvider.get());
        injectGuestImageHttpClient(zootopiaChooseTicketFragment, this.guestImageHttpClientProvider.get());
        injectAcpUtils(zootopiaChooseTicketFragment, this.acpUtilsProvider.get());
        injectZidInfoManager(zootopiaChooseTicketFragment, this.zidInfoManagerProvider.get());
    }
}
