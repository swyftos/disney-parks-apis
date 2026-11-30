package com.disney.wdpro.ticketsandpasses.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.ParkHoursScheduleRepository;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class TicketsAndPassesViewFragment_MembersInjector implements sk0.b<TicketsAndPassesViewFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final j<FriendManager> friendManagerProvider;
    private final j<LinkResourceManager> linkResourceManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ParkHoursScheduleRepository> parkHoursScheduleRepositoryProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<TnPClientServicesNewRelicCrashHelper> tnPClientServicesNewRelicCrashHelperProvider;

    private TicketsAndPassesViewFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<LinkResourceManager> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<TicketsAndPassesEnvironment> jVar12, j<TnPClientServicesNewRelicCrashHelper> jVar13, j<CouchbaseResourceManager> jVar14, j<FriendManager> jVar15, j<ParkHoursScheduleRepository> jVar16, j<com.disney.wdpro.commons.j> jVar17) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.linkResourceManagerProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
        this.environmentProvider = jVar12;
        this.tnPClientServicesNewRelicCrashHelperProvider = jVar13;
        this.couchbaseResourceManagerProvider = jVar14;
        this.friendManagerProvider = jVar15;
        this.parkHoursScheduleRepositoryProvider = jVar16;
        this.commonsEnvironmentProvider = jVar17;
    }

    public static sk0.b<TicketsAndPassesViewFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<LinkResourceManager> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<TicketsAndPassesEnvironment> jVar12, j<TnPClientServicesNewRelicCrashHelper> jVar13, j<CouchbaseResourceManager> jVar14, j<FriendManager> jVar15, j<ParkHoursScheduleRepository> jVar16, j<com.disney.wdpro.commons.j> jVar17) {
        return new TicketsAndPassesViewFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectAppVersionUtils(TicketsAndPassesViewFragment ticketsAndPassesViewFragment, com.disney.wdpro.commons.utils.a aVar) {
        ticketsAndPassesViewFragment.appVersionUtils = aVar;
    }

    public static void injectCommonsEnvironment(TicketsAndPassesViewFragment ticketsAndPassesViewFragment, com.disney.wdpro.commons.j jVar) {
        ticketsAndPassesViewFragment.commonsEnvironment = jVar;
    }

    public static void injectCouchbaseResourceManager(TicketsAndPassesViewFragment ticketsAndPassesViewFragment, CouchbaseResourceManager couchbaseResourceManager) {
        ticketsAndPassesViewFragment.couchbaseResourceManager = couchbaseResourceManager;
    }

    public static void injectEnvironment(TicketsAndPassesViewFragment ticketsAndPassesViewFragment, TicketsAndPassesEnvironment ticketsAndPassesEnvironment) {
        ticketsAndPassesViewFragment.environment = ticketsAndPassesEnvironment;
    }

    public static void injectFriendManager(TicketsAndPassesViewFragment ticketsAndPassesViewFragment, FriendManager friendManager) {
        ticketsAndPassesViewFragment.friendManager = friendManager;
    }

    public static void injectParkHoursScheduleRepository(TicketsAndPassesViewFragment ticketsAndPassesViewFragment, ParkHoursScheduleRepository parkHoursScheduleRepository) {
        ticketsAndPassesViewFragment.parkHoursScheduleRepository = parkHoursScheduleRepository;
    }

    public static void injectRemoteConfiguration(TicketsAndPassesViewFragment ticketsAndPassesViewFragment, RemoteConfiguration remoteConfiguration) {
        ticketsAndPassesViewFragment.remoteConfiguration = remoteConfiguration;
    }

    public static void injectTnPClientServicesNewRelicCrashHelper(TicketsAndPassesViewFragment ticketsAndPassesViewFragment, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        ticketsAndPassesViewFragment.tnPClientServicesNewRelicCrashHelper = tnPClientServicesNewRelicCrashHelper;
    }

    public void injectMembers(TicketsAndPassesViewFragment ticketsAndPassesViewFragment) {
        g.d(ticketsAndPassesViewFragment, (StickyEventBus) this.busProvider.get());
        g.a(ticketsAndPassesViewFragment, (k) this.analyticsHelperProvider.get());
        g.c(ticketsAndPassesViewFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(ticketsAndPassesViewFragment, (o) this.crashHelperProvider.get());
        g.f(ticketsAndPassesViewFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(ticketsAndPassesViewFragment, (Optional) this.screenReporterProvider.get());
        g.h(ticketsAndPassesViewFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(ticketsAndPassesViewFragment, (f) this.androidInjectorProvider.get());
        TicketsAndPassesViewBaseFragment_MembersInjector.injectLinkResourceManager(ticketsAndPassesViewFragment, (LinkResourceManager) this.linkResourceManagerProvider.get());
        injectRemoteConfiguration(ticketsAndPassesViewFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(ticketsAndPassesViewFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectEnvironment(ticketsAndPassesViewFragment, (TicketsAndPassesEnvironment) this.environmentProvider.get());
        injectTnPClientServicesNewRelicCrashHelper(ticketsAndPassesViewFragment, (TnPClientServicesNewRelicCrashHelper) this.tnPClientServicesNewRelicCrashHelperProvider.get());
        injectCouchbaseResourceManager(ticketsAndPassesViewFragment, (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
        injectFriendManager(ticketsAndPassesViewFragment, (FriendManager) this.friendManagerProvider.get());
        injectParkHoursScheduleRepository(ticketsAndPassesViewFragment, (ParkHoursScheduleRepository) this.parkHoursScheduleRepositoryProvider.get());
        injectCommonsEnvironment(ticketsAndPassesViewFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
    }
}
