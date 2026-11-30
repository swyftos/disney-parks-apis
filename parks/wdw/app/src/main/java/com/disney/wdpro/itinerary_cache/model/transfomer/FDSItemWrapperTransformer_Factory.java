package com.disney.wdpro.itinerary_cache.model.transfomer;

import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class FDSItemWrapperTransformer_Factory implements jm0.e<FDSItemWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private FDSItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static FDSItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new FDSItemWrapperTransformer_Factory(jVar);
    }

    public static FDSItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new FDSItemWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FDSItemWrapperTransformer m69get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
