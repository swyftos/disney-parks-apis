package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsInteractorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceUIModule_ProvideSpecialEventsInteractorFactory implements e<SpecialEventsInteractor> {
    private final SpecialEventCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<SpecialEventsInteractorImpl> specialEventsInteractorProvider;

    private SpecialEventCommerceUIModule_ProvideSpecialEventsInteractorFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<ProxyFactory> jVar, j<SpecialEventsInteractorImpl> jVar2) {
        this.module = specialEventCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.specialEventsInteractorProvider = jVar2;
    }

    public static SpecialEventCommerceUIModule_ProvideSpecialEventsInteractorFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<ProxyFactory> jVar, j<SpecialEventsInteractorImpl> jVar2) {
        return new SpecialEventCommerceUIModule_ProvideSpecialEventsInteractorFactory(specialEventCommerceUIModule, jVar, jVar2);
    }

    public static SpecialEventsInteractor provideSpecialEventsInteractor(SpecialEventCommerceUIModule specialEventCommerceUIModule, ProxyFactory proxyFactory, SpecialEventsInteractorImpl specialEventsInteractorImpl) {
        return (SpecialEventsInteractor) i.e(specialEventCommerceUIModule.provideSpecialEventsInteractor(proxyFactory, specialEventsInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventsInteractor m14get() {
        return provideSpecialEventsInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (SpecialEventsInteractorImpl) this.specialEventsInteractorProvider.get());
    }
}
