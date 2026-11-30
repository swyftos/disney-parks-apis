package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideConfigureTicketsInteractorFactory implements e<ConfigureTicketsInteractor> {
    private final j<ConfigureTicketsInteractorImpl> configureTicketsInteractorProvider;
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketCommerceUIModule_ProvideConfigureTicketsInteractorFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<ConfigureTicketsInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.configureTicketsInteractorProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideConfigureTicketsInteractorFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<ConfigureTicketsInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvideConfigureTicketsInteractorFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static ConfigureTicketsInteractor provideConfigureTicketsInteractor(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, ConfigureTicketsInteractorImpl configureTicketsInteractorImpl) {
        return (ConfigureTicketsInteractor) i.e(ticketCommerceUIModule.provideConfigureTicketsInteractor(proxyFactory, configureTicketsInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfigureTicketsInteractor m10get() {
        return provideConfigureTicketsInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ConfigureTicketsInteractorImpl) this.configureTicketsInteractorProvider.get());
    }
}
