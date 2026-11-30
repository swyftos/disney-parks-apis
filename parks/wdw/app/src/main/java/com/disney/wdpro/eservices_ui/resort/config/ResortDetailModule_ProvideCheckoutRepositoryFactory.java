package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepository;
import com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepositoryImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideCheckoutRepositoryFactory implements e<CheckoutRepository> {
    private final j<CheckoutRepositoryImpl> checkoutRepositoryImplProvider;
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortDetailModule_ProvideCheckoutRepositoryFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<CheckoutRepositoryImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.checkoutRepositoryImplProvider = jVar2;
    }

    public static ResortDetailModule_ProvideCheckoutRepositoryFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<CheckoutRepositoryImpl> jVar2) {
        return new ResortDetailModule_ProvideCheckoutRepositoryFactory(resortDetailModule, jVar, jVar2);
    }

    public static CheckoutRepository provideCheckoutRepository(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, CheckoutRepositoryImpl checkoutRepositoryImpl) {
        return (CheckoutRepository) i.e(resortDetailModule.provideCheckoutRepository(proxyFactory, checkoutRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutRepository m282get() {
        return provideCheckoutRepository(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CheckoutRepositoryImpl) this.checkoutRepositoryImplProvider.get());
    }
}
