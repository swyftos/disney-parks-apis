package com.disney.wdpro.sag.di;

import kotlinx.coroutines.l0;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoModule_ProvideDefaultCoroutineDispatcher$scan_and_go_lib_releaseFactory implements tk0.e<l0> {
    private final ScanAndGoModule module;

    private ScanAndGoModule_ProvideDefaultCoroutineDispatcher$scan_and_go_lib_releaseFactory(ScanAndGoModule scanAndGoModule) {
        this.module = scanAndGoModule;
    }

    public static ScanAndGoModule_ProvideDefaultCoroutineDispatcher$scan_and_go_lib_releaseFactory create(ScanAndGoModule scanAndGoModule) {
        return new ScanAndGoModule_ProvideDefaultCoroutineDispatcher$scan_and_go_lib_releaseFactory(scanAndGoModule);
    }

    public static l0 provideDefaultCoroutineDispatcher$scan_and_go_lib_release(ScanAndGoModule scanAndGoModule) {
        return (l0) i.e(scanAndGoModule.provideDefaultCoroutineDispatcher$scan_and_go_lib_release());
    }

    public l0 get() {
        return provideDefaultCoroutineDispatcher$scan_and_go_lib_release(this.module);
    }
}
