package com.disney.wdpro.ma.orion.ui.review.flex.booking.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexReviewBookingModule_ProvideCallingClassFactory implements e<String> {
    private final OrionFlexReviewBookingModule module;

    private OrionFlexReviewBookingModule_ProvideCallingClassFactory(OrionFlexReviewBookingModule orionFlexReviewBookingModule) {
        this.module = orionFlexReviewBookingModule;
    }

    public static OrionFlexReviewBookingModule_ProvideCallingClassFactory create(OrionFlexReviewBookingModule orionFlexReviewBookingModule) {
        return new OrionFlexReviewBookingModule_ProvideCallingClassFactory(orionFlexReviewBookingModule);
    }

    public static String provideCallingClass(OrionFlexReviewBookingModule orionFlexReviewBookingModule) {
        return (String) i.e(orionFlexReviewBookingModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
