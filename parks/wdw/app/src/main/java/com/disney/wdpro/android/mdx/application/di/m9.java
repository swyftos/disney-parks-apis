package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ma.detail.services.environment.MADetailEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class m9 implements jm0.e<MADetailEnvironment> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final j9 module;

    private m9(j9 j9Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = j9Var;
        this.environmentProvider = jVar;
    }

    public static m9 a(j9 j9Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new m9(j9Var, jVar);
    }

    public static MADetailEnvironment c(j9 j9Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (MADetailEnvironment) jm0.i.e(j9Var.c(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADetailEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
