package com.disney.wdpro.park;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class k2 implements tk0.e<fm.a> {
    private final tk0.j<fm.b> deepLinkManagerProvider;
    private final n1 module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private k2(n1 n1Var, tk0.j<ProxyFactory> jVar, tk0.j<fm.b> jVar2) {
        this.module = n1Var;
        this.proxyFactoryProvider = jVar;
        this.deepLinkManagerProvider = jVar2;
    }

    public static k2 a(n1 n1Var, tk0.j<ProxyFactory> jVar, tk0.j<fm.b> jVar2) {
        return new k2(n1Var, jVar, jVar2);
    }

    public static fm.a c(n1 n1Var, ProxyFactory proxyFactory, fm.b bVar) {
        return (fm.a) tk0.i.e(n1Var.V(proxyFactory, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public fm.a get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (fm.b) this.deepLinkManagerProvider.get());
    }
}
