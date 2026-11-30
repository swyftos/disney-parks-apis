package com.disney.wdpro.apcommerce.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.apcommerce.couchbase.CommercePassesRepository;
import com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ReservationTransferScreenFragment_MembersInjector implements sk0.b<ReservationTransferScreenFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<APCommerceConfiguration> apCommerceConfigurationProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceGlobalRepository> commerceGlobalRepositoryProvider;
    private final j<CommercePassesRepository> commercePassesRepositoryProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<o> crashHelperProvider;
    private final j<CommerceHybridEnvironment> environmentProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider2;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<PassesResourceManager> passesResourceManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<x> timeProvider;

    private ReservationTransferScreenFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<APCommerceConfiguration> jVar11, j<x> jVar12, j<n> jVar13, j<CommerceHybridEnvironment> jVar14, j<CommerceGlobalRepository> jVar15, j<GlobalResourceManager> jVar16, j<PassesResourceManager> jVar17, j<CommercePassesRepository> jVar18, j<com.disney.wdpro.commons.j> jVar19, j<GlobalResourceManager> jVar20) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.appVersionUtilsProvider = jVar10;
        this.apCommerceConfigurationProvider = jVar11;
        this.timeProvider = jVar12;
        this.parkAppConfigurationProvider = jVar13;
        this.environmentProvider = jVar14;
        this.commerceGlobalRepositoryProvider = jVar15;
        this.globalResourceManagerProvider = jVar16;
        this.passesResourceManagerProvider = jVar17;
        this.commercePassesRepositoryProvider = jVar18;
        this.commonsEnvironmentProvider = jVar19;
        this.globalResourceManagerProvider2 = jVar20;
    }

    public static sk0.b<ReservationTransferScreenFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<APCommerceConfiguration> jVar11, j<x> jVar12, j<n> jVar13, j<CommerceHybridEnvironment> jVar14, j<CommerceGlobalRepository> jVar15, j<GlobalResourceManager> jVar16, j<PassesResourceManager> jVar17, j<CommercePassesRepository> jVar18, j<com.disney.wdpro.commons.j> jVar19, j<GlobalResourceManager> jVar20) {
        return new ReservationTransferScreenFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static void injectGlobalResourceManager(ReservationTransferScreenFragment reservationTransferScreenFragment, GlobalResourceManager globalResourceManager) {
        reservationTransferScreenFragment.globalResourceManager = globalResourceManager;
    }

    public void injectMembers(ReservationTransferScreenFragment reservationTransferScreenFragment) {
        com.disney.wdpro.commons.g.d(reservationTransferScreenFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(reservationTransferScreenFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(reservationTransferScreenFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(reservationTransferScreenFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(reservationTransferScreenFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(reservationTransferScreenFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(reservationTransferScreenFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(reservationTransferScreenFragment, (dagger.android.f) this.androidInjectorProvider.get());
        APCommerceBaseFragment_MembersInjector.injectRemoteConfiguration(reservationTransferScreenFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        APCommerceBaseFragment_MembersInjector.injectAppVersionUtils(reservationTransferScreenFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        APCommerceBaseFragment_MembersInjector.injectApCommerceConfiguration(reservationTransferScreenFragment, (APCommerceConfiguration) this.apCommerceConfigurationProvider.get());
        APCommerceBaseFragment_MembersInjector.injectTime(reservationTransferScreenFragment, (x) this.timeProvider.get());
        APCommerceBaseFragment_MembersInjector.injectParkAppConfiguration(reservationTransferScreenFragment, (n) this.parkAppConfigurationProvider.get());
        APCommerceBaseFragment_MembersInjector.injectEnvironment(reservationTransferScreenFragment, (CommerceHybridEnvironment) this.environmentProvider.get());
        APCommerceBaseFragment_MembersInjector.injectCommerceGlobalRepository(reservationTransferScreenFragment, (CommerceGlobalRepository) this.commerceGlobalRepositoryProvider.get());
        APCommerceBaseFragment_MembersInjector.injectGlobalResourceManager(reservationTransferScreenFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        APCommerceBaseFragment_MembersInjector.injectPassesResourceManager(reservationTransferScreenFragment, (PassesResourceManager) this.passesResourceManagerProvider.get());
        APCommerceBaseFragment_MembersInjector.injectCommercePassesRepository(reservationTransferScreenFragment, (CommercePassesRepository) this.commercePassesRepositoryProvider.get());
        APCommerceBaseFragment_MembersInjector.injectCommonsEnvironment(reservationTransferScreenFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        injectGlobalResourceManager(reservationTransferScreenFragment, (GlobalResourceManager) this.globalResourceManagerProvider2.get());
    }
}
