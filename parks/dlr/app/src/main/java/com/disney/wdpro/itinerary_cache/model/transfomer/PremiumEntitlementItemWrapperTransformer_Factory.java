package com.disney.wdpro.itinerary_cache.model.transfomer;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class PremiumEntitlementItemWrapperTransformer_Factory implements tk0.e<PremiumEntitlementItemWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private PremiumEntitlementItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static PremiumEntitlementItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new PremiumEntitlementItemWrapperTransformer_Factory(jVar);
    }

    public static PremiumEntitlementItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new PremiumEntitlementItemWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PremiumEntitlementItemWrapperTransformer m78get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
