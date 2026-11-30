package com.disney.wdpro.itinerary_cache.model.transfomer;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class NonBookableItemWrapperTransformer_Factory implements tk0.e<NonBookableItemWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private NonBookableItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static NonBookableItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new NonBookableItemWrapperTransformer_Factory(jVar);
    }

    public static NonBookableItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new NonBookableItemWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NonBookableItemWrapperTransformer m76get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
