package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.handlers.PaymentWidgetHandler;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvidePaymentWidgetHandlerFactory implements e<PaymentWidgetHandler> {
    private final CheckoutActivityModule module;

    private CheckoutActivityModule_ProvidePaymentWidgetHandlerFactory(CheckoutActivityModule checkoutActivityModule) {
        this.module = checkoutActivityModule;
    }

    public static CheckoutActivityModule_ProvidePaymentWidgetHandlerFactory create(CheckoutActivityModule checkoutActivityModule) {
        return new CheckoutActivityModule_ProvidePaymentWidgetHandlerFactory(checkoutActivityModule);
    }

    public static PaymentWidgetHandler providePaymentWidgetHandler(CheckoutActivityModule checkoutActivityModule) {
        return (PaymentWidgetHandler) i.e(checkoutActivityModule.providePaymentWidgetHandler());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentWidgetHandler m18get() {
        return providePaymentWidgetHandler(this.module);
    }
}
