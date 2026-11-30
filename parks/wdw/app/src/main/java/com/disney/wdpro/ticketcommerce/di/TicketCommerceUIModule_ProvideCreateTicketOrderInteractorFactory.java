package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CreateTicketOrderInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CreateTicketOrderInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideCreateTicketOrderInteractorFactory implements e<CreateTicketOrderInteractor> {
    private final j<CreateTicketOrderInteractorImpl> createTicketOrderInteractorProvider;
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketCommerceUIModule_ProvideCreateTicketOrderInteractorFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<CreateTicketOrderInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.createTicketOrderInteractorProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideCreateTicketOrderInteractorFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<CreateTicketOrderInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvideCreateTicketOrderInteractorFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static CreateTicketOrderInteractor provideCreateTicketOrderInteractor(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, CreateTicketOrderInteractorImpl createTicketOrderInteractorImpl) {
        return (CreateTicketOrderInteractor) i.e(ticketCommerceUIModule.provideCreateTicketOrderInteractor(proxyFactory, createTicketOrderInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreateTicketOrderInteractor m12get() {
        return provideCreateTicketOrderInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CreateTicketOrderInteractorImpl) this.createTicketOrderInteractorProvider.get());
    }
}
