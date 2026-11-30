package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class r1 implements jm0.e<ol.a> {
    private final jm0.j<ol.b> implProvider;
    private final m0 module;

    private r1(m0 m0Var, jm0.j<ol.b> jVar) {
        this.module = m0Var;
        this.implProvider = jVar;
    }

    public static r1 a(m0 m0Var, jm0.j<ol.b> jVar) {
        return new r1(m0Var, jVar);
    }

    public static ol.a c(m0 m0Var, ol.b bVar) {
        return (ol.a) jm0.i.e(m0Var.I(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ol.a get() {
        return c(this.module, (ol.b) this.implProvider.get());
    }
}
