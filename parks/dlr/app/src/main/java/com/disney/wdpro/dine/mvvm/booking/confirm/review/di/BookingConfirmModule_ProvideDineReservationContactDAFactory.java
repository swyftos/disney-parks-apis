package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideDineReservationContactDAFactory implements e<c<?, ?>> {
    private final j<ReservationContactAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final BookingConfirmModule module;
    private final j<ReservationContactDA> reservationContactDAProvider;

    private BookingConfirmModule_ProvideDineReservationContactDAFactory(BookingConfirmModule bookingConfirmModule, j<ReservationContactDA> jVar, j<ReservationContactAccessibilityDA> jVar2) {
        this.module = bookingConfirmModule;
        this.reservationContactDAProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static BookingConfirmModule_ProvideDineReservationContactDAFactory create(BookingConfirmModule bookingConfirmModule, j<ReservationContactDA> jVar, j<ReservationContactAccessibilityDA> jVar2) {
        return new BookingConfirmModule_ProvideDineReservationContactDAFactory(bookingConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideDineReservationContactDA(BookingConfirmModule bookingConfirmModule, ReservationContactDA reservationContactDA, ReservationContactAccessibilityDA reservationContactAccessibilityDA) {
        return (c) i.e(bookingConfirmModule.provideDineReservationContactDA(reservationContactDA, reservationContactAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m163get() {
        return provideDineReservationContactDA(this.module, (ReservationContactDA) this.reservationContactDAProvider.get(), (ReservationContactAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
