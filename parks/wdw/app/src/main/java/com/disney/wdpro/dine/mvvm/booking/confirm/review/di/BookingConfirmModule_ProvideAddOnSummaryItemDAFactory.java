package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class BookingConfirmModule_ProvideAddOnSummaryItemDAFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryProductAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnSummaryProductDA> addOnSummaryProductDAProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideAddOnSummaryItemDAFactory(BookingConfirmModule bookingConfirmModule, j<AddOnSummaryProductDA> jVar, j<AddOnSummaryProductAccessibilityDA> jVar2) {
        this.module = bookingConfirmModule;
        this.addOnSummaryProductDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static BookingConfirmModule_ProvideAddOnSummaryItemDAFactory create(BookingConfirmModule bookingConfirmModule, j<AddOnSummaryProductDA> jVar, j<AddOnSummaryProductAccessibilityDA> jVar2) {
        return new BookingConfirmModule_ProvideAddOnSummaryItemDAFactory(bookingConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryItemDA(BookingConfirmModule bookingConfirmModule, AddOnSummaryProductDA addOnSummaryProductDA, AddOnSummaryProductAccessibilityDA addOnSummaryProductAccessibilityDA) {
        return (c) i.e(bookingConfirmModule.provideAddOnSummaryItemDA(addOnSummaryProductDA, addOnSummaryProductAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m200get() {
        return provideAddOnSummaryItemDA(this.module, (AddOnSummaryProductDA) this.addOnSummaryProductDAProvider.get(), (AddOnSummaryProductAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
