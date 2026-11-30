package com.disney.wdpro.sag.analytics.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ProductAnalyticMapperImpl_Factory implements e<ProductAnalyticMapperImpl> {

    private static final class InstanceHolder {
        static final ProductAnalyticMapperImpl_Factory INSTANCE = new ProductAnalyticMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ProductAnalyticMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductAnalyticMapperImpl newInstance() {
        return new ProductAnalyticMapperImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductAnalyticMapperImpl m103get() {
        return newInstance();
    }
}
