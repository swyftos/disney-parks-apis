package com.disney.wdpro.ticketcommerce.ui.fragments;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.presenters.ChangeNumberOfDaysPresenter;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes28.dex */
public final class ChangeNumberOfDaysFragment_MembersInjector implements im0.b<ChangeNumberOfDaysFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final jm0.j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<ChangeNumberOfDaysPresenter> presenterProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final jm0.j<TicketCommerceResourceProvider> ticketCommerceResourceProvider;
    private final jm0.j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;

    private ChangeNumberOfDaysFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RemoteConfiguration> jVar9, jm0.j<com.disney.wdpro.commons.utils.a> jVar10, jm0.j<TicketCommerceConfiguration> jVar11, jm0.j<CouchbaseResourceManager> jVar12, jm0.j<GlobalResourceManager> jVar13, jm0.j<com.disney.wdpro.commons.j> jVar14, jm0.j<ChangeNumberOfDaysPresenter> jVar15, jm0.j<TicketModsUpgradesDataManager> jVar16, jm0.j<TicketCommerceResourceProvider> jVar17) {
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
        this.ticketCommerceConfigurationProvider = jVar11;
        this.couchbaseResourceManagerProvider = jVar12;
        this.globalResourceManagerProvider = jVar13;
        this.commonsEnvironmentProvider = jVar14;
        this.presenterProvider = jVar15;
        this.ticketModsUpgradesDataManagerProvider = jVar16;
        this.ticketCommerceResourceProvider = jVar17;
    }

    public static im0.b<ChangeNumberOfDaysFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RemoteConfiguration> jVar9, jm0.j<com.disney.wdpro.commons.utils.a> jVar10, jm0.j<TicketCommerceConfiguration> jVar11, jm0.j<CouchbaseResourceManager> jVar12, jm0.j<GlobalResourceManager> jVar13, jm0.j<com.disney.wdpro.commons.j> jVar14, jm0.j<ChangeNumberOfDaysPresenter> jVar15, jm0.j<TicketModsUpgradesDataManager> jVar16, jm0.j<TicketCommerceResourceProvider> jVar17) {
        return new ChangeNumberOfDaysFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectPresenter(ChangeNumberOfDaysFragment changeNumberOfDaysFragment, ChangeNumberOfDaysPresenter changeNumberOfDaysPresenter) {
        changeNumberOfDaysFragment.presenter = changeNumberOfDaysPresenter;
    }

    public static void injectTicketCommerceResourceProvider(ChangeNumberOfDaysFragment changeNumberOfDaysFragment, TicketCommerceResourceProvider ticketCommerceResourceProvider) {
        changeNumberOfDaysFragment.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
    }

    public static void injectTicketModsUpgradesDataManager(ChangeNumberOfDaysFragment changeNumberOfDaysFragment, TicketModsUpgradesDataManager ticketModsUpgradesDataManager) {
        changeNumberOfDaysFragment.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
    }

    public void injectMembers(ChangeNumberOfDaysFragment changeNumberOfDaysFragment) {
        com.disney.wdpro.commons.g.d(changeNumberOfDaysFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(changeNumberOfDaysFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(changeNumberOfDaysFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(changeNumberOfDaysFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(changeNumberOfDaysFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(changeNumberOfDaysFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(changeNumberOfDaysFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(changeNumberOfDaysFragment, (dagger.android.f) this.androidInjectorProvider.get());
        TicketCommerceBaseFragment_MembersInjector.injectRemoteConfiguration(changeNumberOfDaysFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        TicketCommerceBaseFragment_MembersInjector.injectAppVersionUtils(changeNumberOfDaysFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        TicketCommerceBaseFragment_MembersInjector.injectTicketCommerceConfiguration(changeNumberOfDaysFragment, (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get());
        TicketCommerceBaseFragment_MembersInjector.injectCouchbaseResourceManager(changeNumberOfDaysFragment, (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
        TicketCommerceBaseFragment_MembersInjector.injectGlobalResourceManager(changeNumberOfDaysFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        TicketCommerceBaseFragment_MembersInjector.injectCommonsEnvironment(changeNumberOfDaysFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        injectPresenter(changeNumberOfDaysFragment, (ChangeNumberOfDaysPresenter) this.presenterProvider.get());
        injectTicketModsUpgradesDataManager(changeNumberOfDaysFragment, (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get());
        injectTicketCommerceResourceProvider(changeNumberOfDaysFragment, (TicketCommerceResourceProvider) this.ticketCommerceResourceProvider.get());
    }
}
