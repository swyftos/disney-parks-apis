package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class UniversalCheckoutModule_ProvideUniversalCheckoutDataManagerFactory implements e<UniversalCheckoutDataManager> {
    private final UniversalCheckoutModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<UniversalCheckoutDataManagerImpl> universalCheckoutDataManagerProvider;

    private UniversalCheckoutModule_ProvideUniversalCheckoutDataManagerFactory(UniversalCheckoutModule universalCheckoutModule, j<ProxyFactory> jVar, j<UniversalCheckoutDataManagerImpl> jVar2) {
        this.module = universalCheckoutModule;
        this.proxyFactoryProvider = jVar;
        this.universalCheckoutDataManagerProvider = jVar2;
    }

    public static UniversalCheckoutModule_ProvideUniversalCheckoutDataManagerFactory create(UniversalCheckoutModule universalCheckoutModule, j<ProxyFactory> jVar, j<UniversalCheckoutDataManagerImpl> jVar2) {
        return new UniversalCheckoutModule_ProvideUniversalCheckoutDataManagerFactory(universalCheckoutModule, jVar, jVar2);
    }

    public static UniversalCheckoutDataManager provideUniversalCheckoutDataManager(UniversalCheckoutModule universalCheckoutModule, ProxyFactory proxyFactory, UniversalCheckoutDataManagerImpl universalCheckoutDataManagerImpl) {
        return (UniversalCheckoutDataManager) i.e(universalCheckoutModule.provideUniversalCheckoutDataManager(proxyFactory, universalCheckoutDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UniversalCheckoutDataManager m44get() {
        return provideUniversalCheckoutDataManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (UniversalCheckoutDataManagerImpl) this.universalCheckoutDataManagerProvider.get());
    }
}
