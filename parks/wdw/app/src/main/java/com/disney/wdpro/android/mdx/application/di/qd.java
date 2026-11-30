package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.transportation.car_finder_ui.data.couchbase.ConfigurationRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class qd implements jm0.e<ConfigurationRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final md module;

    private qd(md mdVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = mdVar;
        this.finderDBProvider = jVar;
    }

    public static qd a(md mdVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new qd(mdVar, jVar);
    }

    public static ConfigurationRepository c(md mdVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return (ConfigurationRepository) jm0.i.e(mdVar.d(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConfigurationRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
