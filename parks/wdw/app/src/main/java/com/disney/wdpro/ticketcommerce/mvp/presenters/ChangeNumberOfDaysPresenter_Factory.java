package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public final class ChangeNumberOfDaysPresenter_Factory implements jm0.e<ChangeNumberOfDaysPresenter> {
    private final jm0.j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Bus> busProvider;
    private final jm0.j<ChangeNumberOfDaysInteractor> changeNumberOfDaysInteractorProvider;
    private final jm0.j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final jm0.j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final jm0.j<ModificationsResourceProvider> modificationsResourceProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final jm0.j<TicketCommerceResourceProvider> ticketCommerceResourceProvider;
    private final jm0.j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;
    private final jm0.j<TicketModsUpgradesStringFormatterHelper> ticketModsUpgradesStringFormatterHelperProvider;
    private final jm0.j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;

    private ChangeNumberOfDaysPresenter_Factory(jm0.j<Bus> jVar, jm0.j<ChangeNumberOfDaysInteractor> jVar2, jm0.j<ModificationsResourceProvider> jVar3, jm0.j<TicketCommerceResourceProvider> jVar4, jm0.j<TicketCommerceConfiguration> jVar5, jm0.j<com.disney.wdpro.analytics.k> jVar6, jm0.j<TicketModsUpgradesDataManager> jVar7, jm0.j<TicketModsUpgradesStringFormatterHelper> jVar8, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar9, jm0.j<RemoteConfiguration> jVar10, jm0.j<com.disney.wdpro.commons.utils.a> jVar11, jm0.j<UnifiedCheckoutSecretConfig> jVar12, jm0.j<com.disney.wdpro.analytics.a> jVar13, jm0.j<CouchbaseResourceManager> jVar14) {
        this.busProvider = jVar;
        this.changeNumberOfDaysInteractorProvider = jVar2;
        this.modificationsResourceProvider = jVar3;
        this.ticketCommerceResourceProvider = jVar4;
        this.ticketCommerceConfigurationProvider = jVar5;
        this.analyticsHelperProvider = jVar6;
        this.ticketModsUpgradesDataManagerProvider = jVar7;
        this.ticketModsUpgradesStringFormatterHelperProvider = jVar8;
        this.crashHelperProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
        this.unifiedCheckoutSecretConfigProvider = jVar12;
        this.abTestingHelperProvider = jVar13;
        this.couchbaseResourceManagerProvider = jVar14;
    }

    public static ChangeNumberOfDaysPresenter_Factory create(jm0.j<Bus> jVar, jm0.j<ChangeNumberOfDaysInteractor> jVar2, jm0.j<ModificationsResourceProvider> jVar3, jm0.j<TicketCommerceResourceProvider> jVar4, jm0.j<TicketCommerceConfiguration> jVar5, jm0.j<com.disney.wdpro.analytics.k> jVar6, jm0.j<TicketModsUpgradesDataManager> jVar7, jm0.j<TicketModsUpgradesStringFormatterHelper> jVar8, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar9, jm0.j<RemoteConfiguration> jVar10, jm0.j<com.disney.wdpro.commons.utils.a> jVar11, jm0.j<UnifiedCheckoutSecretConfig> jVar12, jm0.j<com.disney.wdpro.analytics.a> jVar13, jm0.j<CouchbaseResourceManager> jVar14) {
        return new ChangeNumberOfDaysPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static ChangeNumberOfDaysPresenter newInstance(Bus bus, ChangeNumberOfDaysInteractor changeNumberOfDaysInteractor, ModificationsResourceProvider modificationsResourceProvider, TicketCommerceResourceProvider ticketCommerceResourceProvider, TicketCommerceConfiguration ticketCommerceConfiguration, com.disney.wdpro.analytics.k kVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.a aVar2, CouchbaseResourceManager couchbaseResourceManager) {
        return new ChangeNumberOfDaysPresenter(bus, changeNumberOfDaysInteractor, modificationsResourceProvider, ticketCommerceResourceProvider, ticketCommerceConfiguration, kVar, ticketModsUpgradesDataManager, ticketModsUpgradesStringFormatterHelper, tnPClientServicesNewRelicCrashHelper, remoteConfiguration, aVar, unifiedCheckoutSecretConfig, aVar2, couchbaseResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChangeNumberOfDaysPresenter m65get() {
        return newInstance((Bus) this.busProvider.get(), (ChangeNumberOfDaysInteractor) this.changeNumberOfDaysInteractorProvider.get(), (ModificationsResourceProvider) this.modificationsResourceProvider.get(), (TicketCommerceResourceProvider) this.ticketCommerceResourceProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get(), (TicketModsUpgradesStringFormatterHelper) this.ticketModsUpgradesStringFormatterHelperProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get(), (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
    }
}
