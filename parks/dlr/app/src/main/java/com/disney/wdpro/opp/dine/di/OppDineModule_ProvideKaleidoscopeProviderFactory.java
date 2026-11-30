package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.common.kaleidoscope.KaleidoscopeNetworkProvider;
import com.disney.wdpro.opp.dine.common.kaleidoscope.KaleidoscopeProvider;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideKaleidoscopeProviderFactory implements tk0.e<KaleidoscopeProvider> {
    private final tk0.j<KaleidoscopeNetworkProvider> implProvider;
    private final OppDineModule module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private OppDineModule_ProvideKaleidoscopeProviderFactory(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<KaleidoscopeNetworkProvider> jVar2) {
        this.module = oppDineModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static OppDineModule_ProvideKaleidoscopeProviderFactory create(OppDineModule oppDineModule, tk0.j<ProxyFactory> jVar, tk0.j<KaleidoscopeNetworkProvider> jVar2) {
        return new OppDineModule_ProvideKaleidoscopeProviderFactory(oppDineModule, jVar, jVar2);
    }

    public static KaleidoscopeProvider provideKaleidoscopeProvider(OppDineModule oppDineModule, ProxyFactory proxyFactory, KaleidoscopeNetworkProvider kaleidoscopeNetworkProvider) {
        return (KaleidoscopeProvider) tk0.i.e(oppDineModule.provideKaleidoscopeProvider(proxyFactory, kaleidoscopeNetworkProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KaleidoscopeProvider m1261get() {
        return provideKaleidoscopeProvider(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (KaleidoscopeNetworkProvider) this.implProvider.get());
    }
}
