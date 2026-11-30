package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ImportantDetailsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ImportantDetailsInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideImportantDetailsInteractorFactory implements e<ImportantDetailsInteractor> {
    private final j<ImportantDetailsInteractorImpl> importantDetailsInteractorProvider;
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketCommerceUIModule_ProvideImportantDetailsInteractorFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<ImportantDetailsInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.importantDetailsInteractorProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideImportantDetailsInteractorFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<ImportantDetailsInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvideImportantDetailsInteractorFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static ImportantDetailsInteractor provideImportantDetailsInteractor(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, ImportantDetailsInteractorImpl importantDetailsInteractorImpl) {
        return (ImportantDetailsInteractor) i.e(ticketCommerceUIModule.provideImportantDetailsInteractor(proxyFactory, importantDetailsInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ImportantDetailsInteractor m17get() {
        return provideImportantDetailsInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ImportantDetailsInteractorImpl) this.importantDetailsInteractorProvider.get());
    }
}
