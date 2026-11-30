package com.disney.wdpro.itinerary_cache.model.transfomer;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class AccommodationWrapperTransformer_Factory implements tk0.e<AccommodationWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private AccommodationWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static AccommodationWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new AccommodationWrapperTransformer_Factory(jVar);
    }

    public static AccommodationWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new AccommodationWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AccommodationWrapperTransformer m65get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
