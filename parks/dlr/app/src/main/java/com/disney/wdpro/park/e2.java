package com.disney.wdpro.park;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.dashboard.CardSource;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class e2 implements tk0.e<com.disney.wdpro.park.dashboard.k> {
    private final tk0.j<Set<CardSource>> cardSourcesProvider;
    private final tk0.j<com.disney.wdpro.park.dashboard.h> diskCacheProvider;
    private final n1 module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private e2(n1 n1Var, tk0.j<Set<CardSource>> jVar, tk0.j<com.disney.wdpro.park.dashboard.h> jVar2, tk0.j<ProxyFactory> jVar3) {
        this.module = n1Var;
        this.cardSourcesProvider = jVar;
        this.diskCacheProvider = jVar2;
        this.proxyFactoryProvider = jVar3;
    }

    public static e2 a(n1 n1Var, tk0.j<Set<CardSource>> jVar, tk0.j<com.disney.wdpro.park.dashboard.h> jVar2, tk0.j<ProxyFactory> jVar3) {
        return new e2(n1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.park.dashboard.k c(n1 n1Var, Set<CardSource> set, com.disney.wdpro.park.dashboard.h hVar, ProxyFactory proxyFactory) {
        return (com.disney.wdpro.park.dashboard.k) tk0.i.e(n1Var.P(set, hVar, proxyFactory));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.k get() {
        return c(this.module, (Set) this.cardSourcesProvider.get(), (com.disney.wdpro.park.dashboard.h) this.diskCacheProvider.get(), (ProxyFactory) this.proxyFactoryProvider.get());
    }
}
