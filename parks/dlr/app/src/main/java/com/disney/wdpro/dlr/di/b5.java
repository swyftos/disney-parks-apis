package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.my_plans_ui.ui.activity.ResortHybridEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b5 implements tk0.e<ResortHybridEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a4 module;

    private b5(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        this.module = a4Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static b5 a(a4 a4Var, tk0.j<DLREnvironment> jVar) {
        return new b5(a4Var, jVar);
    }

    public static ResortHybridEnvironment c(a4 a4Var, DLREnvironment dLREnvironment) {
        return (ResortHybridEnvironment) tk0.i.e(a4Var.B(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortHybridEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
