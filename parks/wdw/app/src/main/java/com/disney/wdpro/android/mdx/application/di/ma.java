package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.virtualqueue.core.settings.VQSecretConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class ma implements jm0.e<VQSecretConfig> {
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final la module;

    private ma(la laVar, jm0.j<c5> jVar) {
        this.module = laVar;
        this.mdxSecretConfigProvider = jVar;
    }

    public static ma a(la laVar, jm0.j<c5> jVar) {
        return new ma(laVar, jVar);
    }

    public static VQSecretConfig c(la laVar, c5 c5Var) {
        return (VQSecretConfig) jm0.i.e(laVar.a(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public VQSecretConfig get() {
        return c(this.module, (c5) this.mdxSecretConfigProvider.get());
    }
}
