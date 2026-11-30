package com.disney.wdpro.sag.scanner.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScannerModule_ProvideNavigator$scan_and_go_lib_releaseFactory implements e<NavigationProvider> {
    private final ScannerModule module;

    private ScannerModule_ProvideNavigator$scan_and_go_lib_releaseFactory(ScannerModule scannerModule) {
        this.module = scannerModule;
    }

    public static ScannerModule_ProvideNavigator$scan_and_go_lib_releaseFactory create(ScannerModule scannerModule) {
        return new ScannerModule_ProvideNavigator$scan_and_go_lib_releaseFactory(scannerModule);
    }

    public static NavigationProvider provideNavigator$scan_and_go_lib_release(ScannerModule scannerModule) {
        return (NavigationProvider) i.e(scannerModule.provideNavigator$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationProvider m285get() {
        return provideNavigator$scan_and_go_lib_release(this.module);
    }
}
