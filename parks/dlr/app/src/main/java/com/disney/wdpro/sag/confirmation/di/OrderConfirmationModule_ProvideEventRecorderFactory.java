package com.disney.wdpro.sag.confirmation.di;

import com.disney.wdpro.sag.monitoring.confirmation.MobileCheckoutConfirmationEventRecorder;
import com.disney.wdpro.sag.monitoring.confirmation.MobileCheckoutConfirmationEventRecorderImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class OrderConfirmationModule_ProvideEventRecorderFactory implements e<MobileCheckoutConfirmationEventRecorder> {
    private final j<MobileCheckoutConfirmationEventRecorderImpl> implProvider;
    private final OrderConfirmationModule module;

    private OrderConfirmationModule_ProvideEventRecorderFactory(OrderConfirmationModule orderConfirmationModule, j<MobileCheckoutConfirmationEventRecorderImpl> jVar) {
        this.module = orderConfirmationModule;
        this.implProvider = jVar;
    }

    public static OrderConfirmationModule_ProvideEventRecorderFactory create(OrderConfirmationModule orderConfirmationModule, j<MobileCheckoutConfirmationEventRecorderImpl> jVar) {
        return new OrderConfirmationModule_ProvideEventRecorderFactory(orderConfirmationModule, jVar);
    }

    public static MobileCheckoutConfirmationEventRecorder provideEventRecorder(OrderConfirmationModule orderConfirmationModule, MobileCheckoutConfirmationEventRecorderImpl mobileCheckoutConfirmationEventRecorderImpl) {
        return (MobileCheckoutConfirmationEventRecorder) i.e(orderConfirmationModule.provideEventRecorder(mobileCheckoutConfirmationEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutConfirmationEventRecorder m159get() {
        return provideEventRecorder(this.module, (MobileCheckoutConfirmationEventRecorderImpl) this.implProvider.get());
    }
}
