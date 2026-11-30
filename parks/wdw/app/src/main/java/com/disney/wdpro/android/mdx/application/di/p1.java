package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class p1 implements jm0.e<com.disney.wdpro.facilityui.fragments.finder.d> {
    private final m0 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.l> providerProvider;

    private p1(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.l> jVar) {
        this.module = m0Var;
        this.providerProvider = jVar;
    }

    public static p1 a(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.l> jVar) {
        return new p1(m0Var, jVar);
    }

    public static com.disney.wdpro.facilityui.fragments.finder.d c(m0 m0Var, com.disney.wdpro.android.mdx.application.l lVar) {
        return (com.disney.wdpro.facilityui.fragments.finder.d) jm0.i.e(m0Var.G(lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.finder.d get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.l) this.providerProvider.get());
    }
}
