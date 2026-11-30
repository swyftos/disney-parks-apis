package com.disney.wdpro.facilityui;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class f implements tk0.e<com.disney.wdpro.facilityui.manager.a> {
    private final tk0.j<com.disney.wdpro.facilityui.manager.e> annualPassBlockoutManagerProvider;
    private final d module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private f(d dVar, tk0.j<ProxyFactory> jVar, tk0.j<com.disney.wdpro.facilityui.manager.e> jVar2) {
        this.module = dVar;
        this.proxyFactoryProvider = jVar;
        this.annualPassBlockoutManagerProvider = jVar2;
    }

    public static f a(d dVar, tk0.j<ProxyFactory> jVar, tk0.j<com.disney.wdpro.facilityui.manager.e> jVar2) {
        return new f(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.manager.a c(d dVar, ProxyFactory proxyFactory, com.disney.wdpro.facilityui.manager.e eVar) {
        return (com.disney.wdpro.facilityui.manager.a) tk0.i.e(dVar.c(proxyFactory, eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.manager.a get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.facilityui.manager.e) this.annualPassBlockoutManagerProvider.get());
    }
}
