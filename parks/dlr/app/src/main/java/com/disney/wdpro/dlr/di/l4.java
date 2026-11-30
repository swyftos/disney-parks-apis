package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.facility.model.FacilityEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class l4 implements tk0.e<FacilityEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private l4(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static l4 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new l4(a4Var, jVar);
    }

    public static FacilityEnvironment c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (FacilityEnvironment) tk0.i.e(a4Var.l(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FacilityEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
