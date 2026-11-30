package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.HeaderWithDescriptionDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideHeaderWithDescriptionDAFactory implements e<c<?, ?>> {
    private final j<HeaderWithDescriptionDA> headerWithDescriptionDAProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideHeaderWithDescriptionDAFactory(BookingConfirmModule bookingConfirmModule, j<HeaderWithDescriptionDA> jVar) {
        this.module = bookingConfirmModule;
        this.headerWithDescriptionDAProvider = jVar;
    }

    public static BookingConfirmModule_ProvideHeaderWithDescriptionDAFactory create(BookingConfirmModule bookingConfirmModule, j<HeaderWithDescriptionDA> jVar) {
        return new BookingConfirmModule_ProvideHeaderWithDescriptionDAFactory(bookingConfirmModule, jVar);
    }

    public static c<?, ?> provideHeaderWithDescriptionDA(BookingConfirmModule bookingConfirmModule, HeaderWithDescriptionDA headerWithDescriptionDA) {
        return (c) i.e(bookingConfirmModule.provideHeaderWithDescriptionDA(headerWithDescriptionDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m167get() {
        return provideHeaderWithDescriptionDA(this.module, (HeaderWithDescriptionDA) this.headerWithDescriptionDAProvider.get());
    }
}
