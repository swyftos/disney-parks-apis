package com.disney.wdpro.dlr.di;

import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class m2 implements tk0.e<ScanAndGoRepository> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final a1 module;

    private m2(a1 a1Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = a1Var;
        this.dbManagerProvider = jVar;
    }

    public static m2 a(a1 a1Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new m2(a1Var, jVar);
    }

    public static ScanAndGoRepository c(a1 a1Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (ScanAndGoRepository) tk0.i.e(a1Var.N(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScanAndGoRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
