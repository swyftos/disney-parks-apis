package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayUtils;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayUtilsImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityModule_ProvidesPaymentDpayUtilsFactory implements e<PaymentDpayUtils> {
    private final j<PaymentDpayUtilsImpl> implProvider;
    private final BookingConfirmActivityModule module;

    private BookingConfirmActivityModule_ProvidesPaymentDpayUtilsFactory(BookingConfirmActivityModule bookingConfirmActivityModule, j<PaymentDpayUtilsImpl> jVar) {
        this.module = bookingConfirmActivityModule;
        this.implProvider = jVar;
    }

    public static BookingConfirmActivityModule_ProvidesPaymentDpayUtilsFactory create(BookingConfirmActivityModule bookingConfirmActivityModule, j<PaymentDpayUtilsImpl> jVar) {
        return new BookingConfirmActivityModule_ProvidesPaymentDpayUtilsFactory(bookingConfirmActivityModule, jVar);
    }

    public static PaymentDpayUtils providesPaymentDpayUtils(BookingConfirmActivityModule bookingConfirmActivityModule, PaymentDpayUtilsImpl paymentDpayUtilsImpl) {
        return (PaymentDpayUtils) i.e(bookingConfirmActivityModule.providesPaymentDpayUtils(paymentDpayUtilsImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentDpayUtils m141get() {
        return providesPaymentDpayUtils(this.module, (PaymentDpayUtilsImpl) this.implProvider.get());
    }
}
