package com.disney.wdpro.itinerary_cache.model.transfomer;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class FastPassItemWrapperTransformer_Factory implements tk0.e<FastPassItemWrapperTransformer> {
    private final j<GuestWrapperTransformer> guestWrapperTransformerProvider;

    private FastPassItemWrapperTransformer_Factory(j<GuestWrapperTransformer> jVar) {
        this.guestWrapperTransformerProvider = jVar;
    }

    public static FastPassItemWrapperTransformer_Factory create(j<GuestWrapperTransformer> jVar) {
        return new FastPassItemWrapperTransformer_Factory(jVar);
    }

    public static FastPassItemWrapperTransformer newInstance(GuestWrapperTransformer guestWrapperTransformer) {
        return new FastPassItemWrapperTransformer(guestWrapperTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FastPassItemWrapperTransformer m70get() {
        return newInstance((GuestWrapperTransformer) this.guestWrapperTransformerProvider.get());
    }
}
