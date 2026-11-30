package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmViewModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactDA;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_Companion_ProvideDineReservationContactDAInputListenerFactory implements e<ReservationContactDA.InputDataChangeListener> {
    private final j<k<BookingConfirmViewModel>> factoryProvider;
    private final j<BookingConfirmFragment> fragmentProvider;

    private BookingConfirmModule_Companion_ProvideDineReservationContactDAInputListenerFactory(j<BookingConfirmFragment> jVar, j<k<BookingConfirmViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static BookingConfirmModule_Companion_ProvideDineReservationContactDAInputListenerFactory create(j<BookingConfirmFragment> jVar, j<k<BookingConfirmViewModel>> jVar2) {
        return new BookingConfirmModule_Companion_ProvideDineReservationContactDAInputListenerFactory(jVar, jVar2);
    }

    public static ReservationContactDA.InputDataChangeListener provideDineReservationContactDAInputListener(BookingConfirmFragment bookingConfirmFragment, k<BookingConfirmViewModel> kVar) {
        return (ReservationContactDA.InputDataChangeListener) i.e(BookingConfirmModule.INSTANCE.provideDineReservationContactDAInputListener(bookingConfirmFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationContactDA.InputDataChangeListener m151get() {
        return provideDineReservationContactDAInputListener((BookingConfirmFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
