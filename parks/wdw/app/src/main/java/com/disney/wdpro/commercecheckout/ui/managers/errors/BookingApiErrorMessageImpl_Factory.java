package com.disney.wdpro.commercecheckout.ui.managers.errors;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class BookingApiErrorMessageImpl_Factory implements e<BookingApiErrorMessageImpl> {
    private final j<ErrorMessageProvider> errorMessageProvider;

    private BookingApiErrorMessageImpl_Factory(j<ErrorMessageProvider> jVar) {
        this.errorMessageProvider = jVar;
    }

    public static BookingApiErrorMessageImpl_Factory create(j<ErrorMessageProvider> jVar) {
        return new BookingApiErrorMessageImpl_Factory(jVar);
    }

    public static BookingApiErrorMessageImpl newInstance(ErrorMessageProvider errorMessageProvider) {
        return new BookingApiErrorMessageImpl(errorMessageProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingApiErrorMessageImpl m80get() {
        return newInstance((ErrorMessageProvider) this.errorMessageProvider.get());
    }
}
