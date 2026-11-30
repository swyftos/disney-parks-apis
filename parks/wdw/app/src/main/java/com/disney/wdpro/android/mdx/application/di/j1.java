package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class j1 implements jm0.e<com.disney.wdpro.park.c7> {
    private final jm0.j<com.disney.wdpro.android.mdx.business.h> mdxResortItemsProvider;
    private final m0 module;

    private j1(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.business.h> jVar) {
        this.module = m0Var;
        this.mdxResortItemsProvider = jVar;
    }

    public static j1 a(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.business.h> jVar) {
        return new j1(m0Var, jVar);
    }

    public static com.disney.wdpro.park.c7 c(m0 m0Var, com.disney.wdpro.android.mdx.business.h hVar) {
        return (com.disney.wdpro.park.c7) jm0.i.e(m0Var.A(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.c7 get() {
        return c(this.module, (com.disney.wdpro.android.mdx.business.h) this.mdxResortItemsProvider.get());
    }
}
