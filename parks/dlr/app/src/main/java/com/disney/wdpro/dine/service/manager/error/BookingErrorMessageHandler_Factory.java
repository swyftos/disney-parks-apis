package com.disney.wdpro.dine.service.manager.error;

import android.content.Context;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingErrorMessageHandler_Factory implements e<BookingErrorMessageHandler> {
    private final j<Context> contextProvider;
    private final j<ErrorMessageProvider> errorMessageProvider;
    private final j<x> timeProvider;

    private BookingErrorMessageHandler_Factory(j<Context> jVar, j<x> jVar2, j<ErrorMessageProvider> jVar3) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.errorMessageProvider = jVar3;
    }

    public static BookingErrorMessageHandler_Factory create(j<Context> jVar, j<x> jVar2, j<ErrorMessageProvider> jVar3) {
        return new BookingErrorMessageHandler_Factory(jVar, jVar2, jVar3);
    }

    public static BookingErrorMessageHandler newInstance(Context context, x xVar, ErrorMessageProvider errorMessageProvider) {
        return new BookingErrorMessageHandler(context, xVar, errorMessageProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingErrorMessageHandler m471get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get(), (ErrorMessageProvider) this.errorMessageProvider.get());
    }
}
