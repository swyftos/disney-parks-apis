package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideCommerceCheckoutDataManagerFactory implements e<CommerceCheckoutDataManager> {
    private final j<CommerceCheckoutDataManagerImpl> commerceCheckoutDataManagerProvider;
    private final CheckoutActivityModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private CheckoutActivityModule_ProvideCommerceCheckoutDataManagerFactory(CheckoutActivityModule checkoutActivityModule, j<ProxyFactory> jVar, j<CommerceCheckoutDataManagerImpl> jVar2) {
        this.module = checkoutActivityModule;
        this.proxyFactoryProvider = jVar;
        this.commerceCheckoutDataManagerProvider = jVar2;
    }

    public static CheckoutActivityModule_ProvideCommerceCheckoutDataManagerFactory create(CheckoutActivityModule checkoutActivityModule, j<ProxyFactory> jVar, j<CommerceCheckoutDataManagerImpl> jVar2) {
        return new CheckoutActivityModule_ProvideCommerceCheckoutDataManagerFactory(checkoutActivityModule, jVar, jVar2);
    }

    public static CommerceCheckoutDataManager provideCommerceCheckoutDataManager(CheckoutActivityModule checkoutActivityModule, ProxyFactory proxyFactory, CommerceCheckoutDataManagerImpl commerceCheckoutDataManagerImpl) {
        return (CommerceCheckoutDataManager) i.e(checkoutActivityModule.provideCommerceCheckoutDataManager(proxyFactory, commerceCheckoutDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceCheckoutDataManager m11get() {
        return provideCommerceCheckoutDataManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CommerceCheckoutDataManagerImpl) this.commerceCheckoutDataManagerProvider.get());
    }
}
