package com.disney.wdpro.share_lib.fragment;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseFragment_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.tangram.config.manger.RemoteTangramManger;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class SharePosterFragment_MembersInjector implements MembersInjector {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<ClickEventsSupport> clickEventsSupportProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<RemoteTangramManger> remoteTangramMangerProvider;
    private final Provider<TrackEventsSupport> trackEventsSupportProvider;

    public SharePosterFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<TrackEventsSupport> provider6, Provider<ClickEventsSupport> provider7, Provider<RemoteTangramManger> provider8) {
        this.busProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.authenticationManagerProvider = provider3;
        this.crashHelperProvider = provider4;
        this.navigationListenerProvider = provider5;
        this.trackEventsSupportProvider = provider6;
        this.clickEventsSupportProvider = provider7;
        this.remoteTangramMangerProvider = provider8;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<AnalyticsHelper> provider2, Provider<AuthenticationManager> provider3, Provider<CrashHelper> provider4, Provider<Navigator.NavigationListener> provider5, Provider<TrackEventsSupport> provider6, Provider<ClickEventsSupport> provider7, Provider<RemoteTangramManger> provider8) {
        return new SharePosterFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectClickEventsSupport(SharePosterFragment sharePosterFragment, ClickEventsSupport clickEventsSupport) {
        sharePosterFragment.clickEventsSupport = clickEventsSupport;
    }

    public static void injectRemoteTangramManger(SharePosterFragment sharePosterFragment, RemoteTangramManger remoteTangramManger) {
        sharePosterFragment.remoteTangramManger = remoteTangramManger;
    }

    public static void injectTrackEventsSupport(SharePosterFragment sharePosterFragment, TrackEventsSupport trackEventsSupport) {
        sharePosterFragment.trackEventsSupport = trackEventsSupport;
    }

    public void injectMembers(SharePosterFragment sharePosterFragment) {
        BaseFragment_MembersInjector.injectBus(sharePosterFragment, this.busProvider.get());
        BaseFragment_MembersInjector.injectAnalyticsHelper(sharePosterFragment, this.analyticsHelperProvider.get());
        BaseFragment_MembersInjector.injectAuthenticationManager(sharePosterFragment, this.authenticationManagerProvider.get());
        BaseFragment_MembersInjector.injectCrashHelper(sharePosterFragment, this.crashHelperProvider.get());
        BaseFragment_MembersInjector.injectNavigationListener(sharePosterFragment, this.navigationListenerProvider.get());
        injectTrackEventsSupport(sharePosterFragment, this.trackEventsSupportProvider.get());
        injectClickEventsSupport(sharePosterFragment, this.clickEventsSupportProvider.get());
        injectRemoteTangramManger(sharePosterFragment, this.remoteTangramMangerProvider.get());
    }
}
