package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: classes32.dex */
public final class j2 implements jm0.e<CardSource> {
    private final g2 module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.sources.s> sourceProvider;

    private j2(g2 g2Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.park.dashboard.sources.s> jVar2) {
        this.module = g2Var;
        this.proxyFactoryProvider = jVar;
        this.sourceProvider = jVar2;
    }

    public static j2 a(g2 g2Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.park.dashboard.sources.s> jVar2) {
        return new j2(g2Var, jVar, jVar2);
    }

    public static CardSource c(g2 g2Var, ProxyFactory proxyFactory, com.disney.wdpro.park.dashboard.sources.s sVar) {
        return (CardSource) jm0.i.e(g2Var.c(proxyFactory, sVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.park.dashboard.sources.s) this.sourceProvider.get());
    }
}
