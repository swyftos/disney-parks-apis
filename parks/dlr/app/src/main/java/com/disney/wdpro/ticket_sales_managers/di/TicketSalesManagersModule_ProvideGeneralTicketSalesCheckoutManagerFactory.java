package com.disney.wdpro.ticket_sales_managers.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager;
import com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketSalesManagersModule_ProvideGeneralTicketSalesCheckoutManagerFactory implements e<GeneralTicketSalesCheckoutManager> {
    private final j<GeneralTicketSalesCheckoutManagerImpl> implProvider;
    private final TicketSalesManagersModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketSalesManagersModule_ProvideGeneralTicketSalesCheckoutManagerFactory(TicketSalesManagersModule ticketSalesManagersModule, j<ProxyFactory> jVar, j<GeneralTicketSalesCheckoutManagerImpl> jVar2) {
        this.module = ticketSalesManagersModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static TicketSalesManagersModule_ProvideGeneralTicketSalesCheckoutManagerFactory create(TicketSalesManagersModule ticketSalesManagersModule, j<ProxyFactory> jVar, j<GeneralTicketSalesCheckoutManagerImpl> jVar2) {
        return new TicketSalesManagersModule_ProvideGeneralTicketSalesCheckoutManagerFactory(ticketSalesManagersModule, jVar, jVar2);
    }

    public static GeneralTicketSalesCheckoutManager provideGeneralTicketSalesCheckoutManager(TicketSalesManagersModule ticketSalesManagersModule, ProxyFactory proxyFactory, GeneralTicketSalesCheckoutManagerImpl generalTicketSalesCheckoutManagerImpl) {
        return (GeneralTicketSalesCheckoutManager) i.e(ticketSalesManagersModule.provideGeneralTicketSalesCheckoutManager(proxyFactory, generalTicketSalesCheckoutManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeneralTicketSalesCheckoutManager m14get() {
        return provideGeneralTicketSalesCheckoutManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (GeneralTicketSalesCheckoutManagerImpl) this.implProvider.get());
    }
}
