package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class UniversalCheckoutModule_ProvideDeepLinksFactory implements e<a0> {
    private final j<CommerceHybridEnvironment> commerceHybridEnvironmentProvider;
    private final j<Context> contextProvider;
    private final UniversalCheckoutModule module;

    private UniversalCheckoutModule_ProvideDeepLinksFactory(UniversalCheckoutModule universalCheckoutModule, j<Context> jVar, j<CommerceHybridEnvironment> jVar2) {
        this.module = universalCheckoutModule;
        this.contextProvider = jVar;
        this.commerceHybridEnvironmentProvider = jVar2;
    }

    public static UniversalCheckoutModule_ProvideDeepLinksFactory create(UniversalCheckoutModule universalCheckoutModule, j<Context> jVar, j<CommerceHybridEnvironment> jVar2) {
        return new UniversalCheckoutModule_ProvideDeepLinksFactory(universalCheckoutModule, jVar, jVar2);
    }

    public static a0 provideDeepLinks(UniversalCheckoutModule universalCheckoutModule, Context context, CommerceHybridEnvironment commerceHybridEnvironment) {
        return (a0) i.e(universalCheckoutModule.provideDeepLinks(context, commerceHybridEnvironment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m43get() {
        return provideDeepLinks(this.module, (Context) this.contextProvider.get(), (CommerceHybridEnvironment) this.commerceHybridEnvironmentProvider.get());
    }
}
