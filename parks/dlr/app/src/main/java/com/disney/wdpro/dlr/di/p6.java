package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.magicble.settings.MbleSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class p6 implements tk0.e<MbleSecretConfig> {
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final j6 module;

    private p6(j6 j6Var, tk0.j<DLRSecretConfig> jVar) {
        this.module = j6Var;
        this.dlrSecretConfigProvider = jVar;
    }

    public static p6 a(j6 j6Var, tk0.j<DLRSecretConfig> jVar) {
        return new p6(j6Var, jVar);
    }

    public static MbleSecretConfig c(j6 j6Var, DLRSecretConfig dLRSecretConfig) {
        return (MbleSecretConfig) tk0.i.e(j6Var.f(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MbleSecretConfig get() {
        return c(this.module, (DLRSecretConfig) this.dlrSecretConfigProvider.get());
    }
}
