package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideHorizontalGrayLineDAFactory implements e<c<?, ?>> {
    private final j<HorizontalGrayLineDA> horizontalGrayLineDAProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideHorizontalGrayLineDAFactory(BookingConfirmModule bookingConfirmModule, j<HorizontalGrayLineDA> jVar) {
        this.module = bookingConfirmModule;
        this.horizontalGrayLineDAProvider = jVar;
    }

    public static BookingConfirmModule_ProvideHorizontalGrayLineDAFactory create(BookingConfirmModule bookingConfirmModule, j<HorizontalGrayLineDA> jVar) {
        return new BookingConfirmModule_ProvideHorizontalGrayLineDAFactory(bookingConfirmModule, jVar);
    }

    public static c<?, ?> provideHorizontalGrayLineDA(BookingConfirmModule bookingConfirmModule, HorizontalGrayLineDA horizontalGrayLineDA) {
        return (c) i.e(bookingConfirmModule.provideHorizontalGrayLineDA(horizontalGrayLineDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m168get() {
        return provideHorizontalGrayLineDA(this.module, (HorizontalGrayLineDA) this.horizontalGrayLineDAProvider.get());
    }
}
