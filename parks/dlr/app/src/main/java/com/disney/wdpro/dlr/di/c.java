package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class c implements tk0.e<CommerceHybridEnvironment> {
    private final tk0.j<DLREnvironment> dlrEnvironmentProvider;
    private final a module;

    private c(a aVar, tk0.j<DLREnvironment> jVar) {
        this.module = aVar;
        this.dlrEnvironmentProvider = jVar;
    }

    public static c a(a aVar, tk0.j<DLREnvironment> jVar) {
        return new c(aVar, jVar);
    }

    public static CommerceHybridEnvironment c(a aVar, DLREnvironment dLREnvironment) {
        return (CommerceHybridEnvironment) tk0.i.e(aVar.b(dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CommerceHybridEnvironment get() {
        return c(this.module, (DLREnvironment) this.dlrEnvironmentProvider.get());
    }
}
