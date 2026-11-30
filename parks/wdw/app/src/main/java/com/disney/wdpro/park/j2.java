package com.disney.wdpro.park;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes22.dex */
public final class j2 implements jm0.e<ym.a> {
    private final jm0.j<ym.b> deepLinkManagerProvider;
    private final n1 module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private j2(n1 n1Var, jm0.j<ProxyFactory> jVar, jm0.j<ym.b> jVar2) {
        this.module = n1Var;
        this.proxyFactoryProvider = jVar;
        this.deepLinkManagerProvider = jVar2;
    }

    public static j2 a(n1 n1Var, jm0.j<ProxyFactory> jVar, jm0.j<ym.b> jVar2) {
        return new j2(n1Var, jVar, jVar2);
    }

    public static ym.a c(n1 n1Var, ProxyFactory proxyFactory, ym.b bVar) {
        return (ym.a) jm0.i.e(n1Var.U(proxyFactory, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ym.a get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ym.b) this.deepLinkManagerProvider.get());
    }
}
