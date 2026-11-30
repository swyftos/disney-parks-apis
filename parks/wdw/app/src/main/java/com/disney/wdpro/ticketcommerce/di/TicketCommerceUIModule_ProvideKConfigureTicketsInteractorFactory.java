package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideKConfigureTicketsInteractorFactory implements e<KConfigureTicketsInteractor> {
    private final j<KConfigureTicketsInteractorImpl> kConfigureTicketsInteractorProvider;
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketCommerceUIModule_ProvideKConfigureTicketsInteractorFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<KConfigureTicketsInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.kConfigureTicketsInteractorProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideKConfigureTicketsInteractorFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<KConfigureTicketsInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvideKConfigureTicketsInteractorFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static KConfigureTicketsInteractor provideKConfigureTicketsInteractor(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, KConfigureTicketsInteractorImpl kConfigureTicketsInteractorImpl) {
        return (KConfigureTicketsInteractor) i.e(ticketCommerceUIModule.provideKConfigureTicketsInteractor(proxyFactory, kConfigureTicketsInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KConfigureTicketsInteractor m18get() {
        return provideKConfigureTicketsInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (KConfigureTicketsInteractorImpl) this.kConfigureTicketsInteractorProvider.get());
    }
}
