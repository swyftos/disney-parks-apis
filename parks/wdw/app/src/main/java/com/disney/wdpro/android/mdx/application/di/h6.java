package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class h6 implements jm0.e<p50.d> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final f5 module;

    private h6(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.environmentProvider = jVar;
    }

    public static h6 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new h6(f5Var, jVar);
    }

    public static p50.d c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (p50.d) jm0.i.e(f5Var.C(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p50.d get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
