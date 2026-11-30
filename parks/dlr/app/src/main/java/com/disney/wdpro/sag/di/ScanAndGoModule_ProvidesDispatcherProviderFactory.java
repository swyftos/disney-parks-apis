package com.disney.wdpro.sag.di;

import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoModule_ProvidesDispatcherProviderFactory implements tk0.e<yp.b> {
    private final ScanAndGoModule module;

    private ScanAndGoModule_ProvidesDispatcherProviderFactory(ScanAndGoModule scanAndGoModule) {
        this.module = scanAndGoModule;
    }

    public static ScanAndGoModule_ProvidesDispatcherProviderFactory create(ScanAndGoModule scanAndGoModule) {
        return new ScanAndGoModule_ProvidesDispatcherProviderFactory(scanAndGoModule);
    }

    public static yp.b providesDispatcherProvider(ScanAndGoModule scanAndGoModule) {
        return (yp.b) i.e(scanAndGoModule.providesDispatcherProvider());
    }

    public yp.b get() {
        return providesDispatcherProvider(this.module);
    }
}
