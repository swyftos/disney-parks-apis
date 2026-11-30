package com.disney.wdpro.sag.manual_enter_barcode.di;

import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ManualEnterCodeModule_ProvideScannerEventRecorderFactory implements e<MobileCheckoutScannerEventRecorder> {
    private final j<MobileCheckoutScannerEventRecorderImpl> implProvider;
    private final ManualEnterCodeModule module;

    private ManualEnterCodeModule_ProvideScannerEventRecorderFactory(ManualEnterCodeModule manualEnterCodeModule, j<MobileCheckoutScannerEventRecorderImpl> jVar) {
        this.module = manualEnterCodeModule;
        this.implProvider = jVar;
    }

    public static ManualEnterCodeModule_ProvideScannerEventRecorderFactory create(ManualEnterCodeModule manualEnterCodeModule, j<MobileCheckoutScannerEventRecorderImpl> jVar) {
        return new ManualEnterCodeModule_ProvideScannerEventRecorderFactory(manualEnterCodeModule, jVar);
    }

    public static MobileCheckoutScannerEventRecorder provideScannerEventRecorder(ManualEnterCodeModule manualEnterCodeModule, MobileCheckoutScannerEventRecorderImpl mobileCheckoutScannerEventRecorderImpl) {
        return (MobileCheckoutScannerEventRecorder) i.e(manualEnterCodeModule.provideScannerEventRecorder(mobileCheckoutScannerEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutScannerEventRecorder m250get() {
        return provideScannerEventRecorder(this.module, (MobileCheckoutScannerEventRecorderImpl) this.implProvider.get());
    }
}
