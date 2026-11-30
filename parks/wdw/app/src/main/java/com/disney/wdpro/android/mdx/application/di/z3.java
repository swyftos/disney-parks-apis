package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class z3 implements jm0.e<ScanAndGoRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final k3 module;

    private z3(k3 k3Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = k3Var;
        this.finderDBProvider = jVar;
    }

    public static z3 a(k3 k3Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new z3(k3Var, jVar);
    }

    public static ScanAndGoRepository c(k3 k3Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (ScanAndGoRepository) jm0.i.e(k3Var.s(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScanAndGoRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
