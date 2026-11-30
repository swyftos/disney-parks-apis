package com.disney.wdpro.sag.scanner.di;

import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class ScannerModule_ProvideScannerEventRecorderFactory implements e<MobileCheckoutScannerEventRecorder> {
    private final j<MobileCheckoutScannerEventRecorderImpl> implProvider;
    private final ScannerModule module;

    private ScannerModule_ProvideScannerEventRecorderFactory(ScannerModule scannerModule, j<MobileCheckoutScannerEventRecorderImpl> jVar) {
        this.module = scannerModule;
        this.implProvider = jVar;
    }

    public static ScannerModule_ProvideScannerEventRecorderFactory create(ScannerModule scannerModule, j<MobileCheckoutScannerEventRecorderImpl> jVar) {
        return new ScannerModule_ProvideScannerEventRecorderFactory(scannerModule, jVar);
    }

    public static MobileCheckoutScannerEventRecorder provideScannerEventRecorder(ScannerModule scannerModule, MobileCheckoutScannerEventRecorderImpl mobileCheckoutScannerEventRecorderImpl) {
        return (MobileCheckoutScannerEventRecorder) i.e(scannerModule.provideScannerEventRecorder(mobileCheckoutScannerEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutScannerEventRecorder m189get() {
        return provideScannerEventRecorder(this.module, (MobileCheckoutScannerEventRecorderImpl) this.implProvider.get());
    }
}
