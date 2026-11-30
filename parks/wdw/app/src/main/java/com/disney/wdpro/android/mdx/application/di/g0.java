package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class g0 implements jm0.e<UniversalCheckoutConfiguration> {
    private final jm0.j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final w module;

    private g0(w wVar, jm0.j<CommerceHybridConfiguration> jVar) {
        this.module = wVar;
        this.commerceHybridConfigurationProvider = jVar;
    }

    public static g0 a(w wVar, jm0.j<CommerceHybridConfiguration> jVar) {
        return new g0(wVar, jVar);
    }

    public static UniversalCheckoutConfiguration c(w wVar, CommerceHybridConfiguration commerceHybridConfiguration) {
        return (UniversalCheckoutConfiguration) jm0.i.e(wVar.j(commerceHybridConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UniversalCheckoutConfiguration get() {
        return c(this.module, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
    }
}
