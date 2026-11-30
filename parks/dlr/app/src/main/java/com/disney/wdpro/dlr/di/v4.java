package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class v4 implements tk0.e<il.b> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private v4(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static v4 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new v4(a4Var, jVar);
    }

    public static il.b c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (il.b) tk0.i.e(a4Var.v(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public il.b get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
