package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.ma.das.services.environments.FdsEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class k0 implements tk0.e<FdsEnvironment> {
    private final tk0.j<DLREnvironment> environmentProvider;
    private final h0 module;

    private k0(h0 h0Var, tk0.j<DLREnvironment> jVar) {
        this.module = h0Var;
        this.environmentProvider = jVar;
    }

    public static k0 a(h0 h0Var, tk0.j<DLREnvironment> jVar) {
        return new k0(h0Var, jVar);
    }

    public static FdsEnvironment c(h0 h0Var, DLREnvironment dLREnvironment) {
        return (FdsEnvironment) tk0.i.e(h0Var.c(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FdsEnvironment get() {
        return c(this.module, (DLREnvironment) this.environmentProvider.get());
    }
}
