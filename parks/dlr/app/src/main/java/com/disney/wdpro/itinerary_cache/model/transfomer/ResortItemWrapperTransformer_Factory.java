package com.disney.wdpro.itinerary_cache.model.transfomer;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ResortItemWrapperTransformer_Factory implements tk0.e<ResortItemWrapperTransformer> {
    private final j<AccommodationWrapperTransformer> accommodationWrapperTransformerProvider;
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private ResortItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar, j<AccommodationWrapperTransformer> jVar2) {
        this.guestWrapperTransformerProvider = jVar;
        this.accommodationWrapperTransformerProvider = jVar2;
    }

    public static ResortItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar, j<AccommodationWrapperTransformer> jVar2) {
        return new ResortItemWrapperTransformer_Factory(jVar, jVar2);
    }

    public static ResortItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer, AccommodationWrapperTransformer accommodationWrapperTransformer) {
        return new ResortItemWrapperTransformer(guestWrapperTransformer, accommodationWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortItemWrapperTransformer m80get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get(), (AccommodationWrapperTransformer) this.accommodationWrapperTransformerProvider.get());
    }
}
