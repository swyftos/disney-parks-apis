package com.disney.wdpro.sag.checkout.di;

import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class CheckoutModule_ProvideCheckoutEventRecorderFactory implements e<MobileCheckoutCheckoutEventRecorder> {
    private final j<MobileCheckoutCheckoutEventRecorderImpl> implProvider;
    private final CheckoutModule module;

    private CheckoutModule_ProvideCheckoutEventRecorderFactory(CheckoutModule checkoutModule, j<MobileCheckoutCheckoutEventRecorderImpl> jVar) {
        this.module = checkoutModule;
        this.implProvider = jVar;
    }

    public static CheckoutModule_ProvideCheckoutEventRecorderFactory create(CheckoutModule checkoutModule, j<MobileCheckoutCheckoutEventRecorderImpl> jVar) {
        return new CheckoutModule_ProvideCheckoutEventRecorderFactory(checkoutModule, jVar);
    }

    public static MobileCheckoutCheckoutEventRecorder provideCheckoutEventRecorder(CheckoutModule checkoutModule, MobileCheckoutCheckoutEventRecorderImpl mobileCheckoutCheckoutEventRecorderImpl) {
        return (MobileCheckoutCheckoutEventRecorder) i.e(checkoutModule.provideCheckoutEventRecorder(mobileCheckoutCheckoutEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutCheckoutEventRecorder m141get() {
        return provideCheckoutEventRecorder(this.module, (MobileCheckoutCheckoutEventRecorderImpl) this.implProvider.get());
    }
}
