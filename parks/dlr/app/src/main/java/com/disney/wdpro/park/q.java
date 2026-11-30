package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class q implements tk0.e<p> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;

    private q(tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.dbManagerProvider = jVar;
    }

    public static q a(tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new q(jVar);
    }

    public static p c(sk0.a<com.disney.wdpro.dash.couchbase.m> aVar) {
        return new p(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c(tk0.d.c(this.dbManagerProvider));
    }
}
