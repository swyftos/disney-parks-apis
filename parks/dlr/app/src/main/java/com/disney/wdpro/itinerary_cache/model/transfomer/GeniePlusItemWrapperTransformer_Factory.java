package com.disney.wdpro.itinerary_cache.model.transfomer;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class GeniePlusItemWrapperTransformer_Factory implements tk0.e<GeniePlusItemWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private GeniePlusItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static GeniePlusItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new GeniePlusItemWrapperTransformer_Factory(jVar);
    }

    public static GeniePlusItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new GeniePlusItemWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusItemWrapperTransformer m72get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
