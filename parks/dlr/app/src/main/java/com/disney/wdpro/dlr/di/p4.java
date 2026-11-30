package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class p4 implements tk0.e<com.disney.wdpro.park.settings.u> {
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final a4 module;

    private p4(a4 a4Var, tk0.j<DLRSecretConfig> jVar) {
        this.module = a4Var;
        this.dlrSecretConfigProvider = jVar;
    }

    public static p4 a(a4 a4Var, tk0.j<DLRSecretConfig> jVar) {
        return new p4(a4Var, jVar);
    }

    public static com.disney.wdpro.park.settings.u c(a4 a4Var, DLRSecretConfig dLRSecretConfig) {
        return (com.disney.wdpro.park.settings.u) tk0.i.e(a4Var.p(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.settings.u get() {
        return c(this.module, (DLRSecretConfig) this.dlrSecretConfigProvider.get());
    }
}
