package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideAddOnSummaryItemHeaderDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductHeaderAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryProductHeaderDA> addOnSummaryProductHeaderDAProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideAddOnSummaryItemHeaderDAFactory(BookingConfirmModule bookingConfirmModule, j<AddOnSummaryProductHeaderDA> jVar, j<AddOnSummaryProductHeaderAccessibilityDA> jVar2) {
        this.module = bookingConfirmModule;
        this.addOnSummaryProductHeaderDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static BookingConfirmModule_ProvideAddOnSummaryItemHeaderDAFactory create(BookingConfirmModule bookingConfirmModule, j<AddOnSummaryProductHeaderDA> jVar, j<AddOnSummaryProductHeaderAccessibilityDA> jVar2) {
        return new BookingConfirmModule_ProvideAddOnSummaryItemHeaderDAFactory(bookingConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryItemHeaderDA(BookingConfirmModule bookingConfirmModule, AddOnSummaryProductHeaderDA addOnSummaryProductHeaderDA, AddOnSummaryProductHeaderAccessibilityDA addOnSummaryProductHeaderAccessibilityDA) {
        return (c) i.e(bookingConfirmModule.provideAddOnSummaryItemHeaderDA(addOnSummaryProductHeaderDA, addOnSummaryProductHeaderAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m158get() {
        return provideAddOnSummaryItemHeaderDA(this.module, (AddOnSummaryProductHeaderDA) this.addOnSummaryProductHeaderDAProvider.get(), (AddOnSummaryProductHeaderAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
