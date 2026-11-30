package com.disney.wdpro.support.video;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.BaseActivity_MembersInjector;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.utils.GlueTextUtil;
import com.disney.wdpro.facility.repository.ExperienceRepository;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class VideoPlayerActivity_MembersInjector implements MembersInjector<VideoPlayerActivity> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<ExperienceRepository> experienceRepositoryProvider;
    private final Provider<GlueTextUtil> glueTextUtilProvider;
    private final Provider<Navigator.NavigationListener> navigationListenerProvider;
    private final Provider<ReachabilityMonitor> reachabilityMonitorProvider;
    private final Provider<VideoPlayerDelegate> videoPlayerDelegateProvider;

    public VideoPlayerActivity_MembersInjector(Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<CrashHelper> crashHelperProvider, Provider<ReachabilityMonitor> reachabilityMonitorProvider, Provider<VideoPlayerDelegate> videoPlayerDelegateProvider, Provider<ExperienceRepository> experienceRepositoryProvider, Provider<GlueTextUtil> glueTextUtilProvider) {
        this.busProvider = busProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.navigationListenerProvider = navigationListenerProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
        this.crashHelperProvider = crashHelperProvider;
        this.reachabilityMonitorProvider = reachabilityMonitorProvider;
        this.videoPlayerDelegateProvider = videoPlayerDelegateProvider;
        this.experienceRepositoryProvider = experienceRepositoryProvider;
        this.glueTextUtilProvider = glueTextUtilProvider;
    }

    public static MembersInjector<VideoPlayerActivity> create(Provider<StickyEventBus> busProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<Navigator.NavigationListener> navigationListenerProvider, Provider<AnalyticsHelper> analyticsHelperProvider, Provider<CrashHelper> crashHelperProvider, Provider<ReachabilityMonitor> reachabilityMonitorProvider, Provider<VideoPlayerDelegate> videoPlayerDelegateProvider, Provider<ExperienceRepository> experienceRepositoryProvider, Provider<GlueTextUtil> glueTextUtilProvider) {
        return new VideoPlayerActivity_MembersInjector(busProvider, authenticationManagerProvider, navigationListenerProvider, analyticsHelperProvider, crashHelperProvider, reachabilityMonitorProvider, videoPlayerDelegateProvider, experienceRepositoryProvider, glueTextUtilProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(VideoPlayerActivity instance) {
        BaseActivity_MembersInjector.injectBus(instance, (StickyEventBus) this.busProvider.get());
        BaseActivity_MembersInjector.injectAuthenticationManager(instance, (AuthenticationManager) this.authenticationManagerProvider.get());
        BaseActivity_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) this.navigationListenerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsHelper(instance, (AnalyticsHelper) this.analyticsHelperProvider.get());
        BaseActivity_MembersInjector.injectCrashHelper(instance, (CrashHelper) this.crashHelperProvider.get());
        injectReachabilityMonitor(instance, (ReachabilityMonitor) this.reachabilityMonitorProvider.get());
        injectVideoPlayerDelegate(instance, (VideoPlayerDelegate) this.videoPlayerDelegateProvider.get());
        injectExperienceRepository(instance, (ExperienceRepository) this.experienceRepositoryProvider.get());
        injectGlueTextUtil(instance, (GlueTextUtil) this.glueTextUtilProvider.get());
    }

    public static void injectReachabilityMonitor(VideoPlayerActivity instance, ReachabilityMonitor reachabilityMonitor) {
        instance.reachabilityMonitor = reachabilityMonitor;
    }

    public static void injectVideoPlayerDelegate(VideoPlayerActivity instance, VideoPlayerDelegate videoPlayerDelegate) {
        instance.videoPlayerDelegate = videoPlayerDelegate;
    }

    public static void injectExperienceRepository(VideoPlayerActivity instance, ExperienceRepository experienceRepository) {
        instance.experienceRepository = experienceRepository;
    }

    public static void injectGlueTextUtil(VideoPlayerActivity instance, GlueTextUtil glueTextUtil) {
        instance.glueTextUtil = glueTextUtil;
    }
}
