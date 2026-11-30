package com.disney.wdpro.sag.scanner.di;

import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class ScannerModule_ProvideShoppingBagEventRecorder$scan_and_go_lib_releaseFactory implements e<MobileCheckoutShoppingBagEventRecorder> {
    private final j<MobileCheckoutShoppingBagEventRecorderImpl> implProvider;
    private final ScannerModule module;

    private ScannerModule_ProvideShoppingBagEventRecorder$scan_and_go_lib_releaseFactory(ScannerModule scannerModule, j<MobileCheckoutShoppingBagEventRecorderImpl> jVar) {
        this.module = scannerModule;
        this.implProvider = jVar;
    }

    public static ScannerModule_ProvideShoppingBagEventRecorder$scan_and_go_lib_releaseFactory create(ScannerModule scannerModule, j<MobileCheckoutShoppingBagEventRecorderImpl> jVar) {
        return new ScannerModule_ProvideShoppingBagEventRecorder$scan_and_go_lib_releaseFactory(scannerModule, jVar);
    }

    public static MobileCheckoutShoppingBagEventRecorder provideShoppingBagEventRecorder$scan_and_go_lib_release(ScannerModule scannerModule, MobileCheckoutShoppingBagEventRecorderImpl mobileCheckoutShoppingBagEventRecorderImpl) {
        return (MobileCheckoutShoppingBagEventRecorder) i.e(scannerModule.provideShoppingBagEventRecorder$scan_and_go_lib_release(mobileCheckoutShoppingBagEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutShoppingBagEventRecorder m190get() {
        return provideShoppingBagEventRecorder$scan_and_go_lib_release(this.module, (MobileCheckoutShoppingBagEventRecorderImpl) this.implProvider.get());
    }
}
