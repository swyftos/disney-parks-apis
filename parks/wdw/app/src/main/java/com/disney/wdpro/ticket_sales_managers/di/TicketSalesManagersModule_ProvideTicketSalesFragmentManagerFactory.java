package com.disney.wdpro.ticket_sales_managers.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager;
import com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes13.dex */
public final class TicketSalesManagersModule_ProvideTicketSalesFragmentManagerFactory implements e<TicketSalesFragmentDataManager> {
    private final TicketSalesManagersModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<TicketSalesFragmentDataManagerImpl> ticketSalesFragmentDataManagerProvider;

    private TicketSalesManagersModule_ProvideTicketSalesFragmentManagerFactory(TicketSalesManagersModule ticketSalesManagersModule, j<ProxyFactory> jVar, j<TicketSalesFragmentDataManagerImpl> jVar2) {
        this.module = ticketSalesManagersModule;
        this.proxyFactoryProvider = jVar;
        this.ticketSalesFragmentDataManagerProvider = jVar2;
    }

    public static TicketSalesManagersModule_ProvideTicketSalesFragmentManagerFactory create(TicketSalesManagersModule ticketSalesManagersModule, j<ProxyFactory> jVar, j<TicketSalesFragmentDataManagerImpl> jVar2) {
        return new TicketSalesManagersModule_ProvideTicketSalesFragmentManagerFactory(ticketSalesManagersModule, jVar, jVar2);
    }

    public static TicketSalesFragmentDataManager provideTicketSalesFragmentManager(TicketSalesManagersModule ticketSalesManagersModule, ProxyFactory proxyFactory, TicketSalesFragmentDataManagerImpl ticketSalesFragmentDataManagerImpl) {
        return (TicketSalesFragmentDataManager) i.e(ticketSalesManagersModule.provideTicketSalesFragmentManager(proxyFactory, ticketSalesFragmentDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesFragmentDataManager m41get() {
        return provideTicketSalesFragmentManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (TicketSalesFragmentDataManagerImpl) this.ticketSalesFragmentDataManagerProvider.get());
    }
}
