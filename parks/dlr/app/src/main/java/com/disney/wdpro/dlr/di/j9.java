package com.disney.wdpro.dlr.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class j9 implements tk0.e<String> {
    private final tk0.j<OrionCouchbaseChannel> channelProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> databaseProvider;
    private final c9 module;

    private j9(c9 c9Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<OrionCouchbaseChannel> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        this.module = c9Var;
        this.databaseProvider = jVar;
        this.channelProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static j9 a(c9 c9Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<OrionCouchbaseChannel> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        return new j9(c9Var, jVar, jVar2, jVar3);
    }

    public static String c(c9 c9Var, com.disney.wdpro.dash.couchbase.w wVar, OrionCouchbaseChannel orionCouchbaseChannel, com.disney.wdpro.analytics.o oVar) {
        return (String) tk0.i.e(c9Var.g(wVar, orionCouchbaseChannel, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.databaseProvider.get(), (OrionCouchbaseChannel) this.channelProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
