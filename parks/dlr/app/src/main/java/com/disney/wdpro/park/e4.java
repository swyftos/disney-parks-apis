package com.disney.wdpro.park;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class e4 implements tk0.e<com.disney.wdpro.facilityui.manager.n> {
    private final tk0.j<com.disney.wdpro.facilityui.manager.e0> cbFacilityUIManagerProvider;
    private final tk0.j<ProxyFactory> factoryProvider;
    private final n1 module;

    private e4(n1 n1Var, tk0.j<ProxyFactory> jVar, tk0.j<com.disney.wdpro.facilityui.manager.e0> jVar2) {
        this.module = n1Var;
        this.factoryProvider = jVar;
        this.cbFacilityUIManagerProvider = jVar2;
    }

    public static e4 a(n1 n1Var, tk0.j<ProxyFactory> jVar, tk0.j<com.disney.wdpro.facilityui.manager.e0> jVar2) {
        return new e4(n1Var, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.manager.n c(n1 n1Var, ProxyFactory proxyFactory, com.disney.wdpro.facilityui.manager.e0 e0Var) {
        return (com.disney.wdpro.facilityui.manager.n) tk0.i.e(n1Var.P0(proxyFactory, e0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.manager.n get() {
        return c(this.module, (ProxyFactory) this.factoryProvider.get(), (com.disney.wdpro.facilityui.manager.e0) this.cbFacilityUIManagerProvider.get());
    }
}
