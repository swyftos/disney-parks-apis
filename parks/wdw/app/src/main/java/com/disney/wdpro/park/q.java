package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class q implements jm0.e<p> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;

    private q(jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.dbManagerProvider = jVar;
    }

    public static q a(jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new q(jVar);
    }

    public static p c(im0.a<com.disney.wdpro.dash.couchbase.m> aVar) {
        return new p(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c(jm0.d.c(this.dbManagerProvider));
    }
}
