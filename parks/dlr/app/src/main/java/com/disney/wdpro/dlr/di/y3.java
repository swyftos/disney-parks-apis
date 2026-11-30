package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.recommender.services.settings.RecommenderSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class y3 implements tk0.e<RecommenderSecretConfig> {
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final v3 module;

    private y3(v3 v3Var, tk0.j<DLRSecretConfig> jVar) {
        this.module = v3Var;
        this.dlrSecretConfigProvider = jVar;
    }

    public static y3 a(v3 v3Var, tk0.j<DLRSecretConfig> jVar) {
        return new y3(v3Var, jVar);
    }

    public static RecommenderSecretConfig c(v3 v3Var, DLRSecretConfig dLRSecretConfig) {
        return (RecommenderSecretConfig) tk0.i.e(v3Var.c(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecommenderSecretConfig get() {
        return c(this.module, (DLRSecretConfig) this.dlrSecretConfigProvider.get());
    }
}
