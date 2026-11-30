package com.disney.wdpro.itinerary_cache.model.transfomer;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class GuestWrapperTransformer_Factory implements tk0.e<GuestWrapperTransformer> {

    private static final class InstanceHolder {
        static final GuestWrapperTransformer_Factory INSTANCE = new GuestWrapperTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static GuestWrapperTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GuestWrapperTransformer newInstance() {
        return new GuestWrapperTransformer();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestWrapperTransformer m73get() {
        return newInstance();
    }
}
