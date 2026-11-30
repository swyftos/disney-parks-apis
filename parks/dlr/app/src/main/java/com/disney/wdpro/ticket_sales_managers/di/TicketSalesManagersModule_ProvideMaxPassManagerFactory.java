package com.disney.wdpro.ticket_sales_managers.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticket_sales_managers.MaxPassManager;
import com.disney.wdpro.ticket_sales_managers.MaxPassManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketSalesManagersModule_ProvideMaxPassManagerFactory implements e<MaxPassManager> {
    private final j<MaxPassManagerImpl> maxPassManagerImplProvider;
    private final TicketSalesManagersModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketSalesManagersModule_ProvideMaxPassManagerFactory(TicketSalesManagersModule ticketSalesManagersModule, j<ProxyFactory> jVar, j<MaxPassManagerImpl> jVar2) {
        this.module = ticketSalesManagersModule;
        this.proxyFactoryProvider = jVar;
        this.maxPassManagerImplProvider = jVar2;
    }

    public static TicketSalesManagersModule_ProvideMaxPassManagerFactory create(TicketSalesManagersModule ticketSalesManagersModule, j<ProxyFactory> jVar, j<MaxPassManagerImpl> jVar2) {
        return new TicketSalesManagersModule_ProvideMaxPassManagerFactory(ticketSalesManagersModule, jVar, jVar2);
    }

    public static MaxPassManager provideMaxPassManager(TicketSalesManagersModule ticketSalesManagersModule, ProxyFactory proxyFactory, MaxPassManagerImpl maxPassManagerImpl) {
        return (MaxPassManager) i.e(ticketSalesManagersModule.provideMaxPassManager(proxyFactory, maxPassManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MaxPassManager m16get() {
        return provideMaxPassManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MaxPassManagerImpl) this.maxPassManagerImplProvider.get());
    }
}
