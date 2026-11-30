package com.disney.wdpro.park;

import android.app.Activity;
import android.os.PowerManager;
import com.disney.wdpro.commons.config.manager.RemoteConfigManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.identity.IdentityVersionMonitor;
import com.squareup.otto.Bus;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class f0 implements tk0.e<e0> {
    private final tk0.j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final tk0.j<a60.a> analyticsCacheUiPreferenceProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.d> appLifecycleStateProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final tk0.j<Bus> busProvider;
    private final tk0.j<com.disney.wdpro.park.contentsquare.c> contentSquareSdkProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final tk0.j<com.disney.wdpro.park.deeplink.s> deepLinkDispatcherProvider;
    private final tk0.j<com.disney.wdpro.park.helpers.d> eventWatcherHelperProvider;
    private final tk0.j<Set<Class<? extends Activity>>> excludedActivitiesProvider;
    private final tk0.j<Set<Class<? extends Activity>>> excludedSetEdgeToEdgeActivitiesProvider;
    private final tk0.j<com.disney.wdpro.park.finder.b> finderConfigurationProvider;
    private final tk0.j<IdentityVersionMonitor> identityVersionMonitorProvider;
    private final tk0.j<com.disney.wdpro.park.monitor.f> locationUpdateDelegateProvider;
    private final tk0.j<com.disney.wdpro.support.bottombar.i0> navigationBarStrategyProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;
    private final tk0.j<PowerManager> powerManagerProvider;
    private final tk0.j<ProfileConfiguration> profileConfigurationProvider;
    private final tk0.j<com.disney.wdpro.park.monitor.n> reachabilityHelperProvider;
    private final tk0.j<RemoteConfigManager> remoteConfigManagerProvider;
    private final tk0.j<ExecutorService> replicationExecutorProvider;
    private final tk0.j<ScheduledExecutorService> scheduledExecutorServiceProvider;
    private final tk0.j<com.disney.wdpro.commons.v> takeOverManagerProvider;
    private final tk0.j<com.disney.wdpro.park.monitor.a> userSettingsCacheProvider;

    private f0(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<Bus> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<com.disney.wdpro.park.finder.b> jVar4, tk0.j<com.disney.wdpro.analytics.a> jVar5, tk0.j<com.disney.wdpro.commons.v> jVar6, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar7, tk0.j<com.disney.wdpro.park.monitor.n> jVar8, tk0.j<RemoteConfigManager> jVar9, tk0.j<com.disney.wdpro.commons.n> jVar10, tk0.j<ProfileConfiguration> jVar11, tk0.j<a60.a> jVar12, tk0.j<com.disney.wdpro.park.deeplink.s> jVar13, tk0.j<com.disney.wdpro.dash.couchbase.t> jVar14, tk0.j<com.disney.wdpro.dash.couchbase.d> jVar15, tk0.j<ScheduledExecutorService> jVar16, tk0.j<com.disney.wdpro.park.monitor.f> jVar17, tk0.j<com.disney.wdpro.park.braze.c> jVar18, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar19, tk0.j<com.disney.wdpro.park.analytics.f> jVar20, tk0.j<com.disney.wdpro.park.monitor.a> jVar21, tk0.j<com.disney.wdpro.park.helpers.d> jVar22, tk0.j<PowerManager> jVar23, tk0.j<Set<Class<? extends Activity>>> jVar24, tk0.j<Set<Class<? extends Activity>>> jVar25, tk0.j<com.disney.wdpro.support.bottombar.i0> jVar26, tk0.j<ExecutorService> jVar27, tk0.j<IdentityVersionMonitor> jVar28, tk0.j<com.disney.wdpro.park.contentsquare.c> jVar29) {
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

    public static f0 a(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<Bus> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<com.disney.wdpro.park.finder.b> jVar4, tk0.j<com.disney.wdpro.analytics.a> jVar5, tk0.j<com.disney.wdpro.commons.v> jVar6, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar7, tk0.j<com.disney.wdpro.park.monitor.n> jVar8, tk0.j<RemoteConfigManager> jVar9, tk0.j<com.disney.wdpro.commons.n> jVar10, tk0.j<ProfileConfiguration> jVar11, tk0.j<a60.a> jVar12, tk0.j<com.disney.wdpro.park.deeplink.s> jVar13, tk0.j<com.disney.wdpro.dash.couchbase.t> jVar14, tk0.j<com.disney.wdpro.dash.couchbase.d> jVar15, tk0.j<ScheduledExecutorService> jVar16, tk0.j<com.disney.wdpro.park.monitor.f> jVar17, tk0.j<com.disney.wdpro.park.braze.c> jVar18, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar19, tk0.j<com.disney.wdpro.park.analytics.f> jVar20, tk0.j<com.disney.wdpro.park.monitor.a> jVar21, tk0.j<com.disney.wdpro.park.helpers.d> jVar22, tk0.j<PowerManager> jVar23, tk0.j<Set<Class<? extends Activity>>> jVar24, tk0.j<Set<Class<? extends Activity>>> jVar25, tk0.j<com.disney.wdpro.support.bottombar.i0> jVar26, tk0.j<ExecutorService> jVar27, tk0.j<IdentityVersionMonitor> jVar28, tk0.j<com.disney.wdpro.park.contentsquare.c> jVar29) {
        return new f0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27, jVar28, jVar29);
    }

    public static e0 c(sk0.a<com.disney.wdpro.analytics.k> aVar, sk0.a<Bus> aVar2, sk0.a<com.disney.wdpro.analytics.o> aVar3, sk0.a<com.disney.wdpro.park.finder.b> aVar4, sk0.a<com.disney.wdpro.analytics.a> aVar5, sk0.a<com.disney.wdpro.commons.v> aVar6, sk0.a<com.disney.wdpro.dash.couchbase.m> aVar7, sk0.a<com.disney.wdpro.park.monitor.n> aVar8, sk0.a<RemoteConfigManager> aVar9, sk0.a<com.disney.wdpro.commons.n> aVar10, sk0.a<ProfileConfiguration> aVar11, sk0.a<a60.a> aVar12, sk0.a<com.disney.wdpro.park.deeplink.s> aVar13, sk0.a<com.disney.wdpro.dash.couchbase.t> aVar14, sk0.a<com.disney.wdpro.dash.couchbase.d> aVar15, Provider<ScheduledExecutorService> provider, sk0.a<com.disney.wdpro.park.monitor.f> aVar16, sk0.a<com.disney.wdpro.park.braze.c> aVar17, sk0.a<com.disney.wdpro.httpclient.authentication.f> aVar18, sk0.a<com.disney.wdpro.park.analytics.f> aVar19, sk0.a<com.disney.wdpro.park.monitor.a> aVar20, sk0.a<com.disney.wdpro.park.helpers.d> aVar21, sk0.a<PowerManager> aVar22, Set<Class<? extends Activity>> set, Set<Class<? extends Activity>> set2, sk0.a<com.disney.wdpro.support.bottombar.i0> aVar23, ExecutorService executorService, sk0.a<IdentityVersionMonitor> aVar24, sk0.a<com.disney.wdpro.park.contentsquare.c> aVar25) {
        return new e0(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, provider, aVar16, aVar17, aVar18, aVar19, aVar20, aVar21, aVar22, set, set2, aVar23, executorService, aVar24, aVar25);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0 get() {
        return c(tk0.d.c(this.analyticsHelperProvider), tk0.d.c(this.busProvider), tk0.d.c(this.crashHelperProvider), tk0.d.c(this.finderConfigurationProvider), tk0.d.c(this.abTestingHelperProvider), tk0.d.c(this.takeOverManagerProvider), tk0.d.c(this.dbManagerProvider), tk0.d.c(this.reachabilityHelperProvider), tk0.d.c(this.remoteConfigManagerProvider), tk0.d.c(this.parkAppConfigurationProvider), tk0.d.c(this.profileConfigurationProvider), tk0.d.c(this.analyticsCacheUiPreferenceProvider), tk0.d.c(this.deepLinkDispatcherProvider), tk0.d.c(this.performanceTrackingUtilProvider), tk0.d.c(this.appLifecycleStateProvider), this.scheduledExecutorServiceProvider, tk0.d.c(this.locationUpdateDelegateProvider), tk0.d.c(this.brazeHelperProvider), tk0.d.c(this.authenticationManagerProvider), tk0.d.c(this.analyticsUtilProvider), tk0.d.c(this.userSettingsCacheProvider), tk0.d.c(this.eventWatcherHelperProvider), tk0.d.c(this.powerManagerProvider), (Set) this.excludedActivitiesProvider.get(), (Set) this.excludedSetEdgeToEdgeActivitiesProvider.get(), tk0.d.c(this.navigationBarStrategyProvider), (ExecutorService) this.replicationExecutorProvider.get(), tk0.d.c(this.identityVersionMonitorProvider), tk0.d.c(this.contentSquareSdkProvider));
    }
}
