package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager;
import com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManagerImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideArrivalWindowManagerFactory implements tk0.e<ArrivalWindowManager> {
    private final tk0.j<ArrivalWindowManagerImpl> implProvider;
    private final OppDineModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private OppDineModule_ProvideArrivalWindowManagerFactory(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<ArrivalWindowManagerImpl> jVar2) {
        this.module = oppDineModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static OppDineModule_ProvideArrivalWindowManagerFactory create(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<ArrivalWindowManagerImpl> jVar2) {
        return new OppDineModule_ProvideArrivalWindowManagerFactory(oppDineModule, jVar, jVar2);
    }

    public static ArrivalWindowManager provideArrivalWindowManager(OppDineModule oppDineModule, ProxyFactory proxyFactory, ArrivalWindowManagerImpl arrivalWindowManagerImpl) {
        return (ArrivalWindowManager) tk0.i.e(oppDineModule.provideArrivalWindowManager(proxyFactory, arrivalWindowManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowManager m1254get() {
        return provideArrivalWindowManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ArrivalWindowManagerImpl) this.implProvider.get());
    }
}
