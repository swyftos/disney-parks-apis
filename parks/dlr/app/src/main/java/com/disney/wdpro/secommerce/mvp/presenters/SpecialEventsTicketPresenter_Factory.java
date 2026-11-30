package com.disney.wdpro.secommerce.mvp.presenters;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.h;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.ui.manager.GlobalResourceManager;
import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventsTicketPresenter_Factory implements e<SpecialEventsTicketPresenter> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<Bus> busProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<SpecialEventCommerceConfiguration> specialEventCommerceConfigurationProvider;
    private final j<h> ticketSalesAvailabilityProvider;

    private SpecialEventsTicketPresenter_Factory(j<Bus> jVar, j<RemoteConfiguration> jVar2, j<h> jVar3, j<SpecialEventCommerceConfiguration> jVar4, j<com.disney.wdpro.commons.utils.a> jVar5, j<GlobalResourceManager> jVar6) {
        this.busProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.ticketSalesAvailabilityProvider = jVar3;
        this.specialEventCommerceConfigurationProvider = jVar4;
        this.appVersionUtilsProvider = jVar5;
        this.globalResourceManagerProvider = jVar6;
    }

    public static SpecialEventsTicketPresenter_Factory create(j<Bus> jVar, j<RemoteConfiguration> jVar2, j<h> jVar3, j<SpecialEventCommerceConfiguration> jVar4, j<com.disney.wdpro.commons.utils.a> jVar5, j<GlobalResourceManager> jVar6) {
        return new SpecialEventsTicketPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static SpecialEventsTicketPresenter newInstance(Bus bus, RemoteConfiguration remoteConfiguration, h hVar, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, com.disney.wdpro.commons.utils.a aVar, GlobalResourceManager globalResourceManager) {
        return new SpecialEventsTicketPresenter(bus, remoteConfiguration, hVar, specialEventCommerceConfiguration, aVar, globalResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventsTicketPresenter m28get() {
        return newInstance((Bus) this.busProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (h) this.ticketSalesAvailabilityProvider.get(), (SpecialEventCommerceConfiguration) this.specialEventCommerceConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
