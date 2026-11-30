package com.disney.wdpro.zootopia_ui_lib.share;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.disney.wdpro.zootopia_ui_lib.share.vm.ZootopiaShareViewModel;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaShareActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ZootopiaShareViewModel> shareViewModelProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;
    private final Provider<ZootopiaZidInfoManager> zidInfoManagerProvider;

    public ZootopiaShareActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ACPUtils> provider6, Provider<ZootopiaZidInfoManager> provider7, Provider<ZootopiaShareViewModel> provider8, Provider<ViewModelProvider.Factory> provider9) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.zidInfoManagerProvider = provider7;
        this.shareViewModelProvider = provider8;
        this.viewModelFactoryProvider = provider9;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ACPUtils> provider6, Provider<ZootopiaZidInfoManager> provider7, Provider<ZootopiaShareViewModel> provider8, Provider<ViewModelProvider.Factory> provider9) {
        return new ZootopiaShareActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static void injectAcpUtils(ZootopiaShareActivity zootopiaShareActivity, ACPUtils aCPUtils) {
        zootopiaShareActivity.acpUtils = aCPUtils;
    }

    public static void injectShareViewModel(ZootopiaShareActivity zootopiaShareActivity, ZootopiaShareViewModel zootopiaShareViewModel) {
        zootopiaShareActivity.shareViewModel = zootopiaShareViewModel;
    }

    public static void injectViewModelFactory(ZootopiaShareActivity zootopiaShareActivity, ViewModelProvider.Factory factory) {
        zootopiaShareActivity.viewModelFactory = factory;
    }

    public static void injectZidInfoManager(ZootopiaShareActivity zootopiaShareActivity, ZootopiaZidInfoManager zootopiaZidInfoManager) {
        zootopiaShareActivity.zidInfoManager = zootopiaZidInfoManager;
    }

    public void injectMembers(ZootopiaShareActivity zootopiaShareActivity) {
        BaseActivity_MembersInjector.injectBus(zootopiaShareActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(zootopiaShareActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(zootopiaShareActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(zootopiaShareActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(zootopiaShareActivity, this.crashHelperProvider.get());
        injectAcpUtils(zootopiaShareActivity, this.acpUtilsProvider.get());
        injectZidInfoManager(zootopiaShareActivity, this.zidInfoManagerProvider.get());
        injectShareViewModel(zootopiaShareActivity, this.shareViewModelProvider.get());
        injectViewModelFactory(zootopiaShareActivity, this.viewModelFactoryProvider.get());
    }
}
