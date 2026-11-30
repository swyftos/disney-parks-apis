package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.SpecialRequestDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class BookingConfirmModule_ProvideSpecialRequestDAFactory implements e<c<?, ?>> {
    private final BookingConfirmModule module;
    private final j<SpecialRequestDA> specialRequestDAProvider;

    private BookingConfirmModule_ProvideSpecialRequestDAFactory(BookingConfirmModule bookingConfirmModule, j<SpecialRequestDA> jVar) {
        this.module = bookingConfirmModule;
        this.specialRequestDAProvider = jVar;
    }

    public static BookingConfirmModule_ProvideSpecialRequestDAFactory create(BookingConfirmModule bookingConfirmModule, j<SpecialRequestDA> jVar) {
        return new BookingConfirmModule_ProvideSpecialRequestDAFactory(bookingConfirmModule, jVar);
    }

    public static c<?, ?> provideSpecialRequestDA(BookingConfirmModule bookingConfirmModule, SpecialRequestDA specialRequestDA) {
        return (c) i.e(bookingConfirmModule.provideSpecialRequestDA(specialRequestDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m215get() {
        return provideSpecialRequestDA(this.module, (SpecialRequestDA) this.specialRequestDAProvider.get());
    }
}
