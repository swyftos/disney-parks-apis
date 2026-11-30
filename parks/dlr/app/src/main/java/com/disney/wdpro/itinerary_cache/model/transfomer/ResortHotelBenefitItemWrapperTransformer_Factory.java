package com.disney.wdpro.itinerary_cache.model.transfomer;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ResortHotelBenefitItemWrapperTransformer_Factory implements tk0.e<ResortHotelBenefitItemWrapperTransformer> {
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
