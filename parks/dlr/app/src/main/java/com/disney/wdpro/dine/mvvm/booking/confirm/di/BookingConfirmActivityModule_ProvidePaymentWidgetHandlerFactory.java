package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityModule_ProvidePaymentWidgetHandlerFactory implements e<PaymentDpayWidgetHandler> {
    private final BookingConfirmActivityModule module;

    private BookingConfirmActivityModule_ProvidePaymentWidgetHandlerFactory(BookingConfirmActivityModule bookingConfirmActivityModule) {
        this.module = bookingConfirmActivityModule;
    }

    public static BookingConfirmActivityModule_ProvidePaymentWidgetHandlerFactory create(BookingConfirmActivityModule bookingConfirmActivityModule) {
        return new BookingConfirmActivityModule_ProvidePaymentWidgetHandlerFactory(bookingConfirmActivityModule);
    }

    public static PaymentDpayWidgetHandler providePaymentWidgetHandler(BookingConfirmActivityModule bookingConfirmActivityModule) {
        return (PaymentDpayWidgetHandler) i.e(bookingConfirmActivityModule.providePaymentWidgetHandler());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentDpayWidgetHandler m138get() {
        return providePaymentWidgetHandler(this.module);
    }
}
