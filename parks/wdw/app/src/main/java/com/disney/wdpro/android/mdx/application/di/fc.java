package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class fc implements jm0.e<MobileOrderCopyRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> databaseProvider;
    private final cc module;

    private fc(cc ccVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = ccVar;
        this.databaseProvider = jVar;
    }

    public static fc a(cc ccVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new fc(ccVar, jVar);
    }

    public static MobileOrderCopyRepository c(cc ccVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return (MobileOrderCopyRepository) jm0.i.e(ccVar.g(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderCopyRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.databaseProvider.get());
    }
}
