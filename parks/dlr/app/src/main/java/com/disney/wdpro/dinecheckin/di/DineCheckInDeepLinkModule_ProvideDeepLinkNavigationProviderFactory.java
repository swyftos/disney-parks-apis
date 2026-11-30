package com.disney.wdpro.dinecheckin.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInDeepLinkModule_ProvideDeepLinkNavigationProviderFactory implements tk0.e<a0> {
    private final j<Context> contextProvider;
    private final DineCheckInDeepLinkModule module;

    private DineCheckInDeepLinkModule_ProvideDeepLinkNavigationProviderFactory(DineCheckInDeepLinkModule dineCheckInDeepLinkModule, j<Context> jVar) {
        this.module = dineCheckInDeepLinkModule;
        this.contextProvider = jVar;
    }

    public static DineCheckInDeepLinkModule_ProvideDeepLinkNavigationProviderFactory create(DineCheckInDeepLinkModule dineCheckInDeepLinkModule, j<Context> jVar) {
        return new DineCheckInDeepLinkModule_ProvideDeepLinkNavigationProviderFactory(dineCheckInDeepLinkModule, jVar);
    }

    public static a0 provideDeepLinkNavigationProvider(DineCheckInDeepLinkModule dineCheckInDeepLinkModule, Context context) {
        return (a0) i.e(dineCheckInDeepLinkModule.provideDeepLinkNavigationProvider(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m98get() {
        return provideDeepLinkNavigationProvider(this.module, (Context) this.contextProvider.get());
    }
}
