package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.disney.wdpro.opp.dine.service.manager.VnManagerImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideVnManagerFactory implements tk0.e<VnManager> {
    private final tk0.j<VnManagerImpl> implProvider;
    private final OppDineModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private OppDineModule_ProvideVnManagerFactory(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<VnManagerImpl> jVar2) {
        this.module = oppDineModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static OppDineModule_ProvideVnManagerFactory create(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<VnManagerImpl> jVar2) {
        return new OppDineModule_ProvideVnManagerFactory(oppDineModule, jVar, jVar2);
    }

    public static VnManager provideVnManager(OppDineModule oppDineModule, ProxyFactory proxyFactory, VnManagerImpl vnManagerImpl) {
        return (VnManager) tk0.i.e(oppDineModule.provideVnManager(proxyFactory, vnManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VnManager m1273get() {
        return provideVnManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (VnManagerImpl) this.implProvider.get());
    }
}
