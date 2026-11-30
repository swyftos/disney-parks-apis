package com.disney.wdpro.sag.scanner.di;

import com.disney.wdpro.sag.scanner.view.ScannerListener;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes27.dex */
public final class ScannerModule_ProvideScanListenerFactory implements e<ScannerListener> {
    private final ScannerModule module;

    private ScannerModule_ProvideScanListenerFactory(ScannerModule scannerModule) {
        this.module = scannerModule;
    }

    public static ScannerModule_ProvideScanListenerFactory create(ScannerModule scannerModule) {
        return new ScannerModule_ProvideScanListenerFactory(scannerModule);
    }

    public static ScannerListener provideScanListener(ScannerModule scannerModule) {
        return (ScannerListener) i.e(scannerModule.provideScanListener());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScannerListener m188get() {
        return provideScanListener(this.module);
    }
}
