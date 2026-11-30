package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.opp.dine.settings.MooSecretConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class y5 implements jm0.e<MooSecretConfig> {
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final f5 module;

    private y5(f5 f5Var, jm0.j<c5> jVar) {
        this.module = f5Var;
        this.mdxSecretConfigProvider = jVar;
    }

    public static y5 a(f5 f5Var, jm0.j<c5> jVar) {
        return new y5(f5Var, jVar);
    }

    public static MooSecretConfig c(f5 f5Var, c5 c5Var) {
        return (MooSecretConfig) jm0.i.e(f5Var.t(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MooSecretConfig get() {
        return c(this.module, (c5) this.mdxSecretConfigProvider.get());
    }
}
