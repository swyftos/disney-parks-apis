package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineSearchActivityModule_ProvidePaymentWidgetHandlerFactory implements e<PaymentDpayWidgetHandler> {
    private final DineSearchActivityModule module;

    private DineSearchActivityModule_ProvidePaymentWidgetHandlerFactory(DineSearchActivityModule dineSearchActivityModule) {
        this.module = dineSearchActivityModule;
    }

    public static DineSearchActivityModule_ProvidePaymentWidgetHandlerFactory create(DineSearchActivityModule dineSearchActivityModule) {
        return new DineSearchActivityModule_ProvidePaymentWidgetHandlerFactory(dineSearchActivityModule);
    }

    public static PaymentDpayWidgetHandler providePaymentWidgetHandler(DineSearchActivityModule dineSearchActivityModule) {
        return (PaymentDpayWidgetHandler) i.e(dineSearchActivityModule.providePaymentWidgetHandler());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentDpayWidgetHandler m195get() {
        return providePaymentWidgetHandler(this.module);
    }
}
