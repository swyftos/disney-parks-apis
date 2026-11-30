package com.disney.wdpro.sag.manual_enter_barcode.di;

import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ManualEnterCodeModule_ProvidePriceCheckEventRecorderFactory implements e<MobileCheckoutPriceCheckScannerEventRecorder> {
    private final j<MobileCheckoutPriceCheckScannerEventRecorderImpl> implProvider;
    private final ManualEnterCodeModule module;

    private ManualEnterCodeModule_ProvidePriceCheckEventRecorderFactory(ManualEnterCodeModule manualEnterCodeModule, j<MobileCheckoutPriceCheckScannerEventRecorderImpl> jVar) {
        this.module = manualEnterCodeModule;
        this.implProvider = jVar;
    }

    public static ManualEnterCodeModule_ProvidePriceCheckEventRecorderFactory create(ManualEnterCodeModule manualEnterCodeModule, j<MobileCheckoutPriceCheckScannerEventRecorderImpl> jVar) {
        return new ManualEnterCodeModule_ProvidePriceCheckEventRecorderFactory(manualEnterCodeModule, jVar);
    }

    public static MobileCheckoutPriceCheckScannerEventRecorder providePriceCheckEventRecorder(ManualEnterCodeModule manualEnterCodeModule, MobileCheckoutPriceCheckScannerEventRecorderImpl mobileCheckoutPriceCheckScannerEventRecorderImpl) {
        return (MobileCheckoutPriceCheckScannerEventRecorder) i.e(manualEnterCodeModule.providePriceCheckEventRecorder(mobileCheckoutPriceCheckScannerEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutPriceCheckScannerEventRecorder m248get() {
        return providePriceCheckEventRecorder(this.module, (MobileCheckoutPriceCheckScannerEventRecorderImpl) this.implProvider.get());
    }
}
