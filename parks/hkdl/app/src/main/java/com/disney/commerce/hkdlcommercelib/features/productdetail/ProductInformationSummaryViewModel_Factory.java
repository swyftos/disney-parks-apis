package com.disney.commerce.hkdlcommercelib.features.productdetail;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductInformationSummaryViewModel_Factory implements dl0.e<ProductInformationSummaryViewModel> {

    private static final class InstanceHolder {
        static final ProductInformationSummaryViewModel_Factory INSTANCE = new ProductInformationSummaryViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static ProductInformationSummaryViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductInformationSummaryViewModel newInstance() {
        return new ProductInformationSummaryViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductInformationSummaryViewModel m208get() {
        return newInstance();
    }
}
