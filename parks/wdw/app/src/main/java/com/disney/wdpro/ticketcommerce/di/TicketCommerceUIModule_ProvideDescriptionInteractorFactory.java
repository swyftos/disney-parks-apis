package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideDescriptionInteractorFactory implements e<DescriptionInteractor> {
    private final j<DescriptionInteractorImpl> descriptionInteractorProvider;
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketCommerceUIModule_ProvideDescriptionInteractorFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<DescriptionInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.descriptionInteractorProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideDescriptionInteractorFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<DescriptionInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvideDescriptionInteractorFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static DescriptionInteractor provideDescriptionInteractor(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, DescriptionInteractorImpl descriptionInteractorImpl) {
        return (DescriptionInteractor) i.e(ticketCommerceUIModule.provideDescriptionInteractor(proxyFactory, descriptionInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DescriptionInteractor m13get() {
        return provideDescriptionInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DescriptionInteractorImpl) this.descriptionInteractorProvider.get());
    }
}
