package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.commerce.hkdlcommercelib.data.repository.ProductListRepository;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductListUseCase_Factory implements dl0.e<ProductListUseCase> {
    private final j<ProductListRepository> productListRepositoryProvider;

    private ProductListUseCase_Factory(j<ProductListRepository> jVar) {
        this.productListRepositoryProvider = jVar;
    }

    public static ProductListUseCase_Factory create(j<ProductListRepository> jVar) {
        return new ProductListUseCase_Factory(jVar);
    }

    public static ProductListUseCase newInstance(ProductListRepository productListRepository) {
        return new ProductListUseCase(productListRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductListUseCase m117get() {
        return newInstance((ProductListRepository) this.productListRepositoryProvider.get());
    }
}
