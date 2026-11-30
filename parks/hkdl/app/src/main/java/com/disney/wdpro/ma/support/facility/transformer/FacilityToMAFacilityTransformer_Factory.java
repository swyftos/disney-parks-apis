package com.disney.wdpro.ma.support.facility.transformer;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class FacilityToMAFacilityTransformer_Factory implements e<FacilityToMAFacilityTransformer> {

    private static final class InstanceHolder {
        static final FacilityToMAFacilityTransformer_Factory INSTANCE = new FacilityToMAFacilityTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static FacilityToMAFacilityTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FacilityToMAFacilityTransformer newInstance() {
        return new FacilityToMAFacilityTransformer();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityToMAFacilityTransformer m13get() {
        return newInstance();
    }
}
