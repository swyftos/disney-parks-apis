package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideGuestPoliciesDAFactory implements e<c<?, ?>> {
    private final j<GuestPoliciesDA> guestPoliciesDAProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideGuestPoliciesDAFactory(BookingConfirmModule bookingConfirmModule, j<GuestPoliciesDA> jVar) {
        this.module = bookingConfirmModule;
        this.guestPoliciesDAProvider = jVar;
    }

    public static BookingConfirmModule_ProvideGuestPoliciesDAFactory create(BookingConfirmModule bookingConfirmModule, j<GuestPoliciesDA> jVar) {
        return new BookingConfirmModule_ProvideGuestPoliciesDAFactory(bookingConfirmModule, jVar);
    }

    public static c<?, ?> provideGuestPoliciesDA(BookingConfirmModule bookingConfirmModule, GuestPoliciesDA guestPoliciesDA) {
        return (c) i.e(bookingConfirmModule.provideGuestPoliciesDA(guestPoliciesDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m166get() {
        return provideGuestPoliciesDA(this.module, (GuestPoliciesDA) this.guestPoliciesDAProvider.get());
    }
}
