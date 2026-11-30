package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.olci.data.datasource.couchbase.repository.OlciCopiesConfigurationRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class fd implements jm0.e<OlciCopiesConfigurationRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final bd module;

    private fd(bd bdVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = bdVar;
        this.finderDBProvider = jVar;
    }

    public static fd a(bd bdVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new fd(bdVar, jVar);
    }

    public static OlciCopiesConfigurationRepository c(bd bdVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return (OlciCopiesConfigurationRepository) jm0.i.e(bdVar.d(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OlciCopiesConfigurationRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
