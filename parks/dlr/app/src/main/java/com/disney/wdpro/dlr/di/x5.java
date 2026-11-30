package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyRepository;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class x5 implements tk0.e<DineCheckInCopyRepository> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> databaseProvider;
    private final v5 module;

    private x5(v5 v5Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = v5Var;
        this.databaseProvider = jVar;
    }

    public static x5 a(v5 v5Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new x5(v5Var, jVar);
    }

    public static DineCheckInCopyRepository c(v5 v5Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (DineCheckInCopyRepository) tk0.i.e(v5Var.b(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineCheckInCopyRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.databaseProvider.get());
    }
}
