package com.disney.wdpro.sag.di;

import jm0.i;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoModule_ProvidesDispatcherProviderFactory implements jm0.e<oq.b> {
    private final ScanAndGoModule module;

    private ScanAndGoModule_ProvidesDispatcherProviderFactory(ScanAndGoModule scanAndGoModule) {
        this.module = scanAndGoModule;
    }

    public static ScanAndGoModule_ProvidesDispatcherProviderFactory create(ScanAndGoModule scanAndGoModule) {
        return new ScanAndGoModule_ProvidesDispatcherProviderFactory(scanAndGoModule);
    }

    public static oq.b providesDispatcherProvider(ScanAndGoModule scanAndGoModule) {
        return (oq.b) i.e(scanAndGoModule.providesDispatcherProvider());
    }

    public oq.b get() {
        return providesDispatcherProvider(this.module);
    }
}
