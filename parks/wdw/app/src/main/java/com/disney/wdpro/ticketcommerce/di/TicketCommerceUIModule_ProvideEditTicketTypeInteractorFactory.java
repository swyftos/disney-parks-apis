package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideEditTicketTypeInteractorFactory implements e<ChangeTicketTypeInteractor> {
    private final j<ChangeTicketTypeInteractorImpl> editTicketTypeIteractorProvider;
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketCommerceUIModule_ProvideEditTicketTypeInteractorFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<ChangeTicketTypeInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.editTicketTypeIteractorProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideEditTicketTypeInteractorFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<ChangeTicketTypeInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvideEditTicketTypeInteractorFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static ChangeTicketTypeInteractor provideEditTicketTypeInteractor(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, ChangeTicketTypeInteractorImpl changeTicketTypeInteractorImpl) {
        return (ChangeTicketTypeInteractor) i.e(ticketCommerceUIModule.provideEditTicketTypeInteractor(proxyFactory, changeTicketTypeInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChangeTicketTypeInteractor m14get() {
        return provideEditTicketTypeInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ChangeTicketTypeInteractorImpl) this.editTicketTypeIteractorProvider.get());
    }
}
