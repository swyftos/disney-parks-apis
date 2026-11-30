package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes33.dex */
public final class BookingConfirmModule_ProvideConflictItemDAFactory implements e<c<?, ?>> {
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideConflictItemDAFactory(BookingConfirmModule bookingConfirmModule) {
        this.module = bookingConfirmModule;
    }

    public static BookingConfirmModule_ProvideConflictItemDAFactory create(BookingConfirmModule bookingConfirmModule) {
        return new BookingConfirmModule_ProvideConflictItemDAFactory(bookingConfirmModule);
    }

    public static c<?, ?> provideConflictItemDA(BookingConfirmModule bookingConfirmModule) {
        return (c) i.e(bookingConfirmModule.provideConflictItemDA());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m203get() {
        return provideConflictItemDA(this.module);
    }
}
