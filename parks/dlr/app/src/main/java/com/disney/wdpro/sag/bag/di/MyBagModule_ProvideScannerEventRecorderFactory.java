package com.disney.wdpro.sag.bag.di;

import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagModule_ProvideScannerEventRecorderFactory implements e<MobileCheckoutScannerEventRecorder> {
    private final j<MobileCheckoutScannerEventRecorderImpl> implProvider;
    private final MyBagModule module;

    private MyBagModule_ProvideScannerEventRecorderFactory(MyBagModule myBagModule, j<MobileCheckoutScannerEventRecorderImpl> jVar) {
        this.module = myBagModule;
        this.implProvider = jVar;
    }

    public static MyBagModule_ProvideScannerEventRecorderFactory create(MyBagModule myBagModule, j<MobileCheckoutScannerEventRecorderImpl> jVar) {
        return new MyBagModule_ProvideScannerEventRecorderFactory(myBagModule, jVar);
    }

    public static MobileCheckoutScannerEventRecorder provideScannerEventRecorder(MyBagModule myBagModule, MobileCheckoutScannerEventRecorderImpl mobileCheckoutScannerEventRecorderImpl) {
        return (MobileCheckoutScannerEventRecorder) i.e(myBagModule.provideScannerEventRecorder(mobileCheckoutScannerEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutScannerEventRecorder m135get() {
        return provideScannerEventRecorder(this.module, (MobileCheckoutScannerEventRecorderImpl) this.implProvider.get());
    }
}
