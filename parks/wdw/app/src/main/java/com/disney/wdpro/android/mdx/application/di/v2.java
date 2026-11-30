package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class v2 implements jm0.e<DineCheckInCopyRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> databaseProvider;
    private final t2 module;

    private v2(t2 t2Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = t2Var;
        this.databaseProvider = jVar;
    }

    public static v2 a(t2 t2Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new v2(t2Var, jVar);
    }

    public static DineCheckInCopyRepository c(t2 t2Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (DineCheckInCopyRepository) jm0.i.e(t2Var.b(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineCheckInCopyRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.databaseProvider.get());
    }
}
