package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.FacilityDetailsAccessibilityDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideFacilityDetailsDAFactory implements e<c<?, ?>> {
    private final j<FacilityDetailsAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<FacilityDetailsDA> delegateAdapterProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideFacilityDetailsDAFactory(BookingConfirmModule bookingConfirmModule, j<FacilityDetailsDA> jVar, j<FacilityDetailsAccessibilityDA> jVar2) {
        this.module = bookingConfirmModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static BookingConfirmModule_ProvideFacilityDetailsDAFactory create(BookingConfirmModule bookingConfirmModule, j<FacilityDetailsDA> jVar, j<FacilityDetailsAccessibilityDA> jVar2) {
        return new BookingConfirmModule_ProvideFacilityDetailsDAFactory(bookingConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideFacilityDetailsDA(BookingConfirmModule bookingConfirmModule, FacilityDetailsDA facilityDetailsDA, FacilityDetailsAccessibilityDA facilityDetailsAccessibilityDA) {
        return (c) i.e(bookingConfirmModule.provideFacilityDetailsDA(facilityDetailsDA, facilityDetailsAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m165get() {
        return provideFacilityDetailsDA(this.module, (FacilityDetailsDA) this.delegateAdapterProvider.get(), (FacilityDetailsAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
