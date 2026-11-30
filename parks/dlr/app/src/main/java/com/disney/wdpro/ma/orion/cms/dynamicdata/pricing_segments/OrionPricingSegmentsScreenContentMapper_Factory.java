package com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPricingSegmentsScreenContentMapper_Factory implements e<OrionPricingSegmentsScreenContentMapper> {

    private static final class InstanceHolder {
        static final OrionPricingSegmentsScreenContentMapper_Factory INSTANCE = new OrionPricingSegmentsScreenContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionPricingSegmentsScreenContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionPricingSegmentsScreenContentMapper newInstance() {
        return new OrionPricingSegmentsScreenContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPricingSegmentsScreenContentMapper m217get() {
        return newInstance();
    }
}
