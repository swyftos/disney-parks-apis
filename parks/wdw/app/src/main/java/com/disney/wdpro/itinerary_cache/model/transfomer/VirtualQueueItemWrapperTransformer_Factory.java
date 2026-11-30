package com.disney.wdpro.itinerary_cache.model.transfomer;

import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualQueueItemWrapperTransformer_Factory implements jm0.e<VirtualQueueItemWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private VirtualQueueItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static VirtualQueueItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new VirtualQueueItemWrapperTransformer_Factory(jVar);
    }

    public static VirtualQueueItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new VirtualQueueItemWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueItemWrapperTransformer m81get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
