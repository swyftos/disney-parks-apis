package com.disney.wdpro.eservices_ui.dine_plans.component;

import com.disney.wdpro.eservices_ui.dine_plans.data.service.DinePlansApiClient;
import com.disney.wdpro.eservices_ui.dine_plans.data.service.DinePlansApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortDinePlansModule_ProvideDinePlansApiClientFactory implements e<DinePlansApiClient> {
    private final j<DinePlansApiClientImpl> dinePlansApiClientProvider;
    private final ResortDinePlansModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortDinePlansModule_ProvideDinePlansApiClientFactory(ResortDinePlansModule resortDinePlansModule, j<ProxyFactory> jVar, j<DinePlansApiClientImpl> jVar2) {
        this.module = resortDinePlansModule;
        this.proxyFactoryProvider = jVar;
        this.dinePlansApiClientProvider = jVar2;
    }

    public static ResortDinePlansModule_ProvideDinePlansApiClientFactory create(ResortDinePlansModule resortDinePlansModule, j<ProxyFactory> jVar, j<DinePlansApiClientImpl> jVar2) {
        return new ResortDinePlansModule_ProvideDinePlansApiClientFactory(resortDinePlansModule, jVar, jVar2);
    }

    public static DinePlansApiClient provideDinePlansApiClient(ResortDinePlansModule resortDinePlansModule, ProxyFactory proxyFactory, DinePlansApiClientImpl dinePlansApiClientImpl) {
        return (DinePlansApiClient) i.e(resortDinePlansModule.provideDinePlansApiClient(proxyFactory, dinePlansApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlansApiClient m0get() {
        return provideDinePlansApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (DinePlansApiClientImpl) this.dinePlansApiClientProvider.get());
    }
}
