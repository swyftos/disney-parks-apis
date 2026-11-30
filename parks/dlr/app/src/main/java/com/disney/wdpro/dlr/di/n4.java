package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.opp.dine.settings.OppVenueNextSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class n4 implements tk0.e<OppVenueNextSecretConfig> {
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final a4 module;

    private n4(a4 a4Var, tk0.j<DLRSecretConfig> jVar) {
        this.module = a4Var;
        this.dlrSecretConfigProvider = jVar;
    }

    public static n4 a(a4 a4Var, tk0.j<DLRSecretConfig> jVar) {
        return new n4(a4Var, jVar);
    }

    public static OppVenueNextSecretConfig c(a4 a4Var, DLRSecretConfig dLRSecretConfig) {
        return (OppVenueNextSecretConfig) tk0.i.e(a4Var.n(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OppVenueNextSecretConfig get() {
        return c(this.module, (DLRSecretConfig) this.dlrSecretConfigProvider.get());
    }
}
