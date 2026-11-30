package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.commons.utils.GlueTextUtil;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class BottomNavigationFragment_MembersInjector implements MembersInjector<BottomNavigationFragment> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<GlueTextUtil> glueTextUtilProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;

    public BottomNavigationFragment_MembersInjector(Provider<StickyEventBus> busProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<CrashHelper> crashHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<GlueTextUtil> glueTextUtilProvider) {
        this.busProvider = busProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.crashHelperProvider = crashHelperProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.glueTextUtilProvider = glueTextUtilProvider;
    }

    public static MembersInjector<BottomNavigationFragment> create(Provider<StickyEventBus> busProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<CrashHelper> crashHelperProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<GlueTextUtil> glueTextUtilProvider) {
        return new BottomNavigationFragment_MembersInjector(busProvider, analyticsHelperProvider, authenticationManagerProvider, crashHelperProvider, navigationListenerProvider, glueTextUtilProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(BottomNavigationFragment instance) {
        BaseFragment_MembersInjector.injectBus(instance, (StickyEventBus) this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(instance, (CrashHelper) this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        injectGlueTextUtil(instance, (GlueTextUtil) this.glueTextUtilProvider.get());
    }

    public static void injectGlueTextUtil(BottomNavigationFragment instance, GlueTextUtil glueTextUtil) {
        instance.glueTextUtil = glueTextUtil;
    }
}
