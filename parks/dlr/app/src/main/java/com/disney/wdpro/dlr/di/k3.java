package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class k3 implements tk0.e<com.disney.wdpro.facilityui.maps.r> {
    private final tk0.j<DLRConfig> configProvider;
    private final a1 module;

    private k3(a1 a1Var, tk0.j<DLRConfig> jVar) {
        this.module = a1Var;
        this.configProvider = jVar;
    }

    public static k3 a(a1 a1Var, tk0.j<DLRConfig> jVar) {
        return new k3(a1Var, jVar);
    }

    public static com.disney.wdpro.facilityui.maps.r c(a1 a1Var, DLRConfig dLRConfig) {
        return (com.disney.wdpro.facilityui.maps.r) tk0.i.e(a1Var.l0(dLRConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.maps.r get() {
        return c(this.module, (DLRConfig) this.configProvider.get());
    }
}
