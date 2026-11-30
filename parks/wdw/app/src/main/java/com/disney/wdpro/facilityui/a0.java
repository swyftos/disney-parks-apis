package com.disney.wdpro.facilityui;

import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements jm0.e<com.disney.wdpro.facilityui.manager.p0> {
    private final d module;
    private final jm0.j<com.disney.wdpro.facilityui.manager.a1> parkHoursManagerProvider;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private a0(d dVar, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.facilityui.manager.a1> jVar2) {
        this.module = dVar;
        this.proxyFactoryProvider = jVar;
        this.parkHoursManagerProvider = jVar2;
    }

    public static a0 a(d dVar, jm0.j<ProxyFactory> jVar, jm0.j<com.disney.wdpro.facilityui.manager.a1> jVar2) {
        return new a0(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.facilityui.manager.p0 c(d dVar, ProxyFactory proxyFactory, com.disney.wdpro.facilityui.manager.a1 a1Var) {
        return (com.disney.wdpro.facilityui.manager.p0) jm0.i.e(dVar.x(proxyFactory, a1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.manager.p0 get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (com.disney.wdpro.facilityui.manager.a1) this.parkHoursManagerProvider.get());
    }
}
