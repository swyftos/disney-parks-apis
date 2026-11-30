package com.disney.wdpro.ticketcommerce.ui.fragments;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.presenters.PartySelectPresenter;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes28.dex */
public final class PartySelectFragment_MembersInjector implements im0.b<PartySelectFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final jm0.j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final jm0.j<CouchbaseResourceManager> couchbaseResourceManagerProvider2;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<PartySelectPresenter> partySelectPresenterProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final jm0.j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;

    private PartySelectFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RemoteConfiguration> jVar9, jm0.j<com.disney.wdpro.commons.utils.a> jVar10, jm0.j<TicketCommerceConfiguration> jVar11, jm0.j<CouchbaseResourceManager> jVar12, jm0.j<GlobalResourceManager> jVar13, jm0.j<com.disney.wdpro.commons.j> jVar14, jm0.j<PartySelectPresenter> jVar15, jm0.j<TicketModsUpgradesDataManager> jVar16, jm0.j<CouchbaseResourceManager> jVar17) {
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
        this.partySelectPresenterProvider = jVar15;
        this.ticketModsUpgradesDataManagerProvider = jVar16;
        this.couchbaseResourceManagerProvider2 = jVar17;
    }

    public static im0.b<PartySelectFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<RemoteConfiguration> jVar9, jm0.j<com.disney.wdpro.commons.utils.a> jVar10, jm0.j<TicketCommerceConfiguration> jVar11, jm0.j<CouchbaseResourceManager> jVar12, jm0.j<GlobalResourceManager> jVar13, jm0.j<com.disney.wdpro.commons.j> jVar14, jm0.j<PartySelectPresenter> jVar15, jm0.j<TicketModsUpgradesDataManager> jVar16, jm0.j<CouchbaseResourceManager> jVar17) {
        return new PartySelectFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectCouchbaseResourceManager(PartySelectFragment partySelectFragment, CouchbaseResourceManager couchbaseResourceManager) {
        partySelectFragment.couchbaseResourceManager = couchbaseResourceManager;
    }

    public static void injectPartySelectPresenter(PartySelectFragment partySelectFragment, PartySelectPresenter partySelectPresenter) {
        partySelectFragment.partySelectPresenter = partySelectPresenter;
    }

    public static void injectTicketModsUpgradesDataManager(PartySelectFragment partySelectFragment, TicketModsUpgradesDataManager ticketModsUpgradesDataManager) {
        partySelectFragment.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
    }

    public void injectMembers(PartySelectFragment partySelectFragment) {
        com.disney.wdpro.commons.g.d(partySelectFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(partySelectFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(partySelectFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(partySelectFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(partySelectFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(partySelectFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(partySelectFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(partySelectFragment, (dagger.android.f) this.androidInjectorProvider.get());
        TicketCommerceBaseFragment_MembersInjector.injectRemoteConfiguration(partySelectFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        TicketCommerceBaseFragment_MembersInjector.injectAppVersionUtils(partySelectFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        TicketCommerceBaseFragment_MembersInjector.injectTicketCommerceConfiguration(partySelectFragment, (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get());
        TicketCommerceBaseFragment_MembersInjector.injectCouchbaseResourceManager(partySelectFragment, (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
        TicketCommerceBaseFragment_MembersInjector.injectGlobalResourceManager(partySelectFragment, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        TicketCommerceBaseFragment_MembersInjector.injectCommonsEnvironment(partySelectFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
        injectPartySelectPresenter(partySelectFragment, (PartySelectPresenter) this.partySelectPresenterProvider.get());
        injectTicketModsUpgradesDataManager(partySelectFragment, (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get());
        injectCouchbaseResourceManager(partySelectFragment, (CouchbaseResourceManager) this.couchbaseResourceManagerProvider2.get());
    }
}
