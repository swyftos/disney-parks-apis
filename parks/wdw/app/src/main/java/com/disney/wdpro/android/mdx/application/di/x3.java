package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.opp.dine.common.data.config.MobileOrderConfigurationRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class x3 implements jm0.e<MobileOrderConfigurationRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final k3 module;

    private x3(k3 k3Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = k3Var;
        this.dbManagerProvider = jVar;
    }

    public static x3 a(k3 k3Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new x3(k3Var, jVar);
    }

    public static MobileOrderConfigurationRepository c(k3 k3Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (MobileOrderConfigurationRepository) jm0.i.e(k3Var.q(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderConfigurationRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
