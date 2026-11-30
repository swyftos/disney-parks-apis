package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.managers.errors.BookingApiErrorMessage;
import com.disney.wdpro.commercecheckout.ui.managers.errors.BookingApiErrorMessageImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class CheckoutActivityModule_ProvideBookingApiErrorMessageFactory implements e<BookingApiErrorMessage> {
    private final j<BookingApiErrorMessageImpl> bookingApiErrorMessageProvider;
    private final CheckoutActivityModule module;

    private CheckoutActivityModule_ProvideBookingApiErrorMessageFactory(CheckoutActivityModule checkoutActivityModule, j<BookingApiErrorMessageImpl> jVar) {
        this.module = checkoutActivityModule;
        this.bookingApiErrorMessageProvider = jVar;
    }

    public static CheckoutActivityModule_ProvideBookingApiErrorMessageFactory create(CheckoutActivityModule checkoutActivityModule, j<BookingApiErrorMessageImpl> jVar) {
        return new CheckoutActivityModule_ProvideBookingApiErrorMessageFactory(checkoutActivityModule, jVar);
    }

    public static BookingApiErrorMessage provideBookingApiErrorMessage(CheckoutActivityModule checkoutActivityModule, BookingApiErrorMessageImpl bookingApiErrorMessageImpl) {
        return (BookingApiErrorMessage) i.e(checkoutActivityModule.provideBookingApiErrorMessage(bookingApiErrorMessageImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingApiErrorMessage m45get() {
        return provideBookingApiErrorMessage(this.module, (BookingApiErrorMessageImpl) this.bookingApiErrorMessageProvider.get());
    }
}
