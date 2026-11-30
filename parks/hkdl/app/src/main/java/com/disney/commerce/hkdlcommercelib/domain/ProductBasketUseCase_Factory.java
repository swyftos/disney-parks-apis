package com.disney.commerce.hkdlcommercelib.domain;

import android.content.Context;
import com.disney.commerce.hkdlcommercelib.data.repository.BasketRepository;
import com.disney.commerce.hkdlcommercelib.data.repository.ProductBasketRepository;
import com.disney.commerce.hkdlcommercelib.data.repository.ProductListRepository;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductBasketUseCase_Factory implements dl0.e<ProductBasketUseCase> {
    private final j<Context> applicationContextProvider;
    private final j<BasketRepository> basketRepositoryProvider;
    private final j<ProductBasketRepository> productBasketRepositoryProvider;
    private final j<ProductListRepository> productListRepositoryProvider;

    private ProductBasketUseCase_Factory(j<Context> jVar, j<ProductBasketRepository> jVar2, j<BasketRepository> jVar3, j<ProductListRepository> jVar4) {
        this.applicationContextProvider = jVar;
        this.productBasketRepositoryProvider = jVar2;
        this.basketRepositoryProvider = jVar3;
        this.productListRepositoryProvider = jVar4;
    }

    public static ProductBasketUseCase_Factory create(j<Context> jVar, j<ProductBasketRepository> jVar2, j<BasketRepository> jVar3, j<ProductListRepository> jVar4) {
        return new ProductBasketUseCase_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ProductBasketUseCase newInstance(Context context, ProductBasketRepository productBasketRepository, BasketRepository basketRepository, ProductListRepository productListRepository) {
        return new ProductBasketUseCase(context, productBasketRepository, basketRepository, productListRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductBasketUseCase m114get() {
        return newInstance((Context) this.applicationContextProvider.get(), (ProductBasketRepository) this.productBasketRepositoryProvider.get(), (BasketRepository) this.basketRepositoryProvider.get(), (ProductListRepository) this.productListRepositoryProvider.get());
    }
}
