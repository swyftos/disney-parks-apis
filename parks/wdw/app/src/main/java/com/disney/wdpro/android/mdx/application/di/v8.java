package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ma.das.services.environments.FdsEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class v8 implements jm0.e<FdsEnvironment> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final s8 module;

    private v8(s8 s8Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = s8Var;
        this.environmentProvider = jVar;
    }

    public static v8 a(s8 s8Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new v8(s8Var, jVar);
    }

    public static FdsEnvironment c(s8 s8Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (FdsEnvironment) jm0.i.e(s8Var.c(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FdsEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
