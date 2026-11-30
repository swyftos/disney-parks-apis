package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideChangeNumberOfDaysInteractorFactory implements e<ChangeNumberOfDaysInteractor> {
    private final j<ChangeNumberOfDaysInteractorImpl> changeNumberOfDaysInteractorProvider;
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketCommerceUIModule_ProvideChangeNumberOfDaysInteractorFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<ChangeNumberOfDaysInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.changeNumberOfDaysInteractorProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideChangeNumberOfDaysInteractorFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<ChangeNumberOfDaysInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvideChangeNumberOfDaysInteractorFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static ChangeNumberOfDaysInteractor provideChangeNumberOfDaysInteractor(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, ChangeNumberOfDaysInteractorImpl changeNumberOfDaysInteractorImpl) {
        return (ChangeNumberOfDaysInteractor) i.e(ticketCommerceUIModule.provideChangeNumberOfDaysInteractor(proxyFactory, changeNumberOfDaysInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChangeNumberOfDaysInteractor m3get() {
        return provideChangeNumberOfDaysInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ChangeNumberOfDaysInteractorImpl) this.changeNumberOfDaysInteractorProvider.get());
    }
}
