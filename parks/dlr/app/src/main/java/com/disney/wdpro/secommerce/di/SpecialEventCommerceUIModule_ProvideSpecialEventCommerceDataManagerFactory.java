package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceUIModule_ProvideSpecialEventCommerceDataManagerFactory implements e<SpecialEventCommerceDataManager> {
    private final SpecialEventCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<SpecialEventCommerceDataManagerImpl> specialEventCommerceDataManagerProvider;

    private SpecialEventCommerceUIModule_ProvideSpecialEventCommerceDataManagerFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<ProxyFactory> jVar, j<SpecialEventCommerceDataManagerImpl> jVar2) {
        this.module = specialEventCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.specialEventCommerceDataManagerProvider = jVar2;
    }

    public static SpecialEventCommerceUIModule_ProvideSpecialEventCommerceDataManagerFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<ProxyFactory> jVar, j<SpecialEventCommerceDataManagerImpl> jVar2) {
        return new SpecialEventCommerceUIModule_ProvideSpecialEventCommerceDataManagerFactory(specialEventCommerceUIModule, jVar, jVar2);
    }

    public static SpecialEventCommerceDataManager provideSpecialEventCommerceDataManager(SpecialEventCommerceUIModule specialEventCommerceUIModule, ProxyFactory proxyFactory, SpecialEventCommerceDataManagerImpl specialEventCommerceDataManagerImpl) {
        return (SpecialEventCommerceDataManager) i.e(specialEventCommerceUIModule.provideSpecialEventCommerceDataManager(proxyFactory, specialEventCommerceDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventCommerceDataManager m10get() {
        return provideSpecialEventCommerceDataManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (SpecialEventCommerceDataManagerImpl) this.specialEventCommerceDataManagerProvider.get());
    }
}
