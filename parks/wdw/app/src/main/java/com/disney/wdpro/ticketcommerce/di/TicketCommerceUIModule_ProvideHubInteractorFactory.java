package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideHubInteractorFactory implements e<HubInteractor> {
    private final j<HubInteractorImpl> hubInteractorProvider;
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketCommerceUIModule_ProvideHubInteractorFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<HubInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.hubInteractorProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideHubInteractorFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<HubInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvideHubInteractorFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static HubInteractor provideHubInteractor(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, HubInteractorImpl hubInteractorImpl) {
        return (HubInteractor) i.e(ticketCommerceUIModule.provideHubInteractor(proxyFactory, hubInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HubInteractor m16get() {
        return provideHubInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (HubInteractorImpl) this.hubInteractorProvider.get());
    }
}
