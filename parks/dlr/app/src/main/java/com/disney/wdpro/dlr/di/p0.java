package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class p0 implements tk0.e<com.disney.wdpro.hawkeye.services.environment.a> {
    private final tk0.j<DLREnvironment> environmentProvider;
    private final n0 module;

    private p0(n0 n0Var, tk0.j<DLREnvironment> jVar) {
        this.module = n0Var;
        this.environmentProvider = jVar;
    }

    public static p0 a(n0 n0Var, tk0.j<DLREnvironment> jVar) {
        return new p0(n0Var, jVar);
    }

    public static com.disney.wdpro.hawkeye.services.environment.a c(n0 n0Var, DLREnvironment dLREnvironment) {
        return (com.disney.wdpro.hawkeye.services.environment.a) tk0.i.e(n0Var.b(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.services.environment.a get() {
        return c(this.module, (DLREnvironment) this.environmentProvider.get());
    }
}
