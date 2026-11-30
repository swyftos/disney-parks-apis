package com.disney.wdpro.dinecheckin.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class DineCheckInDeepLinkModule_ProvideDeepLinkNavigationProviderFactory implements jm0.e<c0> {
    private final j<Context> contextProvider;
    private final DineCheckInDeepLinkModule module;

    private DineCheckInDeepLinkModule_ProvideDeepLinkNavigationProviderFactory(DineCheckInDeepLinkModule dineCheckInDeepLinkModule, j<Context> jVar) {
        this.module = dineCheckInDeepLinkModule;
        this.contextProvider = jVar;
    }

    public static DineCheckInDeepLinkModule_ProvideDeepLinkNavigationProviderFactory create(DineCheckInDeepLinkModule dineCheckInDeepLinkModule, j<Context> jVar) {
        return new DineCheckInDeepLinkModule_ProvideDeepLinkNavigationProviderFactory(dineCheckInDeepLinkModule, jVar);
    }

    public static c0 provideDeepLinkNavigationProvider(DineCheckInDeepLinkModule dineCheckInDeepLinkModule, Context context) {
        return (c0) i.e(dineCheckInDeepLinkModule.provideDeepLinkNavigationProvider(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m98get() {
        return provideDeepLinkNavigationProvider(this.module, (Context) this.contextProvider.get());
    }
}
