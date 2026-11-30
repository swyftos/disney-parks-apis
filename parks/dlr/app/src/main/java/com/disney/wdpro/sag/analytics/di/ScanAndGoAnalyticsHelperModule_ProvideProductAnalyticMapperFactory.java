package com.disney.wdpro.sag.analytics.di;

import com.disney.wdpro.sag.analytics.mapper.ProductAnalyticMapper;
import com.disney.wdpro.sag.analytics.mapper.ProductAnalyticMapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoAnalyticsHelperModule_ProvideProductAnalyticMapperFactory implements e<ProductAnalyticMapper> {
    private final ScanAndGoAnalyticsHelperModule module;
    private final j<ProductAnalyticMapperImpl> productAnalyticMapperImplProvider;

    private ScanAndGoAnalyticsHelperModule_ProvideProductAnalyticMapperFactory(ScanAndGoAnalyticsHelperModule scanAndGoAnalyticsHelperModule, j<ProductAnalyticMapperImpl> jVar) {
        this.module = scanAndGoAnalyticsHelperModule;
        this.productAnalyticMapperImplProvider = jVar;
    }

    public static ScanAndGoAnalyticsHelperModule_ProvideProductAnalyticMapperFactory create(ScanAndGoAnalyticsHelperModule scanAndGoAnalyticsHelperModule, j<ProductAnalyticMapperImpl> jVar) {
        return new ScanAndGoAnalyticsHelperModule_ProvideProductAnalyticMapperFactory(scanAndGoAnalyticsHelperModule, jVar);
    }

    public static ProductAnalyticMapper provideProductAnalyticMapper(ScanAndGoAnalyticsHelperModule scanAndGoAnalyticsHelperModule, ProductAnalyticMapperImpl productAnalyticMapperImpl) {
        return (ProductAnalyticMapper) i.e(scanAndGoAnalyticsHelperModule.provideProductAnalyticMapper(productAnalyticMapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductAnalyticMapper m102get() {
        return provideProductAnalyticMapper(this.module, (ProductAnalyticMapperImpl) this.productAnalyticMapperImplProvider.get());
    }
}
