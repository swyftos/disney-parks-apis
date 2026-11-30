package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.opp.dine.common.data.config.SipAndSavorConfigRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class lc implements jm0.e<SipAndSavorConfigRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> databaseProvider;
    private final cc module;

    private lc(cc ccVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = ccVar;
        this.databaseProvider = jVar;
    }

    public static lc a(cc ccVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new lc(ccVar, jVar);
    }

    public static SipAndSavorConfigRepository c(cc ccVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return (SipAndSavorConfigRepository) jm0.i.e(ccVar.m(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SipAndSavorConfigRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.databaseProvider.get());
    }
}
