package com.disney.wdpro.park;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes22.dex */
public final class d4 implements jm0.e<com.disney.wdpro.facilityui.manager.p> {
    private final jm0.j<com.disney.wdpro.facilityui.manager.g0> cbFacilityUIManagerProvider;
    private final jm0.j<ProxyFactory> factoryProvider;
    private final n1 module;

    private d4(n1 n1Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.facilityui.manager.g0> jVar2) {
        this.module = n1Var;
        this.factoryProvider = jVar;
        this.cbFacilityUIManagerProvider = jVar2;
    }

    public static d4 a(n1 n1Var, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.facilityui.manager.g0> jVar2) {
        return new d4(n1Var, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.manager.p c(n1 n1Var, ProxyFactory proxyFactory, com.disney.wdpro.facilityui.manager.g0 g0Var) {
        return (com.disney.wdpro.facilityui.manager.p) jm0.i.e(n1Var.O0(proxyFactory, g0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.manager.p get() {
        return c(this.module, (ProxyFactory) this.factoryProvider.get(), (com.disney.wdpro.facilityui.manager.g0) this.cbFacilityUIManagerProvider.get());
    }
}
