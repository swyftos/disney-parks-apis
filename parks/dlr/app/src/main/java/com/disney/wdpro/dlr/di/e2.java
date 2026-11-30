package com.disney.wdpro.dlr.di;

import com.disney.wdpro.opp.dine.common.data.config.MobileOrderConfigurationRepository;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class e2 implements tk0.e<MobileOrderConfigurationRepository> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final a1 module;

    private e2(a1 a1Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = a1Var;
        this.dbManagerProvider = jVar;
    }

    public static e2 a(a1 a1Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new e2(a1Var, jVar);
    }

    public static MobileOrderConfigurationRepository c(a1 a1Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (MobileOrderConfigurationRepository) tk0.i.e(a1Var.F(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderConfigurationRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
