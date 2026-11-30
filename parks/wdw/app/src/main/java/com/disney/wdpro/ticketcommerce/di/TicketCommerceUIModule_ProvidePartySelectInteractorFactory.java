package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvidePartySelectInteractorFactory implements e<PartySelectInteractor> {
    private final TicketCommerceUIModule module;
    private final j<PartySelectInteractorImpl> partySelectInteractorProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketCommerceUIModule_ProvidePartySelectInteractorFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<PartySelectInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.partySelectInteractorProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvidePartySelectInteractorFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<PartySelectInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvidePartySelectInteractorFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static PartySelectInteractor providePartySelectInteractor(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, PartySelectInteractorImpl partySelectInteractorImpl) {
        return (PartySelectInteractor) i.e(ticketCommerceUIModule.providePartySelectInteractor(proxyFactory, partySelectInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartySelectInteractor m22get() {
        return providePartySelectInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (PartySelectInteractorImpl) this.partySelectInteractorProvider.get());
    }
}
