package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideAddOnSummaryHeaderDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryHeaderAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryHeaderDA> addOnSummaryHeaderDAProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideAddOnSummaryHeaderDAFactory(BookingConfirmModule bookingConfirmModule, j<AddOnSummaryHeaderDA> jVar, j<AddOnSummaryHeaderAccessibilityDA> jVar2) {
        this.module = bookingConfirmModule;
        this.addOnSummaryHeaderDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static BookingConfirmModule_ProvideAddOnSummaryHeaderDAFactory create(BookingConfirmModule bookingConfirmModule, j<AddOnSummaryHeaderDA> jVar, j<AddOnSummaryHeaderAccessibilityDA> jVar2) {
        return new BookingConfirmModule_ProvideAddOnSummaryHeaderDAFactory(bookingConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryHeaderDA(BookingConfirmModule bookingConfirmModule, AddOnSummaryHeaderDA addOnSummaryHeaderDA, AddOnSummaryHeaderAccessibilityDA addOnSummaryHeaderAccessibilityDA) {
        return (c) i.e(bookingConfirmModule.provideAddOnSummaryHeaderDA(addOnSummaryHeaderDA, addOnSummaryHeaderAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m156get() {
        return provideAddOnSummaryHeaderDA(this.module, (AddOnSummaryHeaderDA) this.addOnSummaryHeaderDAProvider.get(), (AddOnSummaryHeaderAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
