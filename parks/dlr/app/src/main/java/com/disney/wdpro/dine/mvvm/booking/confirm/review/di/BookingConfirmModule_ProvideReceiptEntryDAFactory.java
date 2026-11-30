package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.ReceiptEntryDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideReceiptEntryDAFactory implements e<c<?, ?>> {
    private final BookingConfirmModule module;
    private final j<ReceiptEntryDA> receiptEntryDAProvider;

    private BookingConfirmModule_ProvideReceiptEntryDAFactory(BookingConfirmModule bookingConfirmModule, j<ReceiptEntryDA> jVar) {
        this.module = bookingConfirmModule;
        this.receiptEntryDAProvider = jVar;
    }

    public static BookingConfirmModule_ProvideReceiptEntryDAFactory create(BookingConfirmModule bookingConfirmModule, j<ReceiptEntryDA> jVar) {
        return new BookingConfirmModule_ProvideReceiptEntryDAFactory(bookingConfirmModule, jVar);
    }

    public static c<?, ?> provideReceiptEntryDA(BookingConfirmModule bookingConfirmModule, ReceiptEntryDA receiptEntryDA) {
        return (c) i.e(bookingConfirmModule.provideReceiptEntryDA(receiptEntryDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m171get() {
        return provideReceiptEntryDA(this.module, (ReceiptEntryDA) this.receiptEntryDAProvider.get());
    }
}
