package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public final class PartySelectPresenter_Factory implements jm0.e<PartySelectPresenter> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Bus> busProvider;
    private final jm0.j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final jm0.j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final jm0.j<ModificationsResourceProvider> modificationsResourceProvider;
    private final jm0.j<PartySelectInteractor> partySelectInteractorProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;
    private final jm0.j<TicketModsUpgradesStringFormatterHelper> ticketModsUpgradesStringFormatterHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.h> ticketSalesAvailabilityProvider;
    private final jm0.j<x> timeProvider;

    private PartySelectPresenter_Factory(jm0.j<Bus> jVar, jm0.j<PartySelectInteractor> jVar2, jm0.j<ModificationsResourceProvider> jVar3, jm0.j<x> jVar4, jm0.j<com.disney.wdpro.analytics.k> jVar5, jm0.j<RemoteConfiguration> jVar6, jm0.j<com.disney.wdpro.commons.utils.a> jVar7, jm0.j<TicketModsUpgradesDataManager> jVar8, jm0.j<TicketModsUpgradesStringFormatterHelper> jVar9, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar10, jm0.j<com.disney.wdpro.commons.h> jVar11, jm0.j<CouchbaseResourceManager> jVar12) {
        this.busProvider = jVar;
        this.partySelectInteractorProvider = jVar2;
        this.modificationsResourceProvider = jVar3;
        this.timeProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.remoteConfigurationProvider = jVar6;
        this.appVersionUtilsProvider = jVar7;
        this.ticketModsUpgradesDataManagerProvider = jVar8;
        this.ticketModsUpgradesStringFormatterHelperProvider = jVar9;
        this.crashHelperProvider = jVar10;
        this.ticketSalesAvailabilityProvider = jVar11;
        this.couchbaseResourceManagerProvider = jVar12;
    }

    public static PartySelectPresenter_Factory create(jm0.j<Bus> jVar, jm0.j<PartySelectInteractor> jVar2, jm0.j<ModificationsResourceProvider> jVar3, jm0.j<x> jVar4, jm0.j<com.disney.wdpro.analytics.k> jVar5, jm0.j<RemoteConfiguration> jVar6, jm0.j<com.disney.wdpro.commons.utils.a> jVar7, jm0.j<TicketModsUpgradesDataManager> jVar8, jm0.j<TicketModsUpgradesStringFormatterHelper> jVar9, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar10, jm0.j<com.disney.wdpro.commons.h> jVar11, jm0.j<CouchbaseResourceManager> jVar12) {
        return new PartySelectPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static PartySelectPresenter newInstance(Bus bus, PartySelectInteractor partySelectInteractor, ModificationsResourceProvider modificationsResourceProvider, x xVar, com.disney.wdpro.analytics.k kVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, com.disney.wdpro.commons.h hVar, CouchbaseResourceManager couchbaseResourceManager) {
        return new PartySelectPresenter(bus, partySelectInteractor, modificationsResourceProvider, xVar, kVar, remoteConfiguration, aVar, ticketModsUpgradesDataManager, ticketModsUpgradesStringFormatterHelper, tnPClientServicesNewRelicCrashHelper, hVar, couchbaseResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartySelectPresenter m72get() {
        return newInstance((Bus) this.busProvider.get(), (PartySelectInteractor) this.partySelectInteractorProvider.get(), (ModificationsResourceProvider) this.modificationsResourceProvider.get(), (x) this.timeProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get(), (TicketModsUpgradesStringFormatterHelper) this.ticketModsUpgradesStringFormatterHelperProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get(), (com.disney.wdpro.commons.h) this.ticketSalesAvailabilityProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
    }
}
