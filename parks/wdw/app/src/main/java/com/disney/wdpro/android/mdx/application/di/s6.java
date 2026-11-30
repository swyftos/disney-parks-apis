package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class s6 implements jm0.e<UniversalCheckoutEnvironment> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final f5 module;

    private s6(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.environmentProvider = jVar;
    }

    public static s6 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new s6(f5Var, jVar);
    }

    public static UniversalCheckoutEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (UniversalCheckoutEnvironment) jm0.i.e(f5Var.N(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UniversalCheckoutEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
