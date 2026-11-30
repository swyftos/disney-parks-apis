package com.disney.wdpro.dlr.di;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class v8 implements tk0.e<MobileOrderCopyRepository> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> databaseProvider;
    private final r8 module;

    private v8(r8 r8Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = r8Var;
        this.databaseProvider = jVar;
    }

    public static v8 a(r8 r8Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new v8(r8Var, jVar);
    }

    public static MobileOrderCopyRepository c(r8 r8Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (MobileOrderCopyRepository) tk0.i.e(r8Var.g(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderCopyRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.databaseProvider.get());
    }
}
