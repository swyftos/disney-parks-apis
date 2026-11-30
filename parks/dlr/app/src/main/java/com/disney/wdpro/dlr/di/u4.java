package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class u4 implements tk0.e<com.disney.wdpro.park.hubcampaign.c0> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private u4(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static u4 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new u4(a4Var, jVar);
    }

    public static com.disney.wdpro.park.hubcampaign.c0 c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (com.disney.wdpro.park.hubcampaign.c0) tk0.i.e(a4Var.u(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.hubcampaign.c0 get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
