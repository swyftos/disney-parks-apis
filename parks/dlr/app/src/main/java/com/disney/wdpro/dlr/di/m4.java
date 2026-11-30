package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.opp.dine.settings.MooSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class m4 implements tk0.e<MooSecretConfig> {
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final a4 module;

    private m4(a4 a4Var, tk0.j<DLRSecretConfig> jVar) {
        this.module = a4Var;
        this.dlrSecretConfigProvider = jVar;
    }

    public static m4 a(a4 a4Var, tk0.j<DLRSecretConfig> jVar) {
        return new m4(a4Var, jVar);
    }

    public static MooSecretConfig c(a4 a4Var, DLRSecretConfig dLRSecretConfig) {
        return (MooSecretConfig) tk0.i.e(a4Var.m(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MooSecretConfig get() {
        return c(this.module, (DLRSecretConfig) this.dlrSecretConfigProvider.get());
    }
}
