package com.disney.wdpro.sag.scanner.di;

import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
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
    public MobileCheckoutScannerEventRecorder m288get() {
        return provideScannerEventRecorder(this.module, (MobileCheckoutScannerEventRecorderImpl) this.implProvider.get());
    }
}
