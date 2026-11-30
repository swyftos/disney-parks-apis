package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class m1 implements jm0.e<com.disney.wdpro.m> {
    private final m0 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.n> wdwNavigationEntriesProvider;

    private m1(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.n> jVar) {
        this.module = m0Var;
        this.wdwNavigationEntriesProvider = jVar;
    }

    public static m1 a(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.n> jVar) {
        return new m1(m0Var, jVar);
    }

    public static com.disney.wdpro.m c(m0 m0Var, com.disney.wdpro.android.mdx.application.n nVar) {
        return (com.disney.wdpro.m) jm0.i.e(m0Var.D(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.m get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.n) this.wdwNavigationEntriesProvider.get());
    }
}
