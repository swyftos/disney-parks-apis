package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor;
import com.disney.wdpro.ticketcommerce.ui.managers.ParkHoursScheduleRepository;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public final class ChangeParkPresenter_Factory implements jm0.e<ChangeParkPresenter> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Bus> busProvider;
    private final jm0.j<ChangeParkInteractor> changeParkInteractorProvider;
    private final jm0.j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final jm0.j<ModificationsResourceProvider> modificationsResourceProvider;
    private final jm0.j<ParkHoursScheduleRepository> parkHoursScheduleRepositoryProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final jm0.j<TicketCommerceResourceProvider> ticketCommerceResourceProvider;
    private final jm0.j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;
    private final jm0.j<TicketModsUpgradesStringFormatterHelper> ticketModsUpgradesStringFormatterHelperProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;

    private ChangeParkPresenter_Factory(jm0.j<Bus> jVar, jm0.j<ChangeParkInteractor> jVar2, jm0.j<ModificationsResourceProvider> jVar3, jm0.j<TicketCommerceResourceProvider> jVar4, jm0.j<TicketCommerceConfiguration> jVar5, jm0.j<TicketModsUpgradesDataManager> jVar6, jm0.j<TicketModsUpgradesStringFormatterHelper> jVar7, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar8, jm0.j<RemoteConfiguration> jVar9, jm0.j<com.disney.wdpro.commons.utils.a> jVar10, jm0.j<UnifiedCheckoutSecretConfig> jVar11, jm0.j<com.disney.wdpro.analytics.k> jVar12, jm0.j<ParkHoursScheduleRepository> jVar13, jm0.j<x> jVar14) {
        this.busProvider = jVar;
        this.changeParkInteractorProvider = jVar2;
        this.modificationsResourceProvider = jVar3;
        this.ticketCommerceResourceProvider = jVar4;
        this.ticketCommerceConfigurationProvider = jVar5;
        this.ticketModsUpgradesDataManagerProvider = jVar6;
        this.ticketModsUpgradesStringFormatterHelperProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.appVersionUtilsProvider = jVar10;
        this.unifiedCheckoutSecretConfigProvider = jVar11;
        this.analyticsHelperProvider = jVar12;
        this.parkHoursScheduleRepositoryProvider = jVar13;
        this.timeProvider = jVar14;
    }

    public static ChangeParkPresenter_Factory create(jm0.j<Bus> jVar, jm0.j<ChangeParkInteractor> jVar2, jm0.j<ModificationsResourceProvider> jVar3, jm0.j<TicketCommerceResourceProvider> jVar4, jm0.j<TicketCommerceConfiguration> jVar5, jm0.j<TicketModsUpgradesDataManager> jVar6, jm0.j<TicketModsUpgradesStringFormatterHelper> jVar7, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar8, jm0.j<RemoteConfiguration> jVar9, jm0.j<com.disney.wdpro.commons.utils.a> jVar10, jm0.j<UnifiedCheckoutSecretConfig> jVar11, jm0.j<com.disney.wdpro.analytics.k> jVar12, jm0.j<ParkHoursScheduleRepository> jVar13, jm0.j<x> jVar14) {
        return new ChangeParkPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static ChangeParkPresenter newInstance(Bus bus, ChangeParkInteractor changeParkInteractor, ModificationsResourceProvider modificationsResourceProvider, TicketCommerceResourceProvider ticketCommerceResourceProvider, TicketCommerceConfiguration ticketCommerceConfiguration, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.k kVar, ParkHoursScheduleRepository parkHoursScheduleRepository, x xVar) {
        return new ChangeParkPresenter(bus, changeParkInteractor, modificationsResourceProvider, ticketCommerceResourceProvider, ticketCommerceConfiguration, ticketModsUpgradesDataManager, ticketModsUpgradesStringFormatterHelper, tnPClientServicesNewRelicCrashHelper, remoteConfiguration, aVar, unifiedCheckoutSecretConfig, kVar, parkHoursScheduleRepository, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChangeParkPresenter m66get() {
        return newInstance((Bus) this.busProvider.get(), (ChangeParkInteractor) this.changeParkInteractorProvider.get(), (ModificationsResourceProvider) this.modificationsResourceProvider.get(), (TicketCommerceResourceProvider) this.ticketCommerceResourceProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get(), (TicketModsUpgradesStringFormatterHelper) this.ticketModsUpgradesStringFormatterHelperProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (ParkHoursScheduleRepository) this.parkHoursScheduleRepositoryProvider.get(), (x) this.timeProvider.get());
    }
}
