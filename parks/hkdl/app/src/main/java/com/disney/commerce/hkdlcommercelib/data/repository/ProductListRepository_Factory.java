package com.disney.commerce.hkdlcommercelib.data.repository;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductListRepository_Factory implements e<ProductListRepository> {
    private final j<RawProductListRepository> rawProductListRepositoryProvider;

    private ProductListRepository_Factory(j<RawProductListRepository> jVar) {
        this.rawProductListRepositoryProvider = jVar;
    }

    public static ProductListRepository_Factory create(j<RawProductListRepository> jVar) {
        return new ProductListRepository_Factory(jVar);
    }

    public static ProductListRepository newInstance(RawProductListRepository rawProductListRepository) {
        return new ProductListRepository(rawProductListRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductListRepository m28get() {
        return newInstance((RawProductListRepository) this.rawProductListRepositoryProvider.get());
    }
}
