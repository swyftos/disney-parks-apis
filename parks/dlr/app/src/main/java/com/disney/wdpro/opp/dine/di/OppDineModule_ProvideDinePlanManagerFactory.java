package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManagerImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideDinePlanManagerFactory implements tk0.e<MobileOrderManager> {
    private final tk0.j<MobileOrderManagerImpl> implProvider;
    private final OppDineModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private OppDineModule_ProvideDinePlanManagerFactory(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<MobileOrderManagerImpl> jVar2) {
        this.module = oppDineModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static OppDineModule_ProvideDinePlanManagerFactory create(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<MobileOrderManagerImpl> jVar2) {
        return new OppDineModule_ProvideDinePlanManagerFactory(oppDineModule, jVar, jVar2);
    }

    public static MobileOrderManager provideDinePlanManager(OppDineModule oppDineModule, ProxyFactory proxyFactory, MobileOrderManagerImpl mobileOrderManagerImpl) {
        return (MobileOrderManager) tk0.i.e(oppDineModule.provideDinePlanManager(proxyFactory, mobileOrderManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderManager m1260get() {
        return provideDinePlanManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (MobileOrderManagerImpl) this.implProvider.get());
    }
}
