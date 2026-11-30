package com.disney.wdpro.itinerary_cache.model.transfomer;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LineEntitlementItemWrapperTransformer_Factory implements tk0.e<LineEntitlementItemWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private LineEntitlementItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static LineEntitlementItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new LineEntitlementItemWrapperTransformer_Factory(jVar);
    }

    public static LineEntitlementItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new LineEntitlementItemWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LineEntitlementItemWrapperTransformer m74get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
