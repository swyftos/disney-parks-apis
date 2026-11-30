package com.disney.wdpro.sag.bag.di;

import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagModule_ProvideCheckoutEventRecorderFactory implements e<MobileCheckoutCheckoutEventRecorder> {
    private final j<MobileCheckoutCheckoutEventRecorderImpl> implProvider;
    private final MyBagModule module;

    private MyBagModule_ProvideCheckoutEventRecorderFactory(MyBagModule myBagModule, j<MobileCheckoutCheckoutEventRecorderImpl> jVar) {
        this.module = myBagModule;
        this.implProvider = jVar;
    }

    public static MyBagModule_ProvideCheckoutEventRecorderFactory create(MyBagModule myBagModule, j<MobileCheckoutCheckoutEventRecorderImpl> jVar) {
        return new MyBagModule_ProvideCheckoutEventRecorderFactory(myBagModule, jVar);
    }

    public static MobileCheckoutCheckoutEventRecorder provideCheckoutEventRecorder(MyBagModule myBagModule, MobileCheckoutCheckoutEventRecorderImpl mobileCheckoutCheckoutEventRecorderImpl) {
        return (MobileCheckoutCheckoutEventRecorder) i.e(myBagModule.provideCheckoutEventRecorder(mobileCheckoutCheckoutEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutCheckoutEventRecorder m124get() {
        return provideCheckoutEventRecorder(this.module, (MobileCheckoutCheckoutEventRecorderImpl) this.implProvider.get());
    }
}
