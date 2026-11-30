package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutEnvironment;
import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class k implements tk0.e<UniversalCheckoutEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a module;

    private k(a aVar, tk0.j<DLREnvironment> jVar) {
        this.module = aVar;
        this.dlrEnvironmentProvider = jVar;
    }

    public static k a(a aVar, tk0.j<DLREnvironment> jVar) {
        return new k(aVar, jVar);
    }

    public static UniversalCheckoutEnvironment c(a aVar, DLREnvironment dLREnvironment) {
        return (UniversalCheckoutEnvironment) tk0.i.e(aVar.j(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UniversalCheckoutEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
