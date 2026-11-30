package com.disney.commerce.hkdlcommercelib.data.repository;

import com.disney.commerce.hkdlcommercelib.data.datasource.LocalBasketDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductBasketRepository_Factory implements e<ProductBasketRepository> {
    private final j<LocalBasketDataSource> localBasketDataSourceProvider;

    private ProductBasketRepository_Factory(j<LocalBasketDataSource> jVar) {
        this.localBasketDataSourceProvider = jVar;
    }

    public static ProductBasketRepository_Factory create(j<LocalBasketDataSource> jVar) {
        return new ProductBasketRepository_Factory(jVar);
    }

    public static ProductBasketRepository newInstance(LocalBasketDataSource localBasketDataSource) {
        return new ProductBasketRepository(localBasketDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductBasketRepository m26get() {
        return newInstance((LocalBasketDataSource) this.localBasketDataSourceProvider.get());
    }
}
