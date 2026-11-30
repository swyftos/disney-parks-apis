package com.disney.commerce.hkdlcommercelib.data.repository;

import com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductPriceDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductPriceRepository_Factory implements e<ProductPriceRepository> {
    private final j<RemoteProductPriceDataSource> remoteProductPriceDataSourceProvider;

    private ProductPriceRepository_Factory(j<RemoteProductPriceDataSource> jVar) {
        this.remoteProductPriceDataSourceProvider = jVar;
    }

    public static ProductPriceRepository_Factory create(j<RemoteProductPriceDataSource> jVar) {
        return new ProductPriceRepository_Factory(jVar);
    }

    public static ProductPriceRepository newInstance(RemoteProductPriceDataSource remoteProductPriceDataSource) {
        return new ProductPriceRepository(remoteProductPriceDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductPriceRepository m29get() {
        return newInstance((RemoteProductPriceDataSource) this.remoteProductPriceDataSourceProvider.get());
    }
}
