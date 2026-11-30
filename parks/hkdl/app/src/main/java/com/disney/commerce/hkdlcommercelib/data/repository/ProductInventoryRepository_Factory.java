package com.disney.commerce.hkdlcommercelib.data.repository;

import com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductInventoryDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductInventoryRepository_Factory implements e<ProductInventoryRepository> {
    private final j<RemoteProductInventoryDataSource> remoteProductInventoryDataSourceProvider;

    private ProductInventoryRepository_Factory(j<RemoteProductInventoryDataSource> jVar) {
        this.remoteProductInventoryDataSourceProvider = jVar;
    }

    public static ProductInventoryRepository_Factory create(j<RemoteProductInventoryDataSource> jVar) {
        return new ProductInventoryRepository_Factory(jVar);
    }

    public static ProductInventoryRepository newInstance(RemoteProductInventoryDataSource remoteProductInventoryDataSource) {
        return new ProductInventoryRepository(remoteProductInventoryDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductInventoryRepository m27get() {
        return newInstance((RemoteProductInventoryDataSource) this.remoteProductInventoryDataSourceProvider.get());
    }
}
