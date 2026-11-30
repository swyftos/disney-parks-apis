package com.disney.wdpro.itinerary_cache.model.transfomer;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class FlexEntitlementItemWrapperTransformer_Factory implements tk0.e<FlexEntitlementItemWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private FlexEntitlementItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static FlexEntitlementItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new FlexEntitlementItemWrapperTransformer_Factory(jVar);
    }

    public static FlexEntitlementItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new FlexEntitlementItemWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlexEntitlementItemWrapperTransformer m71get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
