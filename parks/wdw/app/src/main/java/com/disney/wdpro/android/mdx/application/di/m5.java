package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class m5 implements jm0.e<CommerceHybridEnvironment> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final f5 module;

    private m5(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.environmentProvider = jVar;
    }

    public static m5 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new m5(f5Var, jVar);
    }

    public static CommerceHybridEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (CommerceHybridEnvironment) jm0.i.e(f5Var.h(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CommerceHybridEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
