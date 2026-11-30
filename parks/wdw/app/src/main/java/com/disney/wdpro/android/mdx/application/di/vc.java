package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;

/* JADX INFO: loaded from: classes32.dex */
public final class vc implements jm0.e<String> {
    private final jm0.j<OrionCouchbaseChannel> channelProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> databaseProvider;
    private final nc module;

    private vc(nc ncVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<OrionCouchbaseChannel> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3) {
        this.module = ncVar;
        this.databaseProvider = jVar;
        this.channelProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static vc a(nc ncVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<OrionCouchbaseChannel> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3) {
        return new vc(ncVar, jVar, jVar2, jVar3);
    }

    public static String c(nc ncVar, com.disney.wdpro.dash.couchbase.w wVar, OrionCouchbaseChannel orionCouchbaseChannel, com.disney.wdpro.analytics.o oVar) {
        return (String) jm0.i.e(ncVar.j(wVar, orionCouchbaseChannel, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.databaseProvider.get(), (OrionCouchbaseChannel) this.channelProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
