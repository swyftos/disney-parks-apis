package com.disney.commerce.hkdlcommercelib.data.repository;

import com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductAvailabilityDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductAvailabilityRepository_Factory implements e<ProductAvailabilityRepository> {
    private final j<RemoteProductAvailabilityDataSource> remoteProductAvailabilityDataSourceProvider;

    private ProductAvailabilityRepository_Factory(j<RemoteProductAvailabilityDataSource> jVar) {
        this.remoteProductAvailabilityDataSourceProvider = jVar;
    }

    public static ProductAvailabilityRepository_Factory create(j<RemoteProductAvailabilityDataSource> jVar) {
        return new ProductAvailabilityRepository_Factory(jVar);
    }

    public static ProductAvailabilityRepository newInstance(RemoteProductAvailabilityDataSource remoteProductAvailabilityDataSource) {
        return new ProductAvailabilityRepository(remoteProductAvailabilityDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductAvailabilityRepository m25get() {
        return newInstance((RemoteProductAvailabilityDataSource) this.remoteProductAvailabilityDataSourceProvider.get());
    }
}
