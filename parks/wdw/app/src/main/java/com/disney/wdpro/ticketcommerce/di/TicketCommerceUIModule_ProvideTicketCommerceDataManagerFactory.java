package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideTicketCommerceDataManagerFactory implements e<TicketSalesInteractor> {
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<TicketSalesInteractorImpl> ticketSalesDataManagerProvider;

    private TicketCommerceUIModule_ProvideTicketCommerceDataManagerFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<TicketSalesInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.ticketSalesDataManagerProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideTicketCommerceDataManagerFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<TicketSalesInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvideTicketCommerceDataManagerFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static TicketSalesInteractor provideTicketCommerceDataManager(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, TicketSalesInteractorImpl ticketSalesInteractorImpl) {
        return (TicketSalesInteractor) i.e(ticketCommerceUIModule.provideTicketCommerceDataManager(proxyFactory, ticketSalesInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesInteractor m23get() {
        return provideTicketCommerceDataManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (TicketSalesInteractorImpl) this.ticketSalesDataManagerProvider.get());
    }
}
