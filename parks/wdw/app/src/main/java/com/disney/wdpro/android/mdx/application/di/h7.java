package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.magicble.settings.MbleSecretConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class h7 implements jm0.e<MbleSecretConfig> {
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final b7 module;

    private h7(b7 b7Var, jm0.j<c5> jVar) {
        this.module = b7Var;
        this.mdxSecretConfigProvider = jVar;
    }

    public static h7 a(b7 b7Var, jm0.j<c5> jVar) {
        return new h7(b7Var, jVar);
    }

    public static MbleSecretConfig c(b7 b7Var, c5 c5Var) {
        return (MbleSecretConfig) jm0.i.e(b7Var.f(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MbleSecretConfig get() {
        return c(this.module, (c5) this.mdxSecretConfigProvider.get());
    }
}
