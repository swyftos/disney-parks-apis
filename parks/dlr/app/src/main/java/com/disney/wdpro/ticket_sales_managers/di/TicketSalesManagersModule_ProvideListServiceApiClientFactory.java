package com.disney.wdpro.ticket_sales_managers.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.ListServiceApiClient;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.ListServiceApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketSalesManagersModule_ProvideListServiceApiClientFactory implements e<ListServiceApiClient> {
    private final j<ListServiceApiClientImpl> listServiceApiClientProvider;
    private final TicketSalesManagersModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketSalesManagersModule_ProvideListServiceApiClientFactory(TicketSalesManagersModule ticketSalesManagersModule, j<ProxyFactory> jVar, j<ListServiceApiClientImpl> jVar2) {
        this.module = ticketSalesManagersModule;
        this.proxyFactoryProvider = jVar;
        this.listServiceApiClientProvider = jVar2;
    }

    public static TicketSalesManagersModule_ProvideListServiceApiClientFactory create(TicketSalesManagersModule ticketSalesManagersModule, j<ProxyFactory> jVar, j<ListServiceApiClientImpl> jVar2) {
        return new TicketSalesManagersModule_ProvideListServiceApiClientFactory(ticketSalesManagersModule, jVar, jVar2);
    }

    public static ListServiceApiClient provideListServiceApiClient(TicketSalesManagersModule ticketSalesManagersModule, ProxyFactory proxyFactory, ListServiceApiClientImpl listServiceApiClientImpl) {
        return (ListServiceApiClient) i.e(ticketSalesManagersModule.provideListServiceApiClient(proxyFactory, listServiceApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ListServiceApiClient m15get() {
        return provideListServiceApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ListServiceApiClientImpl) this.listServiceApiClientProvider.get());
    }
}
