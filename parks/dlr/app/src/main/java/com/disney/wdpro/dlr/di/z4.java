package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class z4 implements tk0.e<ln.c> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private z4(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static z4 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new z4(a4Var, jVar);
    }

    public static ln.c c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (ln.c) tk0.i.e(a4Var.z(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ln.c get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
