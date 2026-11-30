package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class n8 implements tk0.e<MyPlansRepository> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final tk0.j<DLREnvironment> environmentProvider;
    private final h8 module;

    private n8(h8 h8Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar, tk0.j<DLREnvironment> jVar2) {
        this.module = h8Var;
        this.dbManagerProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static n8 a(h8 h8Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar, tk0.j<DLREnvironment> jVar2) {
        return new n8(h8Var, jVar, jVar2);
    }

    public static MyPlansRepository c(h8 h8Var, com.disney.wdpro.dash.couchbase.m mVar, DLREnvironment dLREnvironment) {
        return (MyPlansRepository) tk0.i.e(h8Var.f(mVar, dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MyPlansRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get(), (DLREnvironment) this.environmentProvider.get());
    }
}
