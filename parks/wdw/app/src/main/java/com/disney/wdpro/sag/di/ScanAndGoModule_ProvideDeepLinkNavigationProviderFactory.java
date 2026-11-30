package com.disney.wdpro.sag.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoModule_ProvideDeepLinkNavigationProviderFactory implements jm0.e<c0> {
    private final j<Context> contextProvider;
    private final ScanAndGoModule module;

    private ScanAndGoModule_ProvideDeepLinkNavigationProviderFactory(ScanAndGoModule scanAndGoModule, j<Context> jVar) {
        this.module = scanAndGoModule;
        this.contextProvider = jVar;
    }

    public static ScanAndGoModule_ProvideDeepLinkNavigationProviderFactory create(ScanAndGoModule scanAndGoModule, j<Context> jVar) {
        return new ScanAndGoModule_ProvideDeepLinkNavigationProviderFactory(scanAndGoModule, jVar);
    }

    public static c0 provideDeepLinkNavigationProvider(ScanAndGoModule scanAndGoModule, Context context) {
        return (c0) i.e(scanAndGoModule.provideDeepLinkNavigationProvider(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m134get() {
        return provideDeepLinkNavigationProvider(this.module, (Context) this.contextProvider.get());
    }
}
