package com.disney.wdpro.sag.bag.di;

import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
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
    public MobileCheckoutCheckoutEventRecorder m25get() {
        return provideCheckoutEventRecorder(this.module, (MobileCheckoutCheckoutEventRecorderImpl) this.implProvider.get());
    }
}
