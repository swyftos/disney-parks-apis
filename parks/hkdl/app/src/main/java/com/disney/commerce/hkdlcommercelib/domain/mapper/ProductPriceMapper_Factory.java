package com.disney.commerce.hkdlcommercelib.domain.mapper;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductPriceMapper_Factory implements dl0.e<ProductPriceMapper> {

    private static final class InstanceHolder {
        static final ProductPriceMapper_Factory INSTANCE = new ProductPriceMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static ProductPriceMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductPriceMapper newInstance() {
        return new ProductPriceMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductPriceMapper m125get() {
        return newInstance();
    }
}
