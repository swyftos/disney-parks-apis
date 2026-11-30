package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceUIModule_ProvideConfigurationInteractorFactory implements e<SpecialEventsConfigurationInteractor> {
    private final j<SpecialEventsConfigurationInteractorImpl> configurationInteractorProvider;
    private final SpecialEventCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private SpecialEventCommerceUIModule_ProvideConfigurationInteractorFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<ProxyFactory> jVar, j<SpecialEventsConfigurationInteractorImpl> jVar2) {
        this.module = specialEventCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.configurationInteractorProvider = jVar2;
    }

    public static SpecialEventCommerceUIModule_ProvideConfigurationInteractorFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<ProxyFactory> jVar, j<SpecialEventsConfigurationInteractorImpl> jVar2) {
        return new SpecialEventCommerceUIModule_ProvideConfigurationInteractorFactory(specialEventCommerceUIModule, jVar, jVar2);
    }

    public static SpecialEventsConfigurationInteractor provideConfigurationInteractor(SpecialEventCommerceUIModule specialEventCommerceUIModule, ProxyFactory proxyFactory, SpecialEventsConfigurationInteractorImpl specialEventsConfigurationInteractorImpl) {
        return (SpecialEventsConfigurationInteractor) i.e(specialEventCommerceUIModule.provideConfigurationInteractor(proxyFactory, specialEventsConfigurationInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventsConfigurationInteractor m6get() {
        return provideConfigurationInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (SpecialEventsConfigurationInteractorImpl) this.configurationInteractorProvider.get());
    }
}
