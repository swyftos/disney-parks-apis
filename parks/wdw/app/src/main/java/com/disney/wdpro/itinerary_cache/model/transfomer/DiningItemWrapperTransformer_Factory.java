package com.disney.wdpro.itinerary_cache.model.transfomer;

import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class DiningItemWrapperTransformer_Factory implements jm0.e<DiningItemWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private DiningItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static DiningItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new DiningItemWrapperTransformer_Factory(jVar);
    }

    public static DiningItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new DiningItemWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningItemWrapperTransformer m66get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
