package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.ma.detail.services.environment.MADetailEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class w0 implements tk0.e<MADetailEnvironment> {
    private final tk0.j<DLREnvironment> environmentProvider;
    private final t0 module;

    private w0(t0 t0Var, tk0.j<DLREnvironment> jVar) {
        this.module = t0Var;
        this.environmentProvider = jVar;
    }

    public static w0 a(t0 t0Var, tk0.j<DLREnvironment> jVar) {
        return new w0(t0Var, jVar);
    }

    public static MADetailEnvironment c(t0 t0Var, DLREnvironment dLREnvironment) {
        return (MADetailEnvironment) tk0.i.e(t0Var.c(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADetailEnvironment get() {
        return c(this.module, (DLREnvironment) this.environmentProvider.get());
    }
}
