package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class h4 implements jm0.e<oo.c> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final k3 module;

    private h4(k3 k3Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = k3Var;
        this.finderDBProvider = jVar;
    }

    public static h4 a(k3 k3Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new h4(k3Var, jVar);
    }

    public static oo.c c(k3 k3Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (oo.c) jm0.i.e(k3Var.A(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.c get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
