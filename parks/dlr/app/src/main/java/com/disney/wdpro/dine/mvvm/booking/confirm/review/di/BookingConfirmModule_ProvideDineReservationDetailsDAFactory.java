package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideDineReservationDetailsDAFactory implements e<c<?, ?>> {
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideDineReservationDetailsDAFactory(BookingConfirmModule bookingConfirmModule) {
        this.module = bookingConfirmModule;
    }

    public static BookingConfirmModule_ProvideDineReservationDetailsDAFactory create(BookingConfirmModule bookingConfirmModule) {
        return new BookingConfirmModule_ProvideDineReservationDetailsDAFactory(bookingConfirmModule);
    }

    public static c<?, ?> provideDineReservationDetailsDA(BookingConfirmModule bookingConfirmModule) {
        return (c) i.e(bookingConfirmModule.provideDineReservationDetailsDA());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m164get() {
        return provideDineReservationDetailsDA(this.module);
    }
}
