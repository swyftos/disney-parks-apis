package com.disney.wdpro.secommerce.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class SpecialEventCommerceUIModule_ProvideDeepLinkNavigationProviderFactory implements e<c0> {
    private final j<Context> contextProvider;
    private final SpecialEventCommerceUIModule module;

    private SpecialEventCommerceUIModule_ProvideDeepLinkNavigationProviderFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<Context> jVar) {
        this.module = specialEventCommerceUIModule;
        this.contextProvider = jVar;
    }

    public static SpecialEventCommerceUIModule_ProvideDeepLinkNavigationProviderFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<Context> jVar) {
        return new SpecialEventCommerceUIModule_ProvideDeepLinkNavigationProviderFactory(specialEventCommerceUIModule, jVar);
    }

    public static c0 provideDeepLinkNavigationProvider(SpecialEventCommerceUIModule specialEventCommerceUIModule, Context context) {
        return (c0) i.e(specialEventCommerceUIModule.provideDeepLinkNavigationProvider(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m240get() {
        return provideDeepLinkNavigationProvider(this.module, (Context) this.contextProvider.get());
    }
}
