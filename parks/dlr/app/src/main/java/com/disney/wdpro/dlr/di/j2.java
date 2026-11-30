package com.disney.wdpro.dlr.di;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class j2 implements tk0.e<com.disney.wdpro.park.j6> {
    private final tk0.j<ln.a> dlrParkReservationApiClientProvider;
    private final a1 module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private j2(a1 a1Var, tk0.j<ProxyFactory> jVar, tk0.j<ln.a> jVar2) {
        this.module = a1Var;
        this.proxyFactoryProvider = jVar;
        this.dlrParkReservationApiClientProvider = jVar2;
    }

    public static j2 a(a1 a1Var, tk0.j<ProxyFactory> jVar, tk0.j<ln.a> jVar2) {
        return new j2(a1Var, jVar, jVar2);
    }

    public static com.disney.wdpro.park.j6 c(a1 a1Var, ProxyFactory proxyFactory, ln.a aVar) {
        return (com.disney.wdpro.park.j6) tk0.i.e(a1Var.K(proxyFactory, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.j6 get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ln.a) this.dlrParkReservationApiClientProvider.get());
    }
}
