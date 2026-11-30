package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class r4 implements tk0.e<com.disney.wdpro.commons.settings.c> {
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final a4 module;

    private r4(a4 a4Var, tk0.j<DLRSecretConfig> jVar) {
        this.module = a4Var;
        this.dlrSecretConfigProvider = jVar;
    }

    public static r4 a(a4 a4Var, tk0.j<DLRSecretConfig> jVar) {
        return new r4(a4Var, jVar);
    }

    public static com.disney.wdpro.commons.settings.c c(a4 a4Var, DLRSecretConfig dLRSecretConfig) {
        return (com.disney.wdpro.commons.settings.c) tk0.i.e(a4Var.r(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.settings.c get() {
        return c(this.module, (DLRSecretConfig) this.dlrSecretConfigProvider.get());
    }
}
