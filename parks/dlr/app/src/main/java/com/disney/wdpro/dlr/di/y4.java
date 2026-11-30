package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class y4 implements tk0.e<com.disney.wdpro.park.onetrust.c> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private y4(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static y4 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new y4(a4Var, jVar);
    }

    public static com.disney.wdpro.park.onetrust.c c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (com.disney.wdpro.park.onetrust.c) tk0.i.e(a4Var.y(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.onetrust.c get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
