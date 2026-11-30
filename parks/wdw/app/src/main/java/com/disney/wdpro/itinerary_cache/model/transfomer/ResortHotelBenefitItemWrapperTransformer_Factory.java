package com.disney.wdpro.itinerary_cache.model.transfomer;

import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class ResortHotelBenefitItemWrapperTransformer_Factory implements jm0.e<ResortHotelBenefitItemWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private ResortHotelBenefitItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static ResortHotelBenefitItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new ResortHotelBenefitItemWrapperTransformer_Factory(jVar);
    }

    public static ResortHotelBenefitItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new ResortHotelBenefitItemWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortHotelBenefitItemWrapperTransformer m79get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
