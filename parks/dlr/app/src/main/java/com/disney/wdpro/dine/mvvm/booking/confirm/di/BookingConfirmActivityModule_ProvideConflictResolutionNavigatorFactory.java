package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.BookingFlowNavigator;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityModule_ProvideConflictResolutionNavigatorFactory implements e<ConflictResolutionNavigator> {
    private final j<BookingFlowNavigator> bookingFlowNavigatorProvider;
    private final BookingConfirmActivityModule module;

    private BookingConfirmActivityModule_ProvideConflictResolutionNavigatorFactory(BookingConfirmActivityModule bookingConfirmActivityModule, j<BookingFlowNavigator> jVar) {
        this.module = bookingConfirmActivityModule;
        this.bookingFlowNavigatorProvider = jVar;
    }

    public static BookingConfirmActivityModule_ProvideConflictResolutionNavigatorFactory create(BookingConfirmActivityModule bookingConfirmActivityModule, j<BookingFlowNavigator> jVar) {
        return new BookingConfirmActivityModule_ProvideConflictResolutionNavigatorFactory(bookingConfirmActivityModule, jVar);
    }

    public static ConflictResolutionNavigator provideConflictResolutionNavigator(BookingConfirmActivityModule bookingConfirmActivityModule, BookingFlowNavigator bookingFlowNavigator) {
        return (ConflictResolutionNavigator) i.e(bookingConfirmActivityModule.provideConflictResolutionNavigator(bookingFlowNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictResolutionNavigator m135get() {
        return provideConflictResolutionNavigator(this.module, (BookingFlowNavigator) this.bookingFlowNavigatorProvider.get());
    }
}
