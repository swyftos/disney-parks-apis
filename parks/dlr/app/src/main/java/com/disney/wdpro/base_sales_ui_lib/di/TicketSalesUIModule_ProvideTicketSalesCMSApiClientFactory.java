package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.model.cms.TicketSalesCMSApiClient;
import com.disney.wdpro.base_sales_ui_lib.model.cms.TicketSalesCMSApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class TicketSalesUIModule_ProvideTicketSalesCMSApiClientFactory implements e<TicketSalesCMSApiClient> {
    private final TicketSalesUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<TicketSalesCMSApiClientImpl> ticketSalesCMSApiClientImplProvider;

    private TicketSalesUIModule_ProvideTicketSalesCMSApiClientFactory(TicketSalesUIModule ticketSalesUIModule, j<ProxyFactory> jVar, j<TicketSalesCMSApiClientImpl> jVar2) {
        this.module = ticketSalesUIModule;
        this.proxyFactoryProvider = jVar;
        this.ticketSalesCMSApiClientImplProvider = jVar2;
    }

    public static TicketSalesUIModule_ProvideTicketSalesCMSApiClientFactory create(TicketSalesUIModule ticketSalesUIModule, j<ProxyFactory> jVar, j<TicketSalesCMSApiClientImpl> jVar2) {
        return new TicketSalesUIModule_ProvideTicketSalesCMSApiClientFactory(ticketSalesUIModule, jVar, jVar2);
    }

    public static TicketSalesCMSApiClient provideTicketSalesCMSApiClient(TicketSalesUIModule ticketSalesUIModule, ProxyFactory proxyFactory, TicketSalesCMSApiClientImpl ticketSalesCMSApiClientImpl) {
        return (TicketSalesCMSApiClient) i.e(ticketSalesUIModule.provideTicketSalesCMSApiClient(proxyFactory, ticketSalesCMSApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesCMSApiClient m240get() {
        return provideTicketSalesCMSApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (TicketSalesCMSApiClientImpl) this.ticketSalesCMSApiClientImplProvider.get());
    }
}
