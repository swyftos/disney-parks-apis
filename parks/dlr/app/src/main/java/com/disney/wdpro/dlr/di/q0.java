package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class q0 implements tk0.e<qs.a> {
    private final tk0.j<DLRSecretConfig> mdxSecretSettingsProvider;
    private final n0 module;

    private q0(n0 n0Var, tk0.j<DLRSecretConfig> jVar) {
        this.module = n0Var;
        this.mdxSecretSettingsProvider = jVar;
    }

    public static q0 a(n0 n0Var, tk0.j<DLRSecretConfig> jVar) {
        return new q0(n0Var, jVar);
    }

    public static qs.a c(n0 n0Var, DLRSecretConfig dLRSecretConfig) {
        return (qs.a) tk0.i.e(n0Var.c(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qs.a get() {
        return c(this.module, (DLRSecretConfig) this.mdxSecretSettingsProvider.get());
    }
}
