package com.disney.wdpro.facilityui;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 implements jm0.e<com.disney.wdpro.facilityui.manager.j0> {
    private final d module;
    private final jm0.j<com.disney.wdpro.facilityui.manager.l0> nextBusManagerProvider;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private r0(d dVar, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.facilityui.manager.l0> jVar2) {
        this.module = dVar;
        this.proxyFactoryProvider = jVar;
        this.nextBusManagerProvider = jVar2;
    }

    public static r0 a(d dVar, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.facilityui.manager.l0> jVar2) {
        return new r0(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.manager.j0 c(d dVar, ProxyFactory proxyFactory, com.disney.wdpro.facilityui.manager.l0 l0Var) {
        return (com.disney.wdpro.facilityui.manager.j0) jm0.i.e(dVar.O(proxyFactory, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.manager.j0 get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.facilityui.manager.l0) this.nextBusManagerProvider.get());
    }
}
