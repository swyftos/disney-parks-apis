package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class b0 implements jm0.e<UnifiedCheckoutSecretConfig> {
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final w module;

    private b0(w wVar, jm0.j<c5> jVar) {
        this.module = wVar;
        this.mdxSecretConfigProvider = jVar;
    }

    public static b0 a(w wVar, jm0.j<c5> jVar) {
        return new b0(wVar, jVar);
    }

    public static UnifiedCheckoutSecretConfig c(w wVar, c5 c5Var) {
        return (UnifiedCheckoutSecretConfig) jm0.i.e(wVar.e(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnifiedCheckoutSecretConfig get() {
        return c(this.module, (c5) this.mdxSecretConfigProvider.get());
    }
}
