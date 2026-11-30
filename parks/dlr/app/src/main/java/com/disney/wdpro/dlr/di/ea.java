package com.disney.wdpro.dlr.di;

import com.disney.wdpro.eservices_ui.commons.data.repository.ResortConfigurationRepository;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ea implements tk0.e<ResortConfigurationRepository> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final t9 module;

    private ea(t9 t9Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = t9Var;
        this.dbManagerProvider = jVar;
    }

    public static ea a(t9 t9Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new ea(t9Var, jVar);
    }

    public static ResortConfigurationRepository c(t9 t9Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (ResortConfigurationRepository) tk0.i.e(t9Var.k(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortConfigurationRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
