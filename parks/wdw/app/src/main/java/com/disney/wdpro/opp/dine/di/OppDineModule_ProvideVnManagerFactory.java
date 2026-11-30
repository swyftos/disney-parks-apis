package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.disney.wdpro.opp.dine.service.manager.VnManagerImpl;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineModule_ProvideVnManagerFactory implements jm0.e<VnManager> {
    private final jm0.j<VnManagerImpl> implProvider;
    private final OppDineModule module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private OppDineModule_ProvideVnManagerFactory(OppDineModule oppDineModule, jm0.j<ProxyFactory> jVar, jm0.j<VnManagerImpl> jVar2) {
        this.module = oppDineModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static OppDineModule_ProvideVnManagerFactory create(OppDineModule oppDineModule, jm0.j<ProxyFactory> jVar, jm0.j<VnManagerImpl> jVar2) {
        return new OppDineModule_ProvideVnManagerFactory(oppDineModule, jVar, jVar2);
    }

    public static VnManager provideVnManager(OppDineModule oppDineModule, ProxyFactory proxyFactory, VnManagerImpl vnManagerImpl) {
        return (VnManager) jm0.i.e(oppDineModule.provideVnManager(proxyFactory, vnManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VnManager m1273get() {
        return provideVnManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (VnManagerImpl) this.implProvider.get());
    }
}
