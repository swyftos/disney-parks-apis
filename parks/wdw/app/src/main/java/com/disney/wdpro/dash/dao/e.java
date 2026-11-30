package com.disney.wdpro.dash.dao;

/* JADX INFO: loaded from: classes35.dex */
public final class e implements jm0.e<d> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> publicDatabaseProvider;

    private e(jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.publicDatabaseProvider = jVar;
    }

    public static e a(jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new e(jVar);
    }

    public static d c(com.disney.wdpro.dash.couchbase.w wVar) {
        return new d(wVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((com.disney.wdpro.dash.couchbase.w) this.publicDatabaseProvider.get());
    }
}
