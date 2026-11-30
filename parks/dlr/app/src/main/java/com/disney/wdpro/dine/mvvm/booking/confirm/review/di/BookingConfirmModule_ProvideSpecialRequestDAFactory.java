package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.SpecialRequestDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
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
    public c<?, ?> m172get() {
        return provideSpecialRequestDA(this.module, (SpecialRequestDA) this.specialRequestDAProvider.get());
    }
}
