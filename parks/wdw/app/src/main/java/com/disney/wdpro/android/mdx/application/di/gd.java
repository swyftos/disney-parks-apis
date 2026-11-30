package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingConfigurationRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class gd implements jm0.e<SelfEncodingConfigurationRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final bd module;

    private gd(bd bdVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = bdVar;
        this.finderDBProvider = jVar;
    }

    public static gd a(bd bdVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new gd(bdVar, jVar);
    }

    public static SelfEncodingConfigurationRepository c(bd bdVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return (SelfEncodingConfigurationRepository) jm0.i.e(bdVar.e(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SelfEncodingConfigurationRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
