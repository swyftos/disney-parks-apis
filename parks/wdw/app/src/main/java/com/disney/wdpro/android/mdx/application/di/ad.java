package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class ad implements jm0.e<s60.l> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.g> mdxSessionProvider;
    private final xc module;

    private ad(xc xcVar, jm0.j<com.disney.wdpro.android.mdx.application.g> jVar) {
        this.module = xcVar;
        this.mdxSessionProvider = jVar;
    }

    public static ad a(xc xcVar, jm0.j<com.disney.wdpro.android.mdx.application.g> jVar) {
        return new ad(xcVar, jVar);
    }

    public static s60.l c(xc xcVar, com.disney.wdpro.android.mdx.application.g gVar) {
        return (s60.l) jm0.i.e(xcVar.c(gVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s60.l get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.g) this.mdxSessionProvider.get());
    }
}
