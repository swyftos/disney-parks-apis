package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.virtualqueue.core.settings.VQSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class e5 implements tk0.e<VQSecretConfig> {
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final d5 module;

    private e5(d5 d5Var, tk0.j<DLRSecretConfig> jVar) {
        this.module = d5Var;
        this.dlrSecretConfigProvider = jVar;
    }

    public static e5 a(d5 d5Var, tk0.j<DLRSecretConfig> jVar) {
        return new e5(d5Var, jVar);
    }

    public static VQSecretConfig c(d5 d5Var, DLRSecretConfig dLRSecretConfig) {
        return (VQSecretConfig) tk0.i.e(d5Var.a(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public VQSecretConfig get() {
        return c(this.module, (DLRSecretConfig) this.dlrSecretConfigProvider.get());
    }
}
