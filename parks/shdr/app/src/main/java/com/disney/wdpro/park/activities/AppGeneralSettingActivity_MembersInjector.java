package com.disney.wdpro.park.activities;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.park.manager.MyCenterUserInfoManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AppGeneralSettingActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<HybridNavigationEntriesProvider> hybridNavigationEntriesProvider;
    private final Provider<LoginAccountManager> loginAccountManagerProvider;
    private final Provider<MyCenterUserInfoManager> myCenterUserInfoManagerProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ProfileManager> profileManagerProvider;
    private final Provider<Time> timeProvider;

    public AppGeneralSettingActivity_MembersInjector(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ProfileManager> provider6, Provider<Time> provider7, Provider<MyCenterUserInfoManager> provider8, Provider<HybridNavigationEntriesProvider> provider9, Provider<ACPUtils> provider10, Provider<LoginAccountManager> provider11) {
        this.busProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.navigationListenerProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.crashHelperProvider = provider5;
        this.profileManagerProvider = provider6;
        this.timeProvider = provider7;
        this.myCenterUserInfoManagerProvider = provider8;
        this.hybridNavigationEntriesProvider = provider9;
        this.acpUtilsProvider = provider10;
        this.loginAccountManagerProvider = provider11;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AuthenticationManager> provider2, Provider<Navigator.NavigationListener> provider3, Provider<AnalyticsHelper> provider4, Provider<CrashHelper> provider5, Provider<ProfileManager> provider6, Provider<Time> provider7, Provider<MyCenterUserInfoManager> provider8, Provider<HybridNavigationEntriesProvider> provider9, Provider<ACPUtils> provider10, Provider<LoginAccountManager> provider11) {
        return new AppGeneralSettingActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static void injectAcpUtils(AppGeneralSettingActivity appGeneralSettingActivity, ACPUtils aCPUtils) {
        appGeneralSettingActivity.acpUtils = aCPUtils;
    }

    public static void injectHybridNavigationEntriesProvider(AppGeneralSettingActivity appGeneralSettingActivity, HybridNavigationEntriesProvider hybridNavigationEntriesProvider) {
        appGeneralSettingActivity.hybridNavigationEntriesProvider = hybridNavigationEntriesProvider;
    }

    public static void injectLoginAccountManager(AppGeneralSettingActivity appGeneralSettingActivity, LoginAccountManager loginAccountManager) {
        appGeneralSettingActivity.loginAccountManager = loginAccountManager;
    }

    public static void injectMyCenterUserInfoManager(AppGeneralSettingActivity appGeneralSettingActivity, MyCenterUserInfoManager myCenterUserInfoManager) {
        appGeneralSettingActivity.myCenterUserInfoManager = myCenterUserInfoManager;
    }

    public static void injectProfileManager(AppGeneralSettingActivity appGeneralSettingActivity, ProfileManager profileManager) {
        appGeneralSettingActivity.profileManager = profileManager;
    }

    public static void injectTime(AppGeneralSettingActivity appGeneralSettingActivity, Time time) {
        appGeneralSettingActivity.time = time;
    }

    public void injectMembers(AppGeneralSettingActivity appGeneralSettingActivity) {
        BaseActivity_MembersInjector.injectBus(appGeneralSettingActivity, this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(appGeneralSettingActivity, this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(appGeneralSettingActivity, this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(appGeneralSettingActivity, this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(appGeneralSettingActivity, this.crashHelperProvider.get());
        injectProfileManager(appGeneralSettingActivity, this.profileManagerProvider.get());
        injectTime(appGeneralSettingActivity, this.timeProvider.get());
        injectMyCenterUserInfoManager(appGeneralSettingActivity, this.myCenterUserInfoManagerProvider.get());
        injectHybridNavigationEntriesProvider(appGeneralSettingActivity, this.hybridNavigationEntriesProvider.get());
        injectAcpUtils(appGeneralSettingActivity, this.acpUtilsProvider.get());
        injectLoginAccountManager(appGeneralSettingActivity, this.loginAccountManagerProvider.get());
    }
}
