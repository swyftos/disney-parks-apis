package com.disney.wdpro.facilityui;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class a0 implements tk0.e<com.disney.wdpro.facilityui.manager.j0> {
    private final d module;
    private final tk0.j<com.disney.wdpro.facilityui.manager.u0> parkHoursManagerProvider;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private a0(d dVar, tk0.j<ProxyFactory> jVar, tk0.j<com.disney.wdpro.facilityui.manager.u0> jVar2) {
        this.module = dVar;
        this.proxyFactoryProvider = jVar;
        this.parkHoursManagerProvider = jVar2;
    }

    public static a0 a(d dVar, tk0.j<ProxyFactory> jVar, tk0.j<com.disney.wdpro.facilityui.manager.u0> jVar2) {
        return new a0(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.manager.j0 c(d dVar, ProxyFactory proxyFactory, com.disney.wdpro.facilityui.manager.u0 u0Var) {
        return (com.disney.wdpro.facilityui.manager.j0) tk0.i.e(dVar.x(proxyFactory, u0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.manager.j0 get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.facilityui.manager.u0) this.parkHoursManagerProvider.get());
    }
}
