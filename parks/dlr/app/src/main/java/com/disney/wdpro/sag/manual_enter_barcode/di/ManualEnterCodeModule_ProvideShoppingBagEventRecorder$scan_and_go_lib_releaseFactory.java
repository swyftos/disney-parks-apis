package com.disney.wdpro.sag.manual_enter_barcode.di;

import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ManualEnterCodeModule_ProvideShoppingBagEventRecorder$scan_and_go_lib_releaseFactory implements e<MobileCheckoutShoppingBagEventRecorder> {
    private final j<MobileCheckoutShoppingBagEventRecorderImpl> implProvider;
    private final ManualEnterCodeModule module;

    private ManualEnterCodeModule_ProvideShoppingBagEventRecorder$scan_and_go_lib_releaseFactory(ManualEnterCodeModule manualEnterCodeModule, j<MobileCheckoutShoppingBagEventRecorderImpl> jVar) {
        this.module = manualEnterCodeModule;
        this.implProvider = jVar;
    }

    public static ManualEnterCodeModule_ProvideShoppingBagEventRecorder$scan_and_go_lib_releaseFactory create(ManualEnterCodeModule manualEnterCodeModule, j<MobileCheckoutShoppingBagEventRecorderImpl> jVar) {
        return new ManualEnterCodeModule_ProvideShoppingBagEventRecorder$scan_and_go_lib_releaseFactory(manualEnterCodeModule, jVar);
    }

    public static MobileCheckoutShoppingBagEventRecorder provideShoppingBagEventRecorder$scan_and_go_lib_release(ManualEnterCodeModule manualEnterCodeModule, MobileCheckoutShoppingBagEventRecorderImpl mobileCheckoutShoppingBagEventRecorderImpl) {
        return (MobileCheckoutShoppingBagEventRecorder) i.e(manualEnterCodeModule.provideShoppingBagEventRecorder$scan_and_go_lib_release(mobileCheckoutShoppingBagEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutShoppingBagEventRecorder m251get() {
        return provideShoppingBagEventRecorder$scan_and_go_lib_release(this.module, (MobileCheckoutShoppingBagEventRecorderImpl) this.implProvider.get());
    }
}
