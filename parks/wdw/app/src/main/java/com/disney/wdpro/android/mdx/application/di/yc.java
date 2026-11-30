package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class yc implements jm0.e<s60.k> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.d> configProvider;
    private final xc module;

    private yc(xc xcVar, jm0.j<com.disney.wdpro.android.mdx.application.d> jVar) {
        this.module = xcVar;
        this.configProvider = jVar;
    }

    public static yc a(xc xcVar, jm0.j<com.disney.wdpro.android.mdx.application.d> jVar) {
        return new yc(xcVar, jVar);
    }

    public static s60.k c(xc xcVar, com.disney.wdpro.android.mdx.application.d dVar) {
        return (s60.k) jm0.i.e(xcVar.a(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s60.k get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.d) this.configProvider.get());
    }
}
