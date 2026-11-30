package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.recommender.services.RecommenderEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class x3 implements tk0.e<RecommenderEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final v3 module;

    private x3(v3 v3Var, tk0.j<DLREnvironment> jVar) {
        this.module = v3Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static x3 a(v3 v3Var, tk0.j<DLREnvironment> jVar) {
        return new x3(v3Var, jVar);
    }

    public static RecommenderEnvironment c(v3 v3Var, DLREnvironment dLREnvironment) {
        return (RecommenderEnvironment) tk0.i.e(v3Var.b(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecommenderEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
