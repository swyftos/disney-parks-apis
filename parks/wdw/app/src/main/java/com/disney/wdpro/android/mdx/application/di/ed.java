package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.resort.couchbase.repository.ConfigurationRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class ed implements jm0.e<ConfigurationRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final bd module;

    private ed(bd bdVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = bdVar;
        this.finderDBProvider = jVar;
    }

    public static ed a(bd bdVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new ed(bdVar, jVar);
    }

    public static ConfigurationRepository c(bd bdVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return (ConfigurationRepository) jm0.i.e(bdVar.c(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConfigurationRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
