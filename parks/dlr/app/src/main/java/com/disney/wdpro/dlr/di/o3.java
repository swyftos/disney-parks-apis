package com.disney.wdpro.dlr.di;

import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class o3 implements tk0.e<VirtualQueueRepository> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final a1 module;

    private o3(a1 a1Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = a1Var;
        this.dbManagerProvider = jVar;
    }

    public static o3 a(a1 a1Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new o3(a1Var, jVar);
    }

    public static VirtualQueueRepository c(a1 a1Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (VirtualQueueRepository) tk0.i.e(a1Var.p0(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public VirtualQueueRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
