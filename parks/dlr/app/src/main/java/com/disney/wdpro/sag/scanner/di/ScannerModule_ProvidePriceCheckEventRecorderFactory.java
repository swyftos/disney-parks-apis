package com.disney.wdpro.sag.scanner.di;

import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScannerModule_ProvidePriceCheckEventRecorderFactory implements e<MobileCheckoutPriceCheckScannerEventRecorder> {
    private final j<MobileCheckoutPriceCheckScannerEventRecorderImpl> implProvider;
    private final ScannerModule module;

    private ScannerModule_ProvidePriceCheckEventRecorderFactory(ScannerModule scannerModule, j<MobileCheckoutPriceCheckScannerEventRecorderImpl> jVar) {
        this.module = scannerModule;
        this.implProvider = jVar;
    }

    public static ScannerModule_ProvidePriceCheckEventRecorderFactory create(ScannerModule scannerModule, j<MobileCheckoutPriceCheckScannerEventRecorderImpl> jVar) {
        return new ScannerModule_ProvidePriceCheckEventRecorderFactory(scannerModule, jVar);
    }

    public static MobileCheckoutPriceCheckScannerEventRecorder providePriceCheckEventRecorder(ScannerModule scannerModule, MobileCheckoutPriceCheckScannerEventRecorderImpl mobileCheckoutPriceCheckScannerEventRecorderImpl) {
        return (MobileCheckoutPriceCheckScannerEventRecorder) i.e(scannerModule.providePriceCheckEventRecorder(mobileCheckoutPriceCheckScannerEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutPriceCheckScannerEventRecorder m286get() {
        return providePriceCheckEventRecorder(this.module, (MobileCheckoutPriceCheckScannerEventRecorderImpl) this.implProvider.get());
    }
}
