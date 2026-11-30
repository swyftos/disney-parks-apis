package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideChangeParkInteractorFactory implements e<ChangeParkInteractor> {
    private final j<ChangeParkInteractorImpl> changeParkInteractorProvider;
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketCommerceUIModule_ProvideChangeParkInteractorFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<ChangeParkInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.changeParkInteractorProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideChangeParkInteractorFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<ChangeParkInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvideChangeParkInteractorFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static ChangeParkInteractor provideChangeParkInteractor(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, ChangeParkInteractorImpl changeParkInteractorImpl) {
        return (ChangeParkInteractor) i.e(ticketCommerceUIModule.provideChangeParkInteractor(proxyFactory, changeParkInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChangeParkInteractor m4get() {
        return provideChangeParkInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ChangeParkInteractorImpl) this.changeParkInteractorProvider.get());
    }
}
