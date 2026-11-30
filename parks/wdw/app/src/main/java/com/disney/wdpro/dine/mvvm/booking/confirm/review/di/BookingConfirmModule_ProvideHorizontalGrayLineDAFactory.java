package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public c<?, ?> m211get() {
        return provideHorizontalGrayLineDA(this.module, (HorizontalGrayLineDA) this.horizontalGrayLineDAProvider.get());
    }
}
