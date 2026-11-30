package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class q implements tk0.e<UniversalCheckoutConfiguration> {
    private final tk0.j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final a module;

    private q(a aVar, tk0.j<CommerceHybridConfiguration> jVar) {
        this.module = aVar;
        this.commerceHybridConfigurationProvider = jVar;
    }

    public static q a(a aVar, tk0.j<CommerceHybridConfiguration> jVar) {
        return new q(aVar, jVar);
    }

    public static UniversalCheckoutConfiguration c(a aVar, CommerceHybridConfiguration commerceHybridConfiguration) {
        return (UniversalCheckoutConfiguration) tk0.i.e(aVar.p(commerceHybridConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UniversalCheckoutConfiguration get() {
        return c(this.module, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
    }
}
