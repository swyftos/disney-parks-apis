package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public final class ChangeDatesPresenter_Factory implements jm0.e<ChangeDatesPresenter> {
    private final jm0.j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Bus> busProvider;
    private final jm0.j<CalendarInteractor> calendarInteractorProvider;
    private final jm0.j<ChangeDatesInteractor> changeDatesInteractorProvider;
    private final jm0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final jm0.j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final jm0.j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final jm0.j<ModificationsResourceProvider> modificationsResourceProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final jm0.j<TicketCommerceResourceProvider> ticketCommerceResourceProvider;
    private final jm0.j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;
    private final jm0.j<TicketModsUpgradesStringFormatterHelper> ticketModsUpgradesStringFormatterHelperProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;

    private ChangeDatesPresenter_Factory(jm0.j<Bus> jVar, jm0.j<ChangeDatesInteractor> jVar2, jm0.j<CalendarInteractor> jVar3, jm0.j<x> jVar4, jm0.j<ModificationsResourceProvider> jVar5, jm0.j<TicketCommerceResourceProvider> jVar6, jm0.j<TicketCommerceConfiguration> jVar7, jm0.j<com.disney.wdpro.analytics.k> jVar8, jm0.j<TicketModsUpgradesDataManager> jVar9, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar10, jm0.j<RemoteConfiguration> jVar11, jm0.j<com.disney.wdpro.commons.utils.a> jVar12, jm0.j<UnifiedCheckoutSecretConfig> jVar13, jm0.j<com.disney.wdpro.analytics.a> jVar14, jm0.j<com.disney.wdpro.commons.j> jVar15, jm0.j<CouchbaseResourceManager> jVar16, jm0.j<GlobalResourceManager> jVar17, jm0.j<TicketModsUpgradesStringFormatterHelper> jVar18) {
        this.busProvider = jVar;
        this.changeDatesInteractorProvider = jVar2;
        this.calendarInteractorProvider = jVar3;
        this.timeProvider = jVar4;
        this.modificationsResourceProvider = jVar5;
        this.ticketCommerceResourceProvider = jVar6;
        this.ticketCommerceConfigurationProvider = jVar7;
        this.analyticsHelperProvider = jVar8;
        this.ticketModsUpgradesDataManagerProvider = jVar9;
        this.crashHelperProvider = jVar10;
        this.remoteConfigurationProvider = jVar11;
        this.appVersionUtilsProvider = jVar12;
        this.unifiedCheckoutSecretConfigProvider = jVar13;
        this.abTestingHelperProvider = jVar14;
        this.commonsEnvironmentProvider = jVar15;
        this.couchbaseResourceManagerProvider = jVar16;
        this.globalResourceManagerProvider = jVar17;
        this.ticketModsUpgradesStringFormatterHelperProvider = jVar18;
    }

    public static ChangeDatesPresenter_Factory create(jm0.j<Bus> jVar, jm0.j<ChangeDatesInteractor> jVar2, jm0.j<CalendarInteractor> jVar3, jm0.j<x> jVar4, jm0.j<ModificationsResourceProvider> jVar5, jm0.j<TicketCommerceResourceProvider> jVar6, jm0.j<TicketCommerceConfiguration> jVar7, jm0.j<com.disney.wdpro.analytics.k> jVar8, jm0.j<TicketModsUpgradesDataManager> jVar9, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar10, jm0.j<RemoteConfiguration> jVar11, jm0.j<com.disney.wdpro.commons.utils.a> jVar12, jm0.j<UnifiedCheckoutSecretConfig> jVar13, jm0.j<com.disney.wdpro.analytics.a> jVar14, jm0.j<com.disney.wdpro.commons.j> jVar15, jm0.j<CouchbaseResourceManager> jVar16, jm0.j<GlobalResourceManager> jVar17, jm0.j<TicketModsUpgradesStringFormatterHelper> jVar18) {
        return new ChangeDatesPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static ChangeDatesPresenter newInstance(Bus bus, ChangeDatesInteractor changeDatesInteractor, CalendarInteractor calendarInteractor, x xVar, ModificationsResourceProvider modificationsResourceProvider, TicketCommerceResourceProvider ticketCommerceResourceProvider, TicketCommerceConfiguration ticketCommerceConfiguration, com.disney.wdpro.analytics.k kVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.a aVar2, com.disney.wdpro.commons.j jVar, CouchbaseResourceManager couchbaseResourceManager, GlobalResourceManager globalResourceManager, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper) {
        return new ChangeDatesPresenter(bus, changeDatesInteractor, calendarInteractor, xVar, modificationsResourceProvider, ticketCommerceResourceProvider, ticketCommerceConfiguration, kVar, ticketModsUpgradesDataManager, tnPClientServicesNewRelicCrashHelper, remoteConfiguration, aVar, unifiedCheckoutSecretConfig, aVar2, jVar, couchbaseResourceManager, globalResourceManager, ticketModsUpgradesStringFormatterHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChangeDatesPresenter m64get() {
        return newInstance((Bus) this.busProvider.get(), (ChangeDatesInteractor) this.changeDatesInteractorProvider.get(), (CalendarInteractor) this.calendarInteractorProvider.get(), (x) this.timeProvider.get(), (ModificationsResourceProvider) this.modificationsResourceProvider.get(), (TicketCommerceResourceProvider) this.ticketCommerceResourceProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get(), (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get(), (TicketModsUpgradesStringFormatterHelper) this.ticketModsUpgradesStringFormatterHelperProvider.get());
    }
}
