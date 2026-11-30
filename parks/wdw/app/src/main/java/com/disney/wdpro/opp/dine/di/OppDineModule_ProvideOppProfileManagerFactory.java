package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManagerImpl;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineModule_ProvideOppProfileManagerFactory implements jm0.e<OppProfileManager> {
    private final jm0.j<OppProfileManagerImpl> implProvider;
    private final OppDineModule module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private OppDineModule_ProvideOppProfileManagerFactory(OppDineModule oppDineModule, jm0.j<ProxyFactory> jVar, jm0.j<OppProfileManagerImpl> jVar2) {
        this.module = oppDineModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static OppDineModule_ProvideOppProfileManagerFactory create(OppDineModule oppDineModule, jm0.j<ProxyFactory> jVar, jm0.j<OppProfileManagerImpl> jVar2) {
        return new OppDineModule_ProvideOppProfileManagerFactory(oppDineModule, jVar, jVar2);
    }

    public static OppProfileManager provideOppProfileManager(OppDineModule oppDineModule, ProxyFactory proxyFactory, OppProfileManagerImpl oppProfileManagerImpl) {
        return (OppProfileManager) jm0.i.e(oppDineModule.provideOppProfileManager(proxyFactory, oppProfileManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppProfileManager m1265get() {
        return provideOppProfileManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (OppProfileManagerImpl) this.implProvider.get());
    }
}
