package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class w4 implements tk0.e<u30.b> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private w4(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static w4 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new w4(a4Var, jVar);
    }

    public static u30.b c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (u30.b) tk0.i.e(a4Var.w(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u30.b get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
