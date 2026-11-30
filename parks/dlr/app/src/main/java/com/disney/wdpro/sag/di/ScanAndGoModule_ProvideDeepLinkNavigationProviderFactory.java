package com.disney.wdpro.sag.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoModule_ProvideDeepLinkNavigationProviderFactory implements tk0.e<a0> {
    private final j<Context> contextProvider;
    private final ScanAndGoModule module;

    private ScanAndGoModule_ProvideDeepLinkNavigationProviderFactory(ScanAndGoModule scanAndGoModule, j<Context> jVar) {
        this.module = scanAndGoModule;
        this.contextProvider = jVar;
    }

    public static ScanAndGoModule_ProvideDeepLinkNavigationProviderFactory create(ScanAndGoModule scanAndGoModule, j<Context> jVar) {
        return new ScanAndGoModule_ProvideDeepLinkNavigationProviderFactory(scanAndGoModule, jVar);
    }

    public static a0 provideDeepLinkNavigationProvider(ScanAndGoModule scanAndGoModule, Context context) {
        return (a0) i.e(scanAndGoModule.provideDeepLinkNavigationProvider(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m233get() {
        return provideDeepLinkNavigationProvider(this.module, (Context) this.contextProvider.get());
    }
}
