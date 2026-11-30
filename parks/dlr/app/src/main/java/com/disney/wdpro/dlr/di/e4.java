package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class e4 implements tk0.e<CommerceHybridSecretConfig> {
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final a4 module;

    private e4(a4 a4Var, tk0.j<DLRSecretConfig> jVar) {
        this.module = a4Var;
        this.dlrSecretConfigProvider = jVar;
    }

    public static e4 a(a4 a4Var, tk0.j<DLRSecretConfig> jVar) {
        return new e4(a4Var, jVar);
    }

    public static CommerceHybridSecretConfig c(a4 a4Var, DLRSecretConfig dLRSecretConfig) {
        return (CommerceHybridSecretConfig) tk0.i.e(a4Var.e(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CommerceHybridSecretConfig get() {
        return c(this.module, (DLRSecretConfig) this.dlrSecretConfigProvider.get());
    }
}
