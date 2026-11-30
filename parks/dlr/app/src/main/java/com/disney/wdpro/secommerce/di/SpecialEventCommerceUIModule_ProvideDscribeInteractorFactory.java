package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.secommerce.mvp.interactors.DscribeInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.DscribeInteractorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceUIModule_ProvideDscribeInteractorFactory implements e<DscribeInteractor> {
    private final j<DscribeInteractorImpl> dscribeInteractorProvider;
    private final SpecialEventCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private SpecialEventCommerceUIModule_ProvideDscribeInteractorFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<ProxyFactory> jVar, j<DscribeInteractorImpl> jVar2) {
        this.module = specialEventCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.dscribeInteractorProvider = jVar2;
    }

    public static SpecialEventCommerceUIModule_ProvideDscribeInteractorFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<ProxyFactory> jVar, j<DscribeInteractorImpl> jVar2) {
        return new SpecialEventCommerceUIModule_ProvideDscribeInteractorFactory(specialEventCommerceUIModule, jVar, jVar2);
    }

    public static DscribeInteractor provideDscribeInteractor(SpecialEventCommerceUIModule specialEventCommerceUIModule, ProxyFactory proxyFactory, DscribeInteractorImpl dscribeInteractorImpl) {
        return (DscribeInteractor) i.e(specialEventCommerceUIModule.provideDscribeInteractor(proxyFactory, dscribeInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DscribeInteractor m8get() {
        return provideDscribeInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DscribeInteractorImpl) this.dscribeInteractorProvider.get());
    }
}
