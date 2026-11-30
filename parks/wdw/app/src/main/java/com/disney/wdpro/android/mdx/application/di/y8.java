package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.mmdp.data.common.MmdpSecretConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class y8 implements jm0.e<MmdpSecretConfig> {
    private final w8 module;
    private final jm0.j<c5> secretConfigProvider;

    private y8(w8 w8Var, jm0.j<c5> jVar) {
        this.module = w8Var;
        this.secretConfigProvider = jVar;
    }

    public static y8 a(w8 w8Var, jm0.j<c5> jVar) {
        return new y8(w8Var, jVar);
    }

    public static MmdpSecretConfig c(w8 w8Var, c5 c5Var) {
        return (MmdpSecretConfig) jm0.i.e(w8Var.b(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MmdpSecretConfig get() {
        return c(this.module, (c5) this.secretConfigProvider.get());
    }
}
