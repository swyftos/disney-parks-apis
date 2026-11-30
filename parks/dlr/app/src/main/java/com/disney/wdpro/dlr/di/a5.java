package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class a5 implements tk0.e<u30.d> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private a5(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static a5 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new a5(a4Var, jVar);
    }

    public static u30.d c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (u30.d) tk0.i.e(a4Var.A(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u30.d get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
