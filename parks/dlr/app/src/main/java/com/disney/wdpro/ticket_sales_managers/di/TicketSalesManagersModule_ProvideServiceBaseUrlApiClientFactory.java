package com.disney.wdpro.ticket_sales_managers.di;

import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.ServiceBaseUrlApiClient;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketSalesManagersModule_ProvideServiceBaseUrlApiClientFactory implements e<ServiceBaseUrlApiClient> {
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final TicketSalesManagersModule module;

    private TicketSalesManagersModule_ProvideServiceBaseUrlApiClientFactory(TicketSalesManagersModule ticketSalesManagersModule, j<com.disney.wdpro.commons.j> jVar) {
        this.module = ticketSalesManagersModule;
        this.commonsEnvironmentProvider = jVar;
    }

    public static TicketSalesManagersModule_ProvideServiceBaseUrlApiClientFactory create(TicketSalesManagersModule ticketSalesManagersModule, j<com.disney.wdpro.commons.j> jVar) {
        return new TicketSalesManagersModule_ProvideServiceBaseUrlApiClientFactory(ticketSalesManagersModule, jVar);
    }

    public static ServiceBaseUrlApiClient provideServiceBaseUrlApiClient(TicketSalesManagersModule ticketSalesManagersModule, com.disney.wdpro.commons.j jVar) {
        return (ServiceBaseUrlApiClient) i.e(ticketSalesManagersModule.provideServiceBaseUrlApiClient(jVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ServiceBaseUrlApiClient m17get() {
        return provideServiceBaseUrlApiClient(this.module, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
    }
}
