package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.commerce.hkdlcommercelib.data.repository.ProductInventoryRepository;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductDetailUseCase_Factory implements dl0.e<ProductDetailUseCase> {
    private final j<ProductInventoryRepository> productInventoryRepositoryProvider;
    private final j<TranslationUseCase> translationUseCaseProvider;

    private ProductDetailUseCase_Factory(j<ProductInventoryRepository> jVar, j<TranslationUseCase> jVar2) {
        this.productInventoryRepositoryProvider = jVar;
        this.translationUseCaseProvider = jVar2;
    }

    public static ProductDetailUseCase_Factory create(j<ProductInventoryRepository> jVar, j<TranslationUseCase> jVar2) {
        return new ProductDetailUseCase_Factory(jVar, jVar2);
    }

    public static ProductDetailUseCase newInstance(ProductInventoryRepository productInventoryRepository, TranslationUseCase translationUseCase) {
        return new ProductDetailUseCase(productInventoryRepository, translationUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductDetailUseCase m115get() {
        return newInstance((ProductInventoryRepository) this.productInventoryRepositoryProvider.get(), (TranslationUseCase) this.translationUseCaseProvider.get());
    }
}
