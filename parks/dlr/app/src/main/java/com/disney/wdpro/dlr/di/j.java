package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class j implements tk0.e<UnifiedCheckoutSecretConfig> {
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final a module;

    private j(a aVar, tk0.j<DLRSecretConfig> jVar) {
        this.module = aVar;
        this.dlrSecretConfigProvider = jVar;
    }

    public static j a(a aVar, tk0.j<DLRSecretConfig> jVar) {
        return new j(aVar, jVar);
    }

    public static UnifiedCheckoutSecretConfig c(a aVar, DLRSecretConfig dLRSecretConfig) {
        return (UnifiedCheckoutSecretConfig) tk0.i.e(aVar.i(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnifiedCheckoutSecretConfig get() {
        return c(this.module, (DLRSecretConfig) this.dlrSecretConfigProvider.get());
    }
}
