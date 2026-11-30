package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideTotalPaymentDAFactory implements e<c<?, ?>> {
    private final j<TotalPaymentAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<TotalPaymentDA> delegateAdapterProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideTotalPaymentDAFactory(BookingConfirmModule bookingConfirmModule, j<TotalPaymentDA> jVar, j<TotalPaymentAccessibilityDA> jVar2) {
        this.module = bookingConfirmModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static BookingConfirmModule_ProvideTotalPaymentDAFactory create(BookingConfirmModule bookingConfirmModule, j<TotalPaymentDA> jVar, j<TotalPaymentAccessibilityDA> jVar2) {
        return new BookingConfirmModule_ProvideTotalPaymentDAFactory(bookingConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideTotalPaymentDA(BookingConfirmModule bookingConfirmModule, TotalPaymentDA totalPaymentDA, TotalPaymentAccessibilityDA totalPaymentAccessibilityDA) {
        return (c) i.e(bookingConfirmModule.provideTotalPaymentDA(totalPaymentDA, totalPaymentAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m173get() {
        return provideTotalPaymentDA(this.module, (TotalPaymentDA) this.delegateAdapterProvider.get(), (TotalPaymentAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
