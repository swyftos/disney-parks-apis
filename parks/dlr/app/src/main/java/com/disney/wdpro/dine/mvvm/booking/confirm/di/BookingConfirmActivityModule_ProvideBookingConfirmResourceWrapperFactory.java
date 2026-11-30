package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityModule_ProvideBookingConfirmResourceWrapperFactory implements e<BookingConfirmResourceWrapper> {
    private final j<BookingConfirmResourceWrapperImpl> implProvider;
    private final BookingConfirmActivityModule module;

    private BookingConfirmActivityModule_ProvideBookingConfirmResourceWrapperFactory(BookingConfirmActivityModule bookingConfirmActivityModule, j<BookingConfirmResourceWrapperImpl> jVar) {
        this.module = bookingConfirmActivityModule;
        this.implProvider = jVar;
    }

    public static BookingConfirmActivityModule_ProvideBookingConfirmResourceWrapperFactory create(BookingConfirmActivityModule bookingConfirmActivityModule, j<BookingConfirmResourceWrapperImpl> jVar) {
        return new BookingConfirmActivityModule_ProvideBookingConfirmResourceWrapperFactory(bookingConfirmActivityModule, jVar);
    }

    public static BookingConfirmResourceWrapper provideBookingConfirmResourceWrapper(BookingConfirmActivityModule bookingConfirmActivityModule, BookingConfirmResourceWrapperImpl bookingConfirmResourceWrapperImpl) {
        return (BookingConfirmResourceWrapper) i.e(bookingConfirmActivityModule.provideBookingConfirmResourceWrapper(bookingConfirmResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingConfirmResourceWrapper m134get() {
        return provideBookingConfirmResourceWrapper(this.module, (BookingConfirmResourceWrapperImpl) this.implProvider.get());
    }
}
