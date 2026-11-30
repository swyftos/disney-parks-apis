package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class d2 implements tk0.e<com.disney.wdpro.commons.k> {
    private final tk0.j<DLRConfig> configProvider;
    private final a1 module;

    private d2(a1 a1Var, tk0.j<DLRConfig> jVar) {
        this.module = a1Var;
        this.configProvider = jVar;
    }

    public static d2 a(a1 a1Var, tk0.j<DLRConfig> jVar) {
        return new d2(a1Var, jVar);
    }

    public static com.disney.wdpro.commons.k c(a1 a1Var, DLRConfig dLRConfig) {
        return (com.disney.wdpro.commons.k) tk0.i.e(a1Var.E(dLRConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.k get() {
        return c(this.module, (DLRConfig) this.configProvider.get());
    }
}
