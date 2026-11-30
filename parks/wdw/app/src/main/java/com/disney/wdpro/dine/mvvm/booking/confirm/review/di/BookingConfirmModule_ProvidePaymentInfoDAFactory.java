package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoAccessibilityDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class BookingConfirmModule_ProvidePaymentInfoDAFactory implements e<c<?, ?>> {
    private final j<PaymentInfoAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final BookingConfirmModule module;
    private final j<PaymentInfoDA> paymentInfoDAProvider;

    private BookingConfirmModule_ProvidePaymentInfoDAFactory(BookingConfirmModule bookingConfirmModule, j<PaymentInfoDA> jVar, j<PaymentInfoAccessibilityDA> jVar2) {
        this.module = bookingConfirmModule;
        this.paymentInfoDAProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static BookingConfirmModule_ProvidePaymentInfoDAFactory create(BookingConfirmModule bookingConfirmModule, j<PaymentInfoDA> jVar, j<PaymentInfoAccessibilityDA> jVar2) {
        return new BookingConfirmModule_ProvidePaymentInfoDAFactory(bookingConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> providePaymentInfoDA(BookingConfirmModule bookingConfirmModule, PaymentInfoDA paymentInfoDA, PaymentInfoAccessibilityDA paymentInfoAccessibilityDA) {
        return (c) i.e(bookingConfirmModule.providePaymentInfoDA(paymentInfoDA, paymentInfoAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m213get() {
        return providePaymentInfoDA(this.module, (PaymentInfoDA) this.paymentInfoDAProvider.get(), (PaymentInfoAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
