package com.disney.wdpro.sag.bag.di;

import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagModule_ProvideShoppingBagEventRecorder$scan_and_go_lib_releaseFactory implements e<MobileCheckoutShoppingBagEventRecorder> {
    private final j<MobileCheckoutShoppingBagEventRecorderImpl> implProvider;
    private final MyBagModule module;

    private MyBagModule_ProvideShoppingBagEventRecorder$scan_and_go_lib_releaseFactory(MyBagModule myBagModule, j<MobileCheckoutShoppingBagEventRecorderImpl> jVar) {
        this.module = myBagModule;
        this.implProvider = jVar;
    }

    public static MyBagModule_ProvideShoppingBagEventRecorder$scan_and_go_lib_releaseFactory create(MyBagModule myBagModule, j<MobileCheckoutShoppingBagEventRecorderImpl> jVar) {
        return new MyBagModule_ProvideShoppingBagEventRecorder$scan_and_go_lib_releaseFactory(myBagModule, jVar);
    }

    public static MobileCheckoutShoppingBagEventRecorder provideShoppingBagEventRecorder$scan_and_go_lib_release(MyBagModule myBagModule, MobileCheckoutShoppingBagEventRecorderImpl mobileCheckoutShoppingBagEventRecorderImpl) {
        return (MobileCheckoutShoppingBagEventRecorder) i.e(myBagModule.provideShoppingBagEventRecorder$scan_and_go_lib_release(mobileCheckoutShoppingBagEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutShoppingBagEventRecorder m136get() {
        return provideShoppingBagEventRecorder$scan_and_go_lib_release(this.module, (MobileCheckoutShoppingBagEventRecorderImpl) this.implProvider.get());
    }
}
