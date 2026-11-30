package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class x4 implements tk0.e<u30.c> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private x4(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static x4 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new x4(a4Var, jVar);
    }

    public static u30.c c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (u30.c) tk0.i.e(a4Var.x(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u30.c get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
