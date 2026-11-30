package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dinecheckin.services.checkin.model.DineCheckInServiceEnvironment;
import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class z5 implements tk0.e<DineCheckInServiceEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final y5 module;

    private z5(y5 y5Var, tk0.j<DLREnvironment> jVar) {
        this.module = y5Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static z5 a(y5 y5Var, tk0.j<DLREnvironment> jVar) {
        return new z5(y5Var, jVar);
    }

    public static DineCheckInServiceEnvironment c(y5 y5Var, DLREnvironment dLREnvironment) {
        return (DineCheckInServiceEnvironment) tk0.i.e(y5Var.a(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineCheckInServiceEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
