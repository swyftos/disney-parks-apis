package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class uc implements jm0.e<com.disney.wdpro.dash.couchbase.w> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final nc module;

    private uc(nc ncVar, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = ncVar;
        this.dbManagerProvider = jVar;
    }

    public static uc a(nc ncVar, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new uc(ncVar, jVar);
    }

    public static com.disney.wdpro.dash.couchbase.w c(nc ncVar, com.disney.wdpro.dash.couchbase.m mVar) {
        return (com.disney.wdpro.dash.couchbase.w) jm0.i.e(ncVar.i(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.w get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
