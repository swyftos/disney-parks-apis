package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivityNavigator;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineSearchActivityModule_ProvidesBookingConfirmNavigatorFactory implements e<BookingConfirmNavigator> {
    private final DineSearchActivityModule module;
    private final j<BookingConfirmActivityNavigator> navigatorProvider;

    private DineSearchActivityModule_ProvidesBookingConfirmNavigatorFactory(DineSearchActivityModule dineSearchActivityModule, j<BookingConfirmActivityNavigator> jVar) {
        this.module = dineSearchActivityModule;
        this.navigatorProvider = jVar;
    }

    public static DineSearchActivityModule_ProvidesBookingConfirmNavigatorFactory create(DineSearchActivityModule dineSearchActivityModule, j<BookingConfirmActivityNavigator> jVar) {
        return new DineSearchActivityModule_ProvidesBookingConfirmNavigatorFactory(dineSearchActivityModule, jVar);
    }

    public static BookingConfirmNavigator providesBookingConfirmNavigator(DineSearchActivityModule dineSearchActivityModule, BookingConfirmActivityNavigator bookingConfirmActivityNavigator) {
        return (BookingConfirmNavigator) i.e(dineSearchActivityModule.providesBookingConfirmNavigator(bookingConfirmActivityNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingConfirmNavigator m200get() {
        return providesBookingConfirmNavigator(this.module, (BookingConfirmActivityNavigator) this.navigatorProvider.get());
    }
}
