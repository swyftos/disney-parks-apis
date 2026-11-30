package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class c0 implements tk0.e<androidx.lifecycle.r1> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final d module;

    private c0(d dVar, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = dVar;
        this.finderDBProvider = jVar;
    }

    public static c0 a(d dVar, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new c0(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return (androidx.lifecycle.r1) tk0.i.e(dVar.z(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
