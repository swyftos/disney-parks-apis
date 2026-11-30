package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.magicble.common.MbleFeatureConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class o6 implements tk0.e<MbleFeatureConfig> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final j6 module;

    private o6(j6 j6Var, tk0.j<DLREnvironment> jVar) {
        this.module = j6Var;
        this.dlrEnvironmentProvider = jVar;
    }

    public static o6 a(j6 j6Var, tk0.j<DLREnvironment> jVar) {
        return new o6(j6Var, jVar);
    }

    public static MbleFeatureConfig c(j6 j6Var, DLREnvironment dLREnvironment) {
        return (MbleFeatureConfig) tk0.i.e(j6Var.e(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MbleFeatureConfig get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
