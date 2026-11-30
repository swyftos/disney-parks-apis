package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.magicble.settings.LocationRegionsSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class n6 implements tk0.e<LocationRegionsSecretConfig> {
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final j6 module;

    private n6(j6 j6Var, tk0.j<DLRSecretConfig> jVar) {
        this.module = j6Var;
        this.dlrSecretConfigProvider = jVar;
    }

    public static n6 a(j6 j6Var, tk0.j<DLRSecretConfig> jVar) {
        return new n6(j6Var, jVar);
    }

    public static LocationRegionsSecretConfig c(j6 j6Var, DLRSecretConfig dLRSecretConfig) {
        return (LocationRegionsSecretConfig) tk0.i.e(j6Var.d(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationRegionsSecretConfig get() {
        return c(this.module, (DLRSecretConfig) this.dlrSecretConfigProvider.get());
    }
}
