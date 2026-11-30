package com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.product_string_providers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPricingSegmentsScreenProductStringProvider_Factory implements e<OrionPricingSegmentsScreenProductStringProvider> {

    private static final class InstanceHolder {
        static final OrionPricingSegmentsScreenProductStringProvider_Factory INSTANCE = new OrionPricingSegmentsScreenProductStringProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionPricingSegmentsScreenProductStringProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionPricingSegmentsScreenProductStringProvider newInstance() {
        return new OrionPricingSegmentsScreenProductStringProvider();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPricingSegmentsScreenProductStringProvider m728get() {
        return newInstance();
    }
}
