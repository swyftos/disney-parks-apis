package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.commons.data.repository.ResortConfigurationRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class t1 implements jm0.e<ResortConfigurationRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final m0 module;

    private t1(m0 m0Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = m0Var;
        this.dbManagerProvider = jVar;
    }

    public static t1 a(m0 m0Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new t1(m0Var, jVar);
    }

    public static ResortConfigurationRepository c(m0 m0Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (ResortConfigurationRepository) jm0.i.e(m0Var.K(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortConfigurationRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
