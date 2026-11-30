package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.commerce.hkdlcommercelib.data.repository.ProductPriceRepository;
import com.disney.commerce.hkdlcommercelib.domain.mapper.ProductPriceMapper;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductDiscountPriceUseCase_Factory implements dl0.e<ProductDiscountPriceUseCase> {
    private final j<ProductPriceMapper> productPriceMapperProvider;
    private final j<ProductPriceRepository> productPriceRepositoryProvider;

    private ProductDiscountPriceUseCase_Factory(j<ProductPriceRepository> jVar, j<ProductPriceMapper> jVar2) {
        this.productPriceRepositoryProvider = jVar;
        this.productPriceMapperProvider = jVar2;
    }

    public static ProductDiscountPriceUseCase_Factory create(j<ProductPriceRepository> jVar, j<ProductPriceMapper> jVar2) {
        return new ProductDiscountPriceUseCase_Factory(jVar, jVar2);
    }

    public static ProductDiscountPriceUseCase newInstance(ProductPriceRepository productPriceRepository, ProductPriceMapper productPriceMapper) {
        return new ProductDiscountPriceUseCase(productPriceRepository, productPriceMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductDiscountPriceUseCase m116get() {
        return newInstance((ProductPriceRepository) this.productPriceRepositoryProvider.get(), (ProductPriceMapper) this.productPriceMapperProvider.get());
    }
}
