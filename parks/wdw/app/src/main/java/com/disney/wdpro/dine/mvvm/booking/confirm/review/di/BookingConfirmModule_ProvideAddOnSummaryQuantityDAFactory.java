package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class BookingConfirmModule_ProvideAddOnSummaryQuantityDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductQuantityDA> addOnSummaryProductQuantityDAProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideAddOnSummaryQuantityDAFactory(BookingConfirmModule bookingConfirmModule, j<AddOnSummaryProductQuantityDA> jVar) {
        this.module = bookingConfirmModule;
        this.addOnSummaryProductQuantityDAProvider = jVar;
    }

    public static BookingConfirmModule_ProvideAddOnSummaryQuantityDAFactory create(BookingConfirmModule bookingConfirmModule, j<AddOnSummaryProductQuantityDA> jVar) {
        return new BookingConfirmModule_ProvideAddOnSummaryQuantityDAFactory(bookingConfirmModule, jVar);
    }

    public static c<?, ?> provideAddOnSummaryQuantityDA(BookingConfirmModule bookingConfirmModule, AddOnSummaryProductQuantityDA addOnSummaryProductQuantityDA) {
        return (c) i.e(bookingConfirmModule.provideAddOnSummaryQuantityDA(addOnSummaryProductQuantityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m202get() {
        return provideAddOnSummaryQuantityDA(this.module, (AddOnSummaryProductQuantityDA) this.addOnSummaryProductQuantityDAProvider.get());
    }
}
