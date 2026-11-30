package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class n5 implements jm0.e<CommerceHybridSecretConfig> {
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final f5 module;

    private n5(f5 f5Var, jm0.j<c5> jVar) {
        this.module = f5Var;
        this.mdxSecretConfigProvider = jVar;
    }

    public static n5 a(f5 f5Var, jm0.j<c5> jVar) {
        return new n5(f5Var, jVar);
    }

    public static CommerceHybridSecretConfig c(f5 f5Var, c5 c5Var) {
        return (CommerceHybridSecretConfig) jm0.i.e(f5Var.i(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CommerceHybridSecretConfig get() {
        return c(this.module, (c5) this.mdxSecretConfigProvider.get());
    }
}
