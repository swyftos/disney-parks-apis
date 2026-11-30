package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideChangeDatesInteractorFactory implements e<ChangeDatesInteractor> {
    private final j<ChangeDatesInteractorImpl> changeDatesInteractorProvider;
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketCommerceUIModule_ProvideChangeDatesInteractorFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<ChangeDatesInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.changeDatesInteractorProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideChangeDatesInteractorFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<ChangeDatesInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvideChangeDatesInteractorFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static ChangeDatesInteractor provideChangeDatesInteractor(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, ChangeDatesInteractorImpl changeDatesInteractorImpl) {
        return (ChangeDatesInteractor) i.e(ticketCommerceUIModule.provideChangeDatesInteractor(proxyFactory, changeDatesInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChangeDatesInteractor m2get() {
        return provideChangeDatesInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ChangeDatesInteractorImpl) this.changeDatesInteractorProvider.get());
    }
}
