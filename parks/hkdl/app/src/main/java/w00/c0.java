package w00;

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

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c0 implements dl0.e<b0> {
    private final dl0.j<qm.a> abTestingHelperProvider;
    private final dl0.j<o60.a> analyticsCacheUiPreferenceProvider;
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final dl0.j<ep.d> appLifecycleStateProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<c10.c> brazeHelperProvider;
    private final dl0.j<Bus> busProvider;
    private final dl0.j<h10.c> contentSquareSdkProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<ep.m> dbManagerProvider;
    private final dl0.j<v10.s> deepLinkDispatcherProvider;
    private final dl0.j<e20.d> eventWatcherHelperProvider;
    private final dl0.j<Set<Class<? extends Activity>>> excludedActivitiesProvider;
    private final dl0.j<Set<Class<? extends Activity>>> excludedSetEdgeToEdgeActivitiesProvider;
    private final dl0.j<b20.b> finderConfigurationProvider;
    private final dl0.j<IdentityVersionMonitor> identityVersionMonitorProvider;
    private final dl0.j<o20.f> locationUpdateDelegateProvider;
    private final dl0.j<s70.i0> navigationBarStrategyProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<ep.v> performanceTrackingUtilProvider;
    private final dl0.j<PowerManager> powerManagerProvider;
    private final dl0.j<ProfileConfiguration> profileConfigurationProvider;
    private final dl0.j<o20.k> reachabilityHelperProvider;
    private final dl0.j<RemoteConfigManager> remoteConfigManagerProvider;
    private final dl0.j<ExecutorService> replicationExecutorProvider;
    private final dl0.j<ScheduledExecutorService> scheduledExecutorServiceProvider;
    private final dl0.j<com.disney.wdpro.commons.v> takeOverManagerProvider;
    private final dl0.j<o20.a> userSettingsCacheProvider;

    private c0(dl0.j<qm.j> jVar, dl0.j<Bus> jVar2, dl0.j<qm.n> jVar3, dl0.j<b20.b> jVar4, dl0.j<qm.a> jVar5, dl0.j<com.disney.wdpro.commons.v> jVar6, dl0.j<ep.m> jVar7, dl0.j<o20.k> jVar8, dl0.j<RemoteConfigManager> jVar9, dl0.j<com.disney.wdpro.commons.n> jVar10, dl0.j<ProfileConfiguration> jVar11, dl0.j<o60.a> jVar12, dl0.j<v10.s> jVar13, dl0.j<ep.v> jVar14, dl0.j<ep.d> jVar15, dl0.j<ScheduledExecutorService> jVar16, dl0.j<o20.f> jVar17, dl0.j<c10.c> jVar18, dl0.j<AuthenticationManager> jVar19, dl0.j<com.disney.wdpro.park.analytics.f> jVar20, dl0.j<o20.a> jVar21, dl0.j<e20.d> jVar22, dl0.j<PowerManager> jVar23, dl0.j<Set<Class<? extends Activity>>> jVar24, dl0.j<Set<Class<? extends Activity>>> jVar25, dl0.j<s70.i0> jVar26, dl0.j<ExecutorService> jVar27, dl0.j<IdentityVersionMonitor> jVar28, dl0.j<h10.c> jVar29) {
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

    public static c0 a(dl0.j<qm.j> jVar, dl0.j<Bus> jVar2, dl0.j<qm.n> jVar3, dl0.j<b20.b> jVar4, dl0.j<qm.a> jVar5, dl0.j<com.disney.wdpro.commons.v> jVar6, dl0.j<ep.m> jVar7, dl0.j<o20.k> jVar8, dl0.j<RemoteConfigManager> jVar9, dl0.j<com.disney.wdpro.commons.n> jVar10, dl0.j<ProfileConfiguration> jVar11, dl0.j<o60.a> jVar12, dl0.j<v10.s> jVar13, dl0.j<ep.v> jVar14, dl0.j<ep.d> jVar15, dl0.j<ScheduledExecutorService> jVar16, dl0.j<o20.f> jVar17, dl0.j<c10.c> jVar18, dl0.j<AuthenticationManager> jVar19, dl0.j<com.disney.wdpro.park.analytics.f> jVar20, dl0.j<o20.a> jVar21, dl0.j<e20.d> jVar22, dl0.j<PowerManager> jVar23, dl0.j<Set<Class<? extends Activity>>> jVar24, dl0.j<Set<Class<? extends Activity>>> jVar25, dl0.j<s70.i0> jVar26, dl0.j<ExecutorService> jVar27, dl0.j<IdentityVersionMonitor> jVar28, dl0.j<h10.c> jVar29) {
        return new c0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27, jVar28, jVar29);
    }

    public static b0 c(bl0.a<qm.j> aVar, bl0.a<Bus> aVar2, bl0.a<qm.n> aVar3, bl0.a<b20.b> aVar4, bl0.a<qm.a> aVar5, bl0.a<com.disney.wdpro.commons.v> aVar6, bl0.a<ep.m> aVar7, bl0.a<o20.k> aVar8, bl0.a<RemoteConfigManager> aVar9, bl0.a<com.disney.wdpro.commons.n> aVar10, bl0.a<ProfileConfiguration> aVar11, bl0.a<o60.a> aVar12, bl0.a<v10.s> aVar13, bl0.a<ep.v> aVar14, bl0.a<ep.d> aVar15, Provider<ScheduledExecutorService> provider, bl0.a<o20.f> aVar16, bl0.a<c10.c> aVar17, bl0.a<AuthenticationManager> aVar18, bl0.a<com.disney.wdpro.park.analytics.f> aVar19, bl0.a<o20.a> aVar20, bl0.a<e20.d> aVar21, bl0.a<PowerManager> aVar22, Set<Class<? extends Activity>> set, Set<Class<? extends Activity>> set2, bl0.a<s70.i0> aVar23, ExecutorService executorService, bl0.a<IdentityVersionMonitor> aVar24, bl0.a<h10.c> aVar25) {
        return new b0(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, provider, aVar16, aVar17, aVar18, aVar19, aVar20, aVar21, aVar22, set, set2, aVar23, executorService, aVar24, aVar25);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c(dl0.d.b(this.analyticsHelperProvider), dl0.d.b(this.busProvider), dl0.d.b(this.crashHelperProvider), dl0.d.b(this.finderConfigurationProvider), dl0.d.b(this.abTestingHelperProvider), dl0.d.b(this.takeOverManagerProvider), dl0.d.b(this.dbManagerProvider), dl0.d.b(this.reachabilityHelperProvider), dl0.d.b(this.remoteConfigManagerProvider), dl0.d.b(this.parkAppConfigurationProvider), dl0.d.b(this.profileConfigurationProvider), dl0.d.b(this.analyticsCacheUiPreferenceProvider), dl0.d.b(this.deepLinkDispatcherProvider), dl0.d.b(this.performanceTrackingUtilProvider), dl0.d.b(this.appLifecycleStateProvider), this.scheduledExecutorServiceProvider, dl0.d.b(this.locationUpdateDelegateProvider), dl0.d.b(this.brazeHelperProvider), dl0.d.b(this.authenticationManagerProvider), dl0.d.b(this.analyticsUtilProvider), dl0.d.b(this.userSettingsCacheProvider), dl0.d.b(this.eventWatcherHelperProvider), dl0.d.b(this.powerManagerProvider), (Set) this.excludedActivitiesProvider.get(), (Set) this.excludedSetEdgeToEdgeActivitiesProvider.get(), dl0.d.b(this.navigationBarStrategyProvider), (ExecutorService) this.replicationExecutorProvider.get(), dl0.d.b(this.identityVersionMonitorProvider), dl0.d.b(this.contentSquareSdkProvider));
    }
}
