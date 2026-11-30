package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.opp.dine.data.services.order.arrival.ArrivalWindowEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class t8 implements tk0.e<ArrivalWindowEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final r8 module;

    private t8(r8 r8Var, tk0.j<DLREnvironment> jVar) {
        this.module = r8Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static t8 a(r8 r8Var, tk0.j<DLREnvironment> jVar) {
        return new t8(r8Var, jVar);
    }

    public static ArrivalWindowEnvironment c(r8 r8Var, DLREnvironment dLREnvironment) {
        return (ArrivalWindowEnvironment) tk0.i.e(r8Var.e(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
