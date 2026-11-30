package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class s0 implements jm0.e<com.disney.wdpro.park.a> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.i> mdxStartUpEntitiesProvider;
    private final m0 module;

    private s0(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.i> jVar) {
        this.module = m0Var;
        this.mdxStartUpEntitiesProvider = jVar;
    }

    public static s0 a(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.i> jVar) {
        return new s0(m0Var, jVar);
    }

    public static com.disney.wdpro.park.a c(m0 m0Var, com.disney.wdpro.android.mdx.application.i iVar) {
        return (com.disney.wdpro.park.a) jm0.i.e(m0Var.j(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.a get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.i) this.mdxStartUpEntitiesProvider.get());
    }
}
