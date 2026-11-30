package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManagerImpl;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineModule_ProvideDinePlanManagerFactory implements jm0.e<MobileOrderManager> {
    private final jm0.j<MobileOrderManagerImpl> implProvider;
    private final OppDineModule module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private OppDineModule_ProvideDinePlanManagerFactory(OppDineModule oppDineModule, jm0.j<ProxyFactory> jVar, jm0.j<MobileOrderManagerImpl> jVar2) {
        this.module = oppDineModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static OppDineModule_ProvideDinePlanManagerFactory create(OppDineModule oppDineModule, jm0.j<ProxyFactory> jVar, jm0.j<MobileOrderManagerImpl> jVar2) {
        return new OppDineModule_ProvideDinePlanManagerFactory(oppDineModule, jVar, jVar2);
    }

    public static MobileOrderManager provideDinePlanManager(OppDineModule oppDineModule, ProxyFactory proxyFactory, MobileOrderManagerImpl mobileOrderManagerImpl) {
        return (MobileOrderManager) jm0.i.e(oppDineModule.provideDinePlanManager(proxyFactory, mobileOrderManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderManager m1260get() {
        return provideDinePlanManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MobileOrderManagerImpl) this.implProvider.get());
    }
}
