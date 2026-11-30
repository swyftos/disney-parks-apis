package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class u6 implements jm0.e<bm.b> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private u6(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static u6 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new u6(f5Var, jVar);
    }

    public static bm.b c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (bm.b) jm0.i.e(f5Var.P(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bm.b get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
