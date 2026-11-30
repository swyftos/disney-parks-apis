package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivityNavigator;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityModule_ProvidesBookingConfirmNavigatorFactory implements e<BookingConfirmNavigator> {
    private final BookingConfirmActivityModule module;
    private final j<BookingConfirmActivityNavigator> navigatorProvider;

    private BookingConfirmActivityModule_ProvidesBookingConfirmNavigatorFactory(BookingConfirmActivityModule bookingConfirmActivityModule, j<BookingConfirmActivityNavigator> jVar) {
        this.module = bookingConfirmActivityModule;
        this.navigatorProvider = jVar;
    }

    public static BookingConfirmActivityModule_ProvidesBookingConfirmNavigatorFactory create(BookingConfirmActivityModule bookingConfirmActivityModule, j<BookingConfirmActivityNavigator> jVar) {
        return new BookingConfirmActivityModule_ProvidesBookingConfirmNavigatorFactory(bookingConfirmActivityModule, jVar);
    }

    public static BookingConfirmNavigator providesBookingConfirmNavigator(BookingConfirmActivityModule bookingConfirmActivityModule, BookingConfirmActivityNavigator bookingConfirmActivityNavigator) {
        return (BookingConfirmNavigator) i.e(bookingConfirmActivityModule.providesBookingConfirmNavigator(bookingConfirmActivityNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingConfirmNavigator m140get() {
        return providesBookingConfirmNavigator(this.module, (BookingConfirmActivityNavigator) this.navigatorProvider.get());
    }
}
