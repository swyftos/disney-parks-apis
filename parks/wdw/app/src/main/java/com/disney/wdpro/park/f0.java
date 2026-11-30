package com.disney.wdpro.park;

import android.app.Activity;
import android.os.PowerManager;
import com.disney.wdpro.commons.config.manager.RemoteConfigManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.identity.IdentityVersionMonitor;
import com.squareup.otto.Bus;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class f0 implements jm0.e<e0> {
    private final jm0.j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final jm0.j<m60.a> analyticsCacheUiPreferenceProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.d> appLifecycleStateProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final jm0.j<Bus> busProvider;
    private final jm0.j<com.disney.wdpro.park.contentsquare.c> contentSquareSdkProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final jm0.j<com.disney.wdpro.park.deeplink.s> deepLinkDispatcherProvider;
    private final jm0.j<com.disney.wdpro.park.helpers.d> eventWatcherHelperProvider;
    private final jm0.j<Set<Class<? extends Activity>>> excludedActivitiesProvider;
    private final jm0.j<Set<Class<? extends Activity>>> excludedSetEdgeToEdgeActivitiesProvider;
    private final jm0.j<com.disney.wdpro.park.finder.b> finderConfigurationProvider;
    private final jm0.j<IdentityVersionMonitor> identityVersionMonitorProvider;
    private final jm0.j<com.disney.wdpro.park.monitor.f> locationUpdateDelegateProvider;
    private final jm0.j<com.disney.wdpro.support.bottombar.i0> navigationBarStrategyProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;
    private final jm0.j<PowerManager> powerManagerProvider;
    private final jm0.j<ProfileConfiguration> profileConfigurationProvider;
    private final jm0.j<com.disney.wdpro.park.monitor.n> reachabilityHelperProvider;
    private final jm0.j<RemoteConfigManager> remoteConfigManagerProvider;
    private final jm0.j<ExecutorService> replicationExecutorProvider;
    private final jm0.j<ScheduledExecutorService> scheduledExecutorServiceProvider;
    private final jm0.j<com.disney.wdpro.commons.v> takeOverManagerProvider;
    private final jm0.j<com.disney.wdpro.park.monitor.a> userSettingsCacheProvider;

    private f0(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<Bus> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3, jm0.j<com.disney.wdpro.park.finder.b> jVar4, jm0.j<com.disney.wdpro.analytics.a> jVar5, jm0.j<com.disney.wdpro.commons.v> jVar6, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar7, jm0.j<com.disney.wdpro.park.monitor.n> jVar8, jm0.j<RemoteConfigManager> jVar9, jm0.j<com.disney.wdpro.commons.n> jVar10, jm0.j<ProfileConfiguration> jVar11, jm0.j<m60.a> jVar12, jm0.j<com.disney.wdpro.park.deeplink.s> jVar13, jm0.j<com.disney.wdpro.dash.couchbase.t> jVar14, jm0.j<com.disney.wdpro.dash.couchbase.d> jVar15, jm0.j<ScheduledExecutorService> jVar16, jm0.j<com.disney.wdpro.park.monitor.f> jVar17, jm0.j<com.disney.wdpro.park.braze.c> jVar18, jm0.j<AuthenticationManager> jVar19, jm0.j<com.disney.wdpro.park.analytics.f> jVar20, jm0.j<com.disney.wdpro.park.monitor.a> jVar21, jm0.j<com.disney.wdpro.park.helpers.d> jVar22, jm0.j<PowerManager> jVar23, jm0.j<Set<Class<? extends Activity>>> jVar24, jm0.j<Set<Class<? extends Activity>>> jVar25, jm0.j<com.disney.wdpro.support.bottombar.i0> jVar26, jm0.j<ExecutorService> jVar27, jm0.j<IdentityVersionMonitor> jVar28, jm0.j<com.disney.wdpro.park.contentsquare.c> jVar29) {
        this.analyticsHelperProvider = jVar;
        this.busProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.finderConfigurationProvider = jVar4;
        this.abTestingHelperProvider = jVar5;
        this.takeOverManagerProvider = jVar6;
        this.dbManagerProvider = jVar7;
        this.reachabilityHelperProvider = jVar8;
        this.remoteConfigManagerProvider = jVar9;
        this.parkAppConfigurationProvider = jVar10;
        this.profileConfigurationProvider = jVar11;
        this.analyticsCacheUiPreferenceProvider = jVar12;
        this.deepLinkDispatcherProvider = jVar13;
        this.performanceTrackingUtilProvider = jVar14;
        this.appLifecycleStateProvider = jVar15;
        this.scheduledExecutorServiceProvider = jVar16;
        this.locationUpdateDelegateProvider = jVar17;
        this.brazeHelperProvider = jVar18;
        this.authenticationManagerProvider = jVar19;
        this.analyticsUtilProvider = jVar20;
        this.userSettingsCacheProvider = jVar21;
        this.eventWatcherHelperProvider = jVar22;
        this.powerManagerProvider = jVar23;
        this.excludedActivitiesProvider = jVar24;
        this.excludedSetEdgeToEdgeActivitiesProvider = jVar25;
        this.navigationBarStrategyProvider = jVar26;
        this.replicationExecutorProvider = jVar27;
        this.identityVersionMonitorProvider = jVar28;
        this.contentSquareSdkProvider = jVar29;
    }

    public static f0 a(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<Bus> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3, jm0.j<com.disney.wdpro.park.finder.b> jVar4, jm0.j<com.disney.wdpro.analytics.a> jVar5, jm0.j<com.disney.wdpro.commons.v> jVar6, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar7, jm0.j<com.disney.wdpro.park.monitor.n> jVar8, jm0.j<RemoteConfigManager> jVar9, jm0.j<com.disney.wdpro.commons.n> jVar10, jm0.j<ProfileConfiguration> jVar11, jm0.j<m60.a> jVar12, jm0.j<com.disney.wdpro.park.deeplink.s> jVar13, jm0.j<com.disney.wdpro.dash.couchbase.t> jVar14, jm0.j<com.disney.wdpro.dash.couchbase.d> jVar15, jm0.j<ScheduledExecutorService> jVar16, jm0.j<com.disney.wdpro.park.monitor.f> jVar17, jm0.j<com.disney.wdpro.park.braze.c> jVar18, jm0.j<AuthenticationManager> jVar19, jm0.j<com.disney.wdpro.park.analytics.f> jVar20, jm0.j<com.disney.wdpro.park.monitor.a> jVar21, jm0.j<com.disney.wdpro.park.helpers.d> jVar22, jm0.j<PowerManager> jVar23, jm0.j<Set<Class<? extends Activity>>> jVar24, jm0.j<Set<Class<? extends Activity>>> jVar25, jm0.j<com.disney.wdpro.support.bottombar.i0> jVar26, jm0.j<ExecutorService> jVar27, jm0.j<IdentityVersionMonitor> jVar28, jm0.j<com.disney.wdpro.park.contentsquare.c> jVar29) {
        return new f0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27, jVar28, jVar29);
    }

    public static e0 c(im0.a<com.disney.wdpro.analytics.k> aVar, im0.a<Bus> aVar2, im0.a<com.disney.wdpro.analytics.o> aVar3, im0.a<com.disney.wdpro.park.finder.b> aVar4, im0.a<com.disney.wdpro.analytics.a> aVar5, im0.a<com.disney.wdpro.commons.v> aVar6, im0.a<com.disney.wdpro.dash.couchbase.m> aVar7, im0.a<com.disney.wdpro.park.monitor.n> aVar8, im0.a<RemoteConfigManager> aVar9, im0.a<com.disney.wdpro.commons.n> aVar10, im0.a<ProfileConfiguration> aVar11, im0.a<m60.a> aVar12, im0.a<com.disney.wdpro.park.deeplink.s> aVar13, im0.a<com.disney.wdpro.dash.couchbase.t> aVar14, im0.a<com.disney.wdpro.dash.couchbase.d> aVar15, Provider<ScheduledExecutorService> provider, im0.a<com.disney.wdpro.park.monitor.f> aVar16, im0.a<com.disney.wdpro.park.braze.c> aVar17, im0.a<AuthenticationManager> aVar18, im0.a<com.disney.wdpro.park.analytics.f> aVar19, im0.a<com.disney.wdpro.park.monitor.a> aVar20, im0.a<com.disney.wdpro.park.helpers.d> aVar21, im0.a<PowerManager> aVar22, Set<Class<? extends Activity>> set, Set<Class<? extends Activity>> set2, im0.a<com.disney.wdpro.support.bottombar.i0> aVar23, ExecutorService executorService, im0.a<IdentityVersionMonitor> aVar24, im0.a<com.disney.wdpro.park.contentsquare.c> aVar25) {
        return new e0(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, provider, aVar16, aVar17, aVar18, aVar19, aVar20, aVar21, aVar22, set, set2, aVar23, executorService, aVar24, aVar25);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0 get() {
        return c(jm0.d.c(this.analyticsHelperProvider), jm0.d.c(this.busProvider), jm0.d.c(this.crashHelperProvider), jm0.d.c(this.finderConfigurationProvider), jm0.d.c(this.abTestingHelperProvider), jm0.d.c(this.takeOverManagerProvider), jm0.d.c(this.dbManagerProvider), jm0.d.c(this.reachabilityHelperProvider), jm0.d.c(this.remoteConfigManagerProvider), jm0.d.c(this.parkAppConfigurationProvider), jm0.d.c(this.profileConfigurationProvider), jm0.d.c(this.analyticsCacheUiPreferenceProvider), jm0.d.c(this.deepLinkDispatcherProvider), jm0.d.c(this.performanceTrackingUtilProvider), jm0.d.c(this.appLifecycleStateProvider), this.scheduledExecutorServiceProvider, jm0.d.c(this.locationUpdateDelegateProvider), jm0.d.c(this.brazeHelperProvider), jm0.d.c(this.authenticationManagerProvider), jm0.d.c(this.analyticsUtilProvider), jm0.d.c(this.userSettingsCacheProvider), jm0.d.c(this.eventWatcherHelperProvider), jm0.d.c(this.powerManagerProvider), (Set) this.excludedActivitiesProvider.get(), (Set) this.excludedSetEdgeToEdgeActivitiesProvider.get(), jm0.d.c(this.navigationBarStrategyProvider), (ExecutorService) this.replicationExecutorProvider.get(), jm0.d.c(this.identityVersionMonitorProvider), jm0.d.c(this.contentSquareSdkProvider));
    }
}
