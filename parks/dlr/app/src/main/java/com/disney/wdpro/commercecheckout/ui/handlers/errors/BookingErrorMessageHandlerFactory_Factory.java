package com.disney.wdpro.commercecheckout.ui.handlers.errors;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingErrorMessageHandlerFactory_Factory implements e<BookingErrorMessageHandlerFactory> {

    private static final class InstanceHolder {
        static final BookingErrorMessageHandlerFactory_Factory INSTANCE = new BookingErrorMessageHandlerFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static BookingErrorMessageHandlerFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BookingErrorMessageHandlerFactory newInstance() {
        return new BookingErrorMessageHandlerFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingErrorMessageHandlerFactory m33get() {
        return newInstance();
    }
}
