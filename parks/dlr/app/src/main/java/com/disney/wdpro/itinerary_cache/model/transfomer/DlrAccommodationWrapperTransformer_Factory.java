package com.disney.wdpro.itinerary_cache.model.transfomer;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DlrAccommodationWrapperTransformer_Factory implements tk0.e<DlrAccommodationWrapperTransformer> {

    private static final class InstanceHolder {
        static final DlrAccommodationWrapperTransformer_Factory INSTANCE = new DlrAccommodationWrapperTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static DlrAccommodationWrapperTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DlrAccommodationWrapperTransformer newInstance() {
        return new DlrAccommodationWrapperTransformer();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DlrAccommodationWrapperTransformer m67get() {
        return newInstance();
    }
}
