package com.disney.wdpro.itinerary_cache.model.transfomer;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class NDREItemWrapperTransformer_Factory implements tk0.e<NDREItemWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private NDREItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static NDREItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new NDREItemWrapperTransformer_Factory(jVar);
    }

    public static NDREItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new NDREItemWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NDREItemWrapperTransformer m75get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
