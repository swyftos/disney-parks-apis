package com.disney.wdpro.commercecheckout.ui.handlers;

import com.disney.wdpro.commercecheckout.ui.handlers.errors.BookingErrorMessageHandlerFactory;
import com.disney.wdpro.commercecheckout.ui.managers.errors.BookingApiErrorMessage;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingErrorMessageHandler_Factory implements e<BookingErrorMessageHandler> {
    private final j<BookingApiErrorMessage> bookingApiErrorMessageProvider;
    private final j<BookingErrorMessageHandlerFactory> factoryProvider;

    private BookingErrorMessageHandler_Factory(j<BookingApiErrorMessage> jVar, j<BookingErrorMessageHandlerFactory> jVar2) {
        this.bookingApiErrorMessageProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static BookingErrorMessageHandler_Factory create(j<BookingApiErrorMessage> jVar, j<BookingErrorMessageHandlerFactory> jVar2) {
        return new BookingErrorMessageHandler_Factory(jVar, jVar2);
    }

    public static BookingErrorMessageHandler newInstance(BookingApiErrorMessage bookingApiErrorMessage, BookingErrorMessageHandlerFactory bookingErrorMessageHandlerFactory) {
        return new BookingErrorMessageHandler(bookingApiErrorMessage, bookingErrorMessageHandlerFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingErrorMessageHandler m31get() {
        return newInstance((BookingApiErrorMessage) this.bookingApiErrorMessageProvider.get(), (BookingErrorMessageHandlerFactory) this.factoryProvider.get());
    }
}
