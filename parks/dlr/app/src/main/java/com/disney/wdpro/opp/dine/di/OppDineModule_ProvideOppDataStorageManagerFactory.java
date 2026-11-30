package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManagerImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideOppDataStorageManagerFactory implements tk0.e<OppDataStorageManager> {
    private final tk0.j<OppDataStorageManagerImpl> implProvider;
    private final OppDineModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private OppDineModule_ProvideOppDataStorageManagerFactory(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<OppDataStorageManagerImpl> jVar2) {
        this.module = oppDineModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static OppDineModule_ProvideOppDataStorageManagerFactory create(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<OppDataStorageManagerImpl> jVar2) {
        return new OppDineModule_ProvideOppDataStorageManagerFactory(oppDineModule, jVar, jVar2);
    }

    public static OppDataStorageManager provideOppDataStorageManager(OppDineModule oppDineModule, ProxyFactory proxyFactory, OppDataStorageManagerImpl oppDataStorageManagerImpl) {
        return (OppDataStorageManager) tk0.i.e(oppDineModule.provideOppDataStorageManager(proxyFactory, oppDataStorageManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppDataStorageManager m1263get() {
        return provideOppDataStorageManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (OppDataStorageManagerImpl) this.implProvider.get());
    }
}
