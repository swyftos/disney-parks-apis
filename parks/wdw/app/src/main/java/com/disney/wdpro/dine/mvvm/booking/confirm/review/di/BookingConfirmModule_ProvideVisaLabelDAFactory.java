package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.VisaLabelDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class BookingConfirmModule_ProvideVisaLabelDAFactory implements e<c<?, ?>> {
    private final BookingConfirmModule module;
    private final j<VisaLabelDA> visaLabelDAProvider;

    private BookingConfirmModule_ProvideVisaLabelDAFactory(BookingConfirmModule bookingConfirmModule, j<VisaLabelDA> jVar) {
        this.module = bookingConfirmModule;
        this.visaLabelDAProvider = jVar;
    }

    public static BookingConfirmModule_ProvideVisaLabelDAFactory create(BookingConfirmModule bookingConfirmModule, j<VisaLabelDA> jVar) {
        return new BookingConfirmModule_ProvideVisaLabelDAFactory(bookingConfirmModule, jVar);
    }

    public static c<?, ?> provideVisaLabelDA(BookingConfirmModule bookingConfirmModule, VisaLabelDA visaLabelDA) {
        return (c) i.e(bookingConfirmModule.provideVisaLabelDA(visaLabelDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m217get() {
        return provideVisaLabelDA(this.module, (VisaLabelDA) this.visaLabelDAProvider.get());
    }
}
