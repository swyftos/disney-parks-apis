package com.disney.wdpro.itinerary_cache.model.transfomer;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DlrResortItemWrapperTransformer_Factory implements tk0.e<DlrResortItemWrapperTransformer> {
    private final j<DlrAccommodationWrapperTransformer> accommodationWrapperTransformerProvider;
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private DlrResortItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar, j<DlrAccommodationWrapperTransformer> jVar2) {
        this.guestWrapperTransformerProvider = jVar;
        this.accommodationWrapperTransformerProvider = jVar2;
    }

    public static DlrResortItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar, j<DlrAccommodationWrapperTransformer> jVar2) {
        return new DlrResortItemWrapperTransformer_Factory(jVar, jVar2);
    }

    public static DlrResortItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer, DlrAccommodationWrapperTransformer dlrAccommodationWrapperTransformer) {
        return new DlrResortItemWrapperTransformer(guestWrapperTransformer, dlrAccommodationWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DlrResortItemWrapperTransformer m68get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get(), (DlrAccommodationWrapperTransformer) this.accommodationWrapperTransformerProvider.get());
    }
}
