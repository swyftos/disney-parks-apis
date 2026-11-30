package com.disney.wdpro.eservices_ui.dine_plans.component;

import com.disney.wdpro.eservices_ui.dine_plans.data.repository.DinePlansRepository;
import com.disney.wdpro.eservices_ui.dine_plans.data.repository.DinePlansRepositoryImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortDinePlansModule_ProvideDinePlansUIManagerFactory implements e<DinePlansRepository> {
    private final j<DinePlansRepositoryImpl> dinePlansRepositoryProvider;
    private final ResortDinePlansModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortDinePlansModule_ProvideDinePlansUIManagerFactory(ResortDinePlansModule resortDinePlansModule, j<ProxyFactory> jVar, j<DinePlansRepositoryImpl> jVar2) {
        this.module = resortDinePlansModule;
        this.proxyFactoryProvider = jVar;
        this.dinePlansRepositoryProvider = jVar2;
    }

    public static ResortDinePlansModule_ProvideDinePlansUIManagerFactory create(ResortDinePlansModule resortDinePlansModule, j<ProxyFactory> jVar, j<DinePlansRepositoryImpl> jVar2) {
        return new ResortDinePlansModule_ProvideDinePlansUIManagerFactory(resortDinePlansModule, jVar, jVar2);
    }

    public static DinePlansRepository provideDinePlansUIManager(ResortDinePlansModule resortDinePlansModule, ProxyFactory proxyFactory, DinePlansRepositoryImpl dinePlansRepositoryImpl) {
        return (DinePlansRepository) i.e(resortDinePlansModule.provideDinePlansUIManager(proxyFactory, dinePlansRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlansRepository m1get() {
        return provideDinePlansUIManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DinePlansRepositoryImpl) this.dinePlansRepositoryProvider.get());
    }
}
