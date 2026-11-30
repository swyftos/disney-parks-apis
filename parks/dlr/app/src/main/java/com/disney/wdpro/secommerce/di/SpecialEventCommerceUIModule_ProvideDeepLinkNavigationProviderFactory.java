package com.disney.wdpro.secommerce.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceUIModule_ProvideDeepLinkNavigationProviderFactory implements e<a0> {
    private final j<Context> contextProvider;
    private final SpecialEventCommerceUIModule module;

    private SpecialEventCommerceUIModule_ProvideDeepLinkNavigationProviderFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<Context> jVar) {
        this.module = specialEventCommerceUIModule;
        this.contextProvider = jVar;
    }

    public static SpecialEventCommerceUIModule_ProvideDeepLinkNavigationProviderFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<Context> jVar) {
        return new SpecialEventCommerceUIModule_ProvideDeepLinkNavigationProviderFactory(specialEventCommerceUIModule, jVar);
    }

    public static a0 provideDeepLinkNavigationProvider(SpecialEventCommerceUIModule specialEventCommerceUIModule, Context context) {
        return (a0) i.e(specialEventCommerceUIModule.provideDeepLinkNavigationProvider(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m7get() {
        return provideDeepLinkNavigationProvider(this.module, (Context) this.contextProvider.get());
    }
}
