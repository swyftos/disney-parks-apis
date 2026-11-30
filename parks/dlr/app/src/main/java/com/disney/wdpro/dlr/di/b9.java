package com.disney.wdpro.dlr.di;

import com.disney.wdpro.opp.dine.common.data.config.SipAndSavorConfigRepository;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b9 implements tk0.e<SipAndSavorConfigRepository> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> databaseProvider;
    private final r8 module;

    private b9(r8 r8Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = r8Var;
        this.databaseProvider = jVar;
    }

    public static b9 a(r8 r8Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new b9(r8Var, jVar);
    }

    public static SipAndSavorConfigRepository c(r8 r8Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (SipAndSavorConfigRepository) tk0.i.e(r8Var.m(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SipAndSavorConfigRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.databaseProvider.get());
    }
}
