package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideDineDateDAFactory implements e<c<?, ?>> {
    private final j<ReservationDateAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<ReservationDateDA> delegateAdapterProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideDineDateDAFactory(BookingConfirmModule bookingConfirmModule, j<ReservationDateDA> jVar, j<ReservationDateAccessibilityDA> jVar2) {
        this.module = bookingConfirmModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static BookingConfirmModule_ProvideDineDateDAFactory create(BookingConfirmModule bookingConfirmModule, j<ReservationDateDA> jVar, j<ReservationDateAccessibilityDA> jVar2) {
        return new BookingConfirmModule_ProvideDineDateDAFactory(bookingConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideDineDateDA(BookingConfirmModule bookingConfirmModule, ReservationDateDA reservationDateDA, ReservationDateAccessibilityDA reservationDateAccessibilityDA) {
        return (c) i.e(bookingConfirmModule.provideDineDateDA(reservationDateDA, reservationDateAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m162get() {
        return provideDineDateDA(this.module, (ReservationDateDA) this.delegateAdapterProvider.get(), (ReservationDateAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
