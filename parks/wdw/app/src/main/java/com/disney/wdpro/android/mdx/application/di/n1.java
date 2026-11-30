package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class n1 implements jm0.e<com.disney.wdpro.commons.i> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.d> configProvider;
    private final m0 module;

    private n1(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.d> jVar) {
        this.module = m0Var;
        this.configProvider = jVar;
    }

    public static n1 a(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.d> jVar) {
        return new n1(m0Var, jVar);
    }

    public static com.disney.wdpro.commons.i c(m0 m0Var, com.disney.wdpro.android.mdx.application.d dVar) {
        return (com.disney.wdpro.commons.i) jm0.i.e(m0Var.E(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.i get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.d) this.configProvider.get());
    }
}
